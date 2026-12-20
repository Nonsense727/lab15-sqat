# Лаб 15 — Git workflow, PR review ба CI

**Оюутан:** Т. Амармэнд
**Оюутны код:** B232270036
**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)
**Репозитор:** https://github.com/Nonsense727/lab15-sqat
**GitHub хэрэглэгч:** Nonsense727
**Хамгийн сүүлийн хувилбар:** ганцаарчилсан хувилбар (solo) — хамтрагч байхгүй тул Хэсэг 3-ын ганцаарчилсан зааврыг дагасан: өөрөө PR #1-ийг inline review хийж, AI review-ийн олдвор бүрд шийдвэр гаргасан (`review-ai.md`).

## Ажлын орчин (`results/versions.txt`-ийн гаралт)

```
openjdk version "21.0.12.1" 2026-08-18
OpenJDK Runtime Environment Homebrew (build 21.0.12.1)
OpenJDK 64-Bit Server VM Homebrew (build 21.0.12.1, mixed mode, sharing)
Apache Maven 3.10.0 (c43a36b8d67be7e0805a411bc0898af1a51f5472)
Maven home: /opt/homebrew/Cellar/maven/3.10.0/libexec
Java version: 21.0.12.1, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk@21/21.0.12.1/libexec/openjdk.jdk/Contents/Home
Default locale: en_MN, platform encoding: UTF-8, time zone: Asia/Ulaanbaatar
OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
```

CI (`.github/workflows/ci.yml`) нь Temurin JDK 17 дээр `mvn -B verify` ажиллуулдаг; локал шалгалтыг JDK 21-ээр хийсэн боловч код нь `release 17` зорилтот түвшнээр эмхэтгэгддэг тул тест/хамралтын тоо хоёр орчинд таарч байна.

Эхлэлийн шалгалт (`results/mvn-verify-start.txt`): **0 Checkstyle violations, Tests run: 4, All coverage checks have been met, BUILD SUCCESS**.

## Хэсэг 1: Репо + хамгаалагдсан main

`main` дээр хоёр давхар хамгаалалт идэвхтэй байна:

1. **Repository ruleset `protect-main` (id 30043833, enforcement: active)**
   - Target: зөвхөн `refs/heads/main`
   - `pull_request` дүрэм: PR шаардлагатай, required approvals = **0** (ганцаарчилсан хувилбарт GitHub өөрийн PR-ыг approve хийлгэдэггүй)
   - `required_status_checks` дүрэм: **`build`** шалгалт шаардлагатай, `strict_required_status_checks_policy: true` (branch-үүд шинэчлэгдсэн байх ёстой)
   - `non_fast_forward` дүрэм: force push хориотой
   - `bypass_actors: []` — bypass жагсаалт хоосон
2. **Classic branch protection** (`branches/main/protection`)
   - Required status checks: `build`, strict = true
   - Required pull request reviews: approvals = 0
   - `enforce_admins: true`, `allow_force_pushes: false`

Шууд push хийх туршилтын татгалзсан мөр (`results/direct-push-rejected.txt`):

```
remote: error: GH006: Protected branch update failed for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (protected branch hook declined)
```

Татгалзсаны дараа локал commit-ийг `git reset --hard origin/main`-ээр буцаасан. Түүнээс хойш `results/`-ийн бүх файл зөвхөн PR-аар `main`-д орсон.

## Хэсэг 2–3: PR #1 — multiply, divide + review

**PR #1:** https://github.com/Nonsense727/lab15-sqat/pull/1 (`feature/multiply-divide`, squash merge хийгдсэн, CI `build` ногоон)

PR тайлбарт юу / яагаад / хэрхэн тестэлсэн гэсэн гурван хэсэг (5-аас дээш өгүүлбэр) бичсэн. Эхний commit-д 10 тест байсан; review-ийн засварын дараа **11 тест** болсон (`results/mvn-verify-pr1.txt`: 0 violations, Tests run: 11, coverage met).

