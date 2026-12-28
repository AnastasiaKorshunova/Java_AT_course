# Triangle classifier — AT JA, Task 4

The console app reads three positive integers **a, b, c** and tells whether they are the sides of a triangle
and, if so, whether the triangle is **right-angled, acute-angled or obtuse-angled**.

- Domain testing (equivalence classes, boundaries, selected values): [DOMAIN_TESTING.csv](DOMAIN_TESTING.csv)
- Source: `src/main/java/com/korshunova/triangle/{app,model,service,validation,exception}`
- Unit tests (TestNG, parametrized with `@DataProvider`): `src/test/java/com/korshunova/triangle` (same sub-packages as the source)
- Test data (`@DataProvider` classes, separate from the tests): `src/test/java/com/korshunova/triangle/data`

## Requirements
JDK 17 or newer. Maven is not needed: the bundled Maven Wrapper (`mvnw`) downloads it.

## Run the tests
```bash
./mvnw test
```
(Windows: `mvnw.cmd test`)

TestNG HTML report: `target/surefire-reports/index.html`.
13 of the 18 test methods are parametrized with a `@DataProvider`; the other 5 are single-scenario tests (re-prompt, end of input, `main`, enum values).
The data sets are kept apart from the tests, in the `data` package (`dataProviderClass = ...TestData.class`).
Test values come from the domain-testing table; where a test covers table rows, its `description` names them (DT-xx).
`TriangleAppTest` uses `@BeforeMethod` / `@AfterMethod` as pre/post-conditions so every run starts with clean console streams.

## Run the program
```bash
./mvnw -q package -DskipTests
java -jar target/triangle-classifier.jar
```
Example:
```
Enter three positive integers - the sides of a triangle.
a = 3
b = 4
c = 5
These numbers are the sides of a triangle. Type: right-angled triangle.
```
An invalid value (text, fraction, 0, a negative number, a number above 2147483647) is reported and asked again.

## Design
| Package | Class | Responsibility |
|---|---|---|
| `app` | `TriangleApp` | console dialogue (`main`, `run`, `readSide`, `describe`) |
| `validation` | `InputValidator` | `parseSide(String)` — turns console text into a side (1 … 2147483647) or throws `InvalidInputException` |
| `service` | `TriangleClassifier` | `isTriangle(a, b, c)` — strict triangle inequality; `classify(a, b, c)` — compares x² + y² with z² for the longest side z |
| `model` | `TriangleType` | `RIGHT`, `ACUTE`, `OBTUSE` |
| `exception` | `InvalidInputException` | checked exception for invalid console input |

All packages are under `com.korshunova.triangle`.

All sums and squares use `long`, so even sides of 2147483647 cannot overflow.
