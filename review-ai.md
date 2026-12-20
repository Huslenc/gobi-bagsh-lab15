# Лаб 15 — AI туслахын PR #1 review

**Review хийсэн:** ChatGPT (merge-ийн дараах нэмэлт шалгалт, 2026-12-20).  
**Хамрах хүрээ:** [PR #1](https://github.com/Huslenc/gobi-bagsh-lab15/pull/1)-ийн эхний commit `ad6a6d40abaaec76e3ebe6aac93690f96f042fa3` болон засварын commit `1e8f33211fda6c670878c03059a67b4cbc6dfba0`, одоогийн Calculator, CalculatorTest, review comment болон CI нотолгоо. Энэхүү retrospective review нь PR-ийн өмнөх өөрийн review-ийг нөхөж баримтжуулж байгаа бөгөөд merge-ээс өмнө AI review хийсэн гэсэн нотолгоо биш.

## AI-ийн зургаан чиглэлийн шалгалт

| Чиглэл | Үр дүн |
|---|---|
| Correctness | Үндсэн үйлдэл болон 0-д хуваах exception зөв; multiply, divide overflow-ийн edge case анхаарах шаардлагатай. |
| Tests | Эерэг, 0, сөрөг, таслагдах хуваалт, exception шалгасан. Эхний commit-д overflow болон сөрөг хуваагчийн тусгай тест дутуу байсан. |
| Readability | Богино, тодорхой нэртэй аргууд; 0-д хуваах тестийн DisplayName төөрөгдүүлэх эрсдэлтэй байв. |
| Security | Шинэ diff-д токен, нууц үг эсвэл гаднах оролтыг боловсруулах код илрээгүй. 0 хуваагчийг шалгасан. |
| Design | Тооны машины аргууд Calculator-д, тестүүд CalculatorTest-д зөв байрласан. Overflow бодлогыг бүхэл тооны бусад үйлдэлтэй нийцүүлэх асуудлыг тусад нь хэлэлцэж болно. |
| Process | PR-ийн юу/яагаад/хэрхэн тестэлсэн тайлбар, feature branch, ногоон CI, хоёр commit, inline self-review байна. Эхний review 1 цагийн завсарлагаас өмнө эхэлсэн тул хугацааны шаардлага хангагдсан гэж дүгнэхгүй. |

## AI-ийн олдвор ба шийдвэрийн баримт

| ID | Олдвор / санал | Шийдвэр ба нотолгоо |
|---|---|---|
| AI-01 | `Calculator.multiply`: `a * b` нь int муж хэтрэхэд буруу утга буцааж болно. `Math.multiplyExact` болон overflow тест ашиглах. | Хүлээн зөвшөөрсөн — одоо `Math.multiplyExact(a,b)` болон `multiplyOverflowThrows` байна. [Өмнөх review](https://github.com/Huslenc/gobi-bagsh-lab15/pull/1#discussion_r4991745494). |
| AI-02 | `Calculator.divide`: `Integer.MIN_VALUE / -1` нь Java-д exception шидэхгүй overflow хийнэ. | Хүлээн зөвшөөрсөн боловч хойшлуулсан — PR #1-ийн 0-д хуваах үндсэн шаардлагаас тусдаа edge case; авторын [үндэслэлтэй хариу](https://github.com/Huslenc/gobi-bagsh-lab15/pull/1#discussion_r4991849473)-д баримтжуулсан. Одоогийн кодод үлдсэн. |
| AI-03 | `CalculatorTest`: сөрөг хуваагчийг тусад нь шалгах `divide(7,-2)` тест нэмэх. | Хүлээн зөвшөөрсөн — `divideNegativeDivisor` тест эцсийн PR-д нэмэгдсэн. |
| AI-04 | Эхний `divideByZeroThrows` тестийн DisplayName нь тэгийг хуваах гэж ойлгогдохоор байна. | Хүлээн зөвшөөрсөн — эцсийн хувилбарт “divide: тэгээр хуваахад IllegalArgumentException” гэж тодорхой болгосон. |

Дээрх шийдвэрүүд нь өмнөх PR-ийн бодит код, сэтгэгдэл болон тестийн өөрчлөлтөөс гаргасан дүгнэлт юм. AI нь оюутны өмнөөс өөрийн биеэр хийсэн review эсвэл approval гэж бүртгээгүй. PR #1-д нэмэлт тодруулга бичихдээ энэ review нь merge-ийн дараа хийгдсэнийг ил тод тэмдэглэнэ.

**Шалгалтын нотолгоо:** эцсийн PR #1-ийн CI амжилттай: https://github.com/Huslenc/gobi-bagsh-lab15/actions/runs/50595623991.