### Review-ийн олдворын хүснэгт

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| `divide`-ийн Javadoc нь сөрөг тооны хуваалтын тэг рүү таслах (truncation toward zero) утгыг хэлдэггүй; `-7 / 2 == -3` шалтгаан `-4` биш гэдэг нь тодорхойгүй | 1. Зөв байдал | **Зассан** — Javadoc-ийг "`-7 / 2 == -3`" жишээтэй болгон тодруулав (commit `ee12a61`) |
| `divideNegative` тест, DisplayName: "divide: сөрөг тооны хуваалт" нь юу шалгаж буйг хэлэхгүй | 2. Тестүүд + 3. Уншигдах байдал | **Зассан** — `divideNegativeTruncatesTowardZero`, DisplayName: "divide: сөрөг тоог тэг рүү таслах хуваалт" |
| `divideByZeroThrows` зөвхөн онцгой тохиолдлын төрлийг шалгаж, `"0-д хуваах боломжгүй"` мессежийг шалгахгүй | 2. Тестүүд | **Зассан** — мессежийг `assertEquals`-ээр шалгадаг болгов |
| Ногдлын хил хязгаарын утга `0` (`divide(0, 5)`) тестлэгдээгүй | 1/2. BVA | **Зассан** — `divideZeroDividend` тест нэмэв; нийт тест 10 → 11 |
| (AI, A5) `divide`-ийг `double` буцаадаг болгох санал | 5. Дизайн | **Няцаасан** — даалгаварын заавар болон эхлэлийн API `int divide(int, int)` хэлбэртэй; төрөл солих нь энэ PR-ын зорилго биш, дуудсан талын гэрээг эвдэнэ |
| (AI, A6) `multiplyExact` / `BigInteger`-ээр overflow-аас хамгаалах санал | 1. Зөв байдал | **Няцаасан** — эхлэлийн `add`/`subtract` ч мөн int хэтэрүүлгийг шалгахгүй ижил семантиктай; нэг үйлдэлд өөр семантик оруулах нь API-ийн тогтвортой байдлыг алдагдуулна |

Эхний дөрвөн олдворыг PR #1 дээр мөр бүрд нь inline сэтгэгдэл болгон бичиж (discussion_r4992791480, _1565, _1633, _1719), бүгдэд нь хариулж, `ee12a61` commit-т зассан. AI review-ийн бүрэн гаралтыг `review-ai.md`-д хадгалсан.

## Хэсэг 4: PR #2 — улаан CI-ийг зориуд үзэх

**PR #2:** https://github.com/Nonsense727/lab15-sqat/pull/2 (`feature/percent`, 3 commit, squash merge хийгдсэн)

| Commit | Хаалга | Лог (`results/`) | Гол мөр | Checks |
|---|---|---|---|---|
| 1. `feat: percent (deliberately bad)` | Checkstyle | `pr2-1-checkstyle.txt` | `You have 6 Checkstyle violations.` (MethodName `Percent_Of` ×1, NeedBraces ×1, WhitespaceAround ×4) | failure |
| 2. `fix: percentOf style only` | JaCoCo | `pr2-2-coverage.txt` | `lines covered ratio is 0.70, but expected minimum is 0.80` (0 violations, Tests run: 11) | failure |
| 3. `fix: percentOf tests restore green coverage` | Бүгд ногоон | `pr2-3-green.txt` | `You have 0 Checkstyle violations.`, `Tests run: 13`, `All coverage checks have been met` | success |

Эхний логт JaCoCo-гийн мөр байхгүй шалтгаан нь Maven-ийн lifecycle юм: Checkstyle шалгалт **`validate`** үе шатанд ажилладаг бөгөөд зөрчил гармагц build тэнд зогсдог. Compile/test/verify үе шатууд (`test`, JaCoCo `check`) дараагийн үе шатанд байгаа тул эхний улаан логт хамралтын мөр огт гардаггүй. Хаалгуудыг нэг нэгээр нь засаж үзүүлснээр энэ дарааллыг нүдээрээ баталгаажуулсан: эхлээд зөвхөн хэв маягийг засахад 0 violations болон 11 тест давтагдсан ч хамралт 0.70 болж JaCoCo хаалга унасан бөгөөд `percentOf`-д `b == 0` салааг оролцуулсан 2 тест нэмсний дараа 13 тестээр BUILD SUCCESS болсон. Эцсийн `main` дээрх локал `mvn -B verify` мөн **0 violations, Tests run: 13, All coverage checks have been met** гэсэн үр дүнг өгсөн.

