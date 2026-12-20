# Лаб 15 — Git workflow, PR review ба CI

**Оюутан:** О.Хүслэн  
**Оюутны код:** B242270073  
**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)  
**GitHub:** Huslenc  
**Хийсэн хэлбэр:** Ганцаарчилсан

## Ажилласан орчин

```text
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (build 21.0.13.1+2-1-deb13u1-Debian)
OpenJDK 64-Bit Server VM (build 21.0.13.1+2-1-deb13u1-Debian, mixed mode, sharing)
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 21.0.13.1, vendor: Debian, runtime: /usr/lib/jvm/java-21-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "6.12.121+deb13-amd64", arch: "amd64", family: "unix"
```

Бүрэн гаралт: [results/versions.txt](results/versions.txt). Локал JDK 21, харин Maven төслийн compiler release болон CI нь JDK 17 тохиргоотой.

## Зорилго ба CI-ийн хаалганууд

Maven төсөлд энгийн тооны машины үйлдлүүдийг нэмэн, feature branch → PR → review → ногоон CI → merge урсгалыг туршсан.

1. Checkstyle — `validate` шатанд кодын хэв маягийг шалгана.
2. Surefire — `test` шатанд JUnit 5 нэгжийн тестүүдийг ажиллуулна.
3. JaCoCo — `verify` шатанд шугамын хамралт 80%-иас доош бол build зогсоно.

Локал ажиллуулах: `mvn -B verify`.

## Хэсэг 1. Репо, хамгаалагдсан main

