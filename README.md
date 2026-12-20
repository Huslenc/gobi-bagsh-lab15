# Лаб 15 — Git workflow, PR review, CI

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

Maven төсөл: энгийн тооны машин + гурван хаалгатай CI.

## CI-ийн хаалганууд (`mvn -B verify`)

1. **Checkstyle** — кодын хэв маяг (`checkstyle.xml`), зөрчил байвал шууд улаан
2. **Surefire** — нэгжийн тестүүд, нэг ч тест унавал улаан
3. **JaCoCo** — шугамын хамралт **80%-иас доош** бол улаан

## Локал ажиллуулах

```bash
mvn verify
```

## Ажлын урсгал

Шууд `main`-д push хийхгүй! Feature branch -> PR -> review -> CI ногоон -> merge.
Дэлгэрэнгүйг лабораторийн удирдамжаас харна уу.

## Review

PR бүрийг `review-checklist.md`-ээр шалгана.
## Тайлан
**Оюутан:** <O.Huslen>, <B242270073>
**Хийсэн хэлбэр:** ганцаараа, хамтрагчгүй. Review-г PR #1-ийн CI ногоон болсноос 1+ цагийн дараа өөрөө хийсэн.

### Хэсэг 1. Тохиргоо
- Орчин: `results/versions.txt` (Java, Maven хувилбар)
- Ruleset `protect-main`: PR шаардана (approvals = 0, ганцаараа тул), `build` status check, branch up to date, force push хориотой, bypass list хоосон.
- main руу шууд push татгалзсан: `results/direct-push-rejected.txt` (GH013, "Changes must be made through a pull request").

### Хэсэг 2-3. PR #1 ба review
- PR #1: https://github.com/Huslenc/gobi-bagsh-lab15/pull/1
- Review олдвор:

| Олдвор | Checklist чиглэл | Автор хариу |
|---|---|---|
| <multiply overflow> | <Correctness> | <зассан: multiplyExact> |
| <divide overflow Integer.MIN_VALUE / -1> | <Tests/Correctness> | <зассангүй, дараагийн PR> |
| <divide сөрөг хуваагчийн тест> | <Tests> | <зассан: divideNegativeDivisor> |

### Хэсэг 4. PR #2 (улаан → улаан → ногоон)
- PR #2: https://github.com/Huslenc/gobi-bagsh-lab15/pull/2
- 1-р улаан: Checkstyle, <6> зөрчил (`results/pr2-1-checkstyle.txt`)
- 2-р улаан: JaCoCo, lines covered ratio <0.70>, шаардлага 0.80 (`results/pr2-2-coverage.txt`)
- Ногоон: тест нэмсний дараа <Tests run: 15, BUILD SUCCESS> (`results/pr2-3-green.txt`)
- 1-р логд JaCoCo байхгүй шалтгаан: <өөрийн үгээр>

### Дүгнэлт
<6-8 өгүүлбэр: юу сурсан, branch protection + CI ямар алдаанаас хамгаалсан, ганцаараа review-ийн хязгаарлалт>