## Нэмэлт даалгавар: AI-г эхний шүүлтүүр болгох

PR #1-ийн diff-ийг AI тусаар `review-checklist.md`-ийн 6 чиглэлээр шалгаж, олдворуудыг `review-ai.md`-д (A1–A8) хадгалсан. Хүний (өөрөө хийсэн) inline review-ийн эхний дөрвөн олдвортой A1–A4 давхцаж байгаа нь AI зөв байдал ба тестийн сул талыг сайн илрүүлдэг болохыг харуулсан. Харин A5 (`divide`-ийг `double` болгох) болон A6 (`multiplyExact`) нь даалгаврын `int` API-ийн гэрээ ба эхлэлийн кодын семантикийг тооцоогүй худал дохио байсан. Бодит агуулгатай 6 олдворын 2 нь худал дохио байсан нь ~33% бөгөөд лекцэд дурдсан ~25%-тай ойролцоо байна. Иймээс AI-г эцсийн шүүгч бус, эхний шүүлтүүр болгон ашиглаж, олдвор бүрийг хүний шийдвэрээр баталгаажуулах нь зөв үр дүнтэй гэж дүгнэв.

## Дүгнэлт

Review-ээр CI барьж чадахгүй зүйлийг олсон нь сөрөг тооны хуваалтын тэг рүү таслах утга Javadoc-т тодорхойлогдоогүй, тест нэр нь юу шалгаж буйгаа хэлж чадахгүй, мөн онцгой тохиолдлын мессеж шалгагдахгүй байсан зэрэг семантик асуудлууд байлаа. Харин CI хүн хийж чадахгүй зүйлийг барив: `Percent_Of`-ийн 6 хэв маягийн зөрчлийг секундын дотор тоолж, тест нэмсний дараа хамралт 0.70-аас 0.80-ын босго давсан эсэхийг тоогоор баталгаажуулсан. Хамгаалалттай `main` руу шууд push хийхэд GH006 татгалзахыг өөрийн нүдээр үзсэн нь "жижиг PR, түргэн эргэлт" зарчмыг баталгаажуулсан юм. PR бүрийг 1–3 жижиг commit-аар оруулж, улаан болсон шалтгаан бүрийг нэг нэгээр нь арилгасан нь лекц 15-ын зарчим өөрийн туршлагаар батлагдсан болохыг харуулж байна. Ганцаарчилсан хувилбарт өөрийн PR-ыг "өөр хүний нүдээр" дахин унших нь AI-ийн шүүлтүүртэй хослуулан үр дүнтэй байсан бөгөөд хосоо хийсэн тохиолдолд хамтрагчийн бие даасан review үүнийг улам хүчтэй болгоно гэж бодож байна. Энэ процессыг курсынхээ дараагийн төслүүдэд мөн хэрэглэх бөгөөд хамгаалалттай branch, PR review, ногоон CI дамжлагыг үндсэн ажлын урсгал болгоно.

## Тоон нэгтгэл (программын гаралттай таарсан)

| Үе шат | Checkstyle | Тест | JaCoCo / BUILD |
|---|---|---|---|
| Эхлэл (`mvn-verify-start`) | 0 violations | 4 | met / SUCCESS |
| PR #1 эцсийн (`mvn-verify-pr1`) | 0 violations | 11 | met / SUCCESS |
| PR #2 commit 1 (`pr2-1`) | 6 violations | — (validate-д зогссон) | BUILD FAILURE |
| PR #2 commit 2 (`pr2-2`) | 0 violations | 11 | 0.70 < 0.80 / FAILURE |
| PR #2 commit 3 / эцсийн main (`pr2-3`) | 0 violations | 13 | met / SUCCESS |

PR болон branch-уудыг устгаагүй; force push хийгээгүй; `target/` болон docx файлыг репод оруулаагүй. Энэ тайланг PR #3-аар (`docs/report` branch) merge хийнэ.