- Public репо: [gobi-bagsh-lab15](https://github.com/Huslenc/gobi-bagsh-lab15).
- [protect-main ruleset](https://github.com/Huslenc/gobi-bagsh-lab15/rules/30025872) — Active, default branch `main`.
- Require pull request before merging: идэвхтэй; approvals = 0 (ганцаарчилсан).
- Require status checks: `build`; branch up to date шаардана.
- Force push болон branch устгах үйлдлийг хориглосон; bypass жагсаалт хоосон.

Starter төслийн локал шалгалт: 4 тест, 0 зөрчил, хамралтын шалгуур хангагдсан, BUILD SUCCESS ([эхний лог](results/mvn-verify-start.txt)). [Starter CI](https://github.com/Huslenc/gobi-bagsh-lab15/actions/runs/50586766888) амжилттай.

Шууд main руу push хийхэд татгалзсан ([бодит лог](results/direct-push-rejected.txt)):

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] main -> main (push declined due to repository rule violations)
```

Эхний болон татгалзсан логийг өмнөх commit-уудын бодит хувилбараас сэргээсэн.

## Хэсэг 2–3. PR #1 — multiply, divide ба review

[PR #1](https://github.com/Huslenc/gobi-bagsh-lab15/pull/1): `feature/multiply-divide` → `main`, merge хийгдсэн. `multiply` болон `divide` нэмсэн; хуваагч 0 бол `IllegalArgumentException` шиднэ. Эерэг, сөрөг, тэг, таслагдах хуваалт болон exception замыг тестэлсэн. Review-ийн дараа нийт 13 тест амжилттай ажилласан ([локал лог](results/mvn-verify-pr1.txt), [CI](https://github.com/Huslenc/gobi-bagsh-lab15/actions/runs/50595623991)).

| Олдвор | Checklist-ийн чиглэл | Авторын хариу / шийдвэр |
|---|---|---|
| [multiply overflow](https://github.com/Huslenc/gobi-bagsh-lab15/pull/1#discussion_r4991745494) | Correctness, Tests | Зөвшөөрсөн: `Math.multiplyExact` хэрэглэж, `multiplyOverflowThrows` тест нэмсэн. |
| [divide(Integer.MIN_VALUE, -1) overflow](https://github.com/Huslenc/gobi-bagsh-lab15/pull/1#discussion_r4991744862) | Correctness, Tests | Энэ PR-д засаагүй: 0-д хуваах үндсэн шаардлагаас тусдаа edge case тул дараагийн өөрчлөлтөд үлдээсэн. |
| Сөрөг хуваагчийн тест дутуу байсан | Tests | Нэмэлт сайжруулалт: `divideNegativeDivisor` тест нэмсэн. |
| 0-д хуваах тестийн DisplayName төөрөгдүүлэхээр байсан | Readability, Tests | Нэрийг `divideByZeroThrows`-ийн шалгах нөхцөлтэй нийцүүлэн шинэчилсэн. |

Ганцаарчилсан self-review-ийн эхний inline сэтгэгдлүүд GitHub-д 05:51 UTC-д нээгдсэн PR-д 06:35 UTC-д бичигдсэн; 1 цагийн завсарлага бүрэн хангагдсан гэж батлах боломжгүй. 07:12 UTC-д авторын хариунууд, 07:17 UTC-д засварын CI, 07:22 UTC-д merge бүртгэгдсэн. Checklist-ийн зургаан чиглэлээр хийсэн нэмэлт AI review болон олдвор тус бүрийн шийдвэрийг [review-ai.md](review-ai.md)-д merge-ийн дараах нягтлан шалгалт гэдгийг тодорхой тэмдэглэн хадгалсан.

## Хэсэг 4. PR #2 — улаан → улаан → ногоон

[PR #2](https://github.com/Huslenc/gobi-bagsh-lab15/pull/2): `feature/percent` → `main`, гурван commit-оор засварлаж merge хийсэн.

| Commit | CI | Локал нотолгоо |
|---|---|---|
| `e85e652c0` | [Failure — Checkstyle](https://github.com/Huslenc/gobi-bagsh-lab15/actions/runs/50596493247) | [pr2-1-checkstyle.txt](results/pr2-1-checkstyle.txt) |
| `6b60408f4` | [Failure — JaCoCo](https://github.com/Huslenc/gobi-bagsh-lab15/actions/runs/50596796585) | [pr2-2-coverage.txt](results/pr2-2-coverage.txt) |
| `50a8c681b` | [Success](https://github.com/Huslenc/gobi-bagsh-lab15/actions/runs/50596966119) | [pr2-3-green.txt](results/pr2-3-green.txt) |

**1-р commit:** зориуд `Percent_Of` нэр, хаалтгүй if, операторын зайгүй код нэмсэн. MethodName 1, NeedBraces 1, WhitespaceAround 4, нийт 6 зөрчил.

```text
[INFO] There are 6 errors reported by Checkstyle 9.3 with checkstyle.xml ruleset.
[ERROR] ... You have 6 Checkstyle violations.
[INFO] BUILD FAILURE
```

**2-р commit:** зөвхөн нэр, хаалт, зайг зассан боловч шинэ тест нэмээгүй. Checkstyle болон 13 тест амжилттай ч JaCoCo унасан.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[INFO] BUILD FAILURE
```

**3-р commit:** `percentOfBasic`, `percentOfZeroDivisorReturnsZero` гэсэн хоёр тест нэмсэн.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

Эхний логт JaCoCo гараагүй шалтгаан: Maven lifecycle-д Checkstyle нь хамгийн түрүүнд `validate` шатанд ажиллаж, зөрчил гарсан даруй Maven build зогсдог. Дараагийн `test` болон `verify` шатуудад хүрээгүй учраас JaCoCo report/check ажиллаагүй. Хэв маягийг зассанаар дараагийн шатанд шилжиж хамралтын бодит алдаа илэрсэн.

## Дүгнэлт

Branch protection ашигласнаар алдаатай кодыг main-д шууд оруулахгүй, шаардлагатай PR болон CI шалгалтаар дамжуулах боломжтой болсон. Review нь үржүүлэхэд integer overflow үүсэх эрсдэл, хуваалтын хязгаарын тохиолдол зэрэг ногоон CI дангаараа батлахгүй асуудлыг илрүүлсэн. Checkstyle хүний нүдээр анзаарагдахгүй байж болох нэршил, хаалт болон зайны зургаан зөрчлийг автоматаар барьсан. Тестгүй шинэ функцийг нэмэхэд бүх хуучин тест амжилттай байсан ч JaCoCo 70 хувийн хамралтыг илрүүлж, 80 хувийн шаардлагаас доогуур тул merge хийхээс хамгаалсан. Гурван жижиг, тусдаа commit-оор алдааны шалтгааныг нэг нэгээр тодорхойлж засах нь Лекц 15-ын жижиг PR, түргэн эргэлтийн зарчмыг харуулсан. Ганцаарчилсан review нь өөрийн кодын сул талыг анзаарах боломж хязгаарлагддаг учраас AI-ийн санал болон checklist тусалж болох ч хүний хараат бус review-г бүрэн орлохгүй. Цаашид курсын төслүүдэд feature branch, тест, review, CI болон хамгаалагдсан main-тай энэ урсгалыг хэрэглэх нь зүйтэй.
