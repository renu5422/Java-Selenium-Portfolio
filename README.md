# Java-Selenium-Portfolio

A minimal Maven Java project demonstrating Selenium WebDriver usage and a small JUnit 5 test suite. This repository contains a tiny `BrowserRunner` main class and a sample test (`FirstTest`) that extend a reusable `BaseTest` test fixture.

## Quick summary
- Language: Java (source level 21)
- Build: Maven
- Test framework: JUnit 5
- Browser automation: Selenium 4.x + WebDriverManager

## Important files
- Build: [pom.xml](pom.xml)
- Runner: [src/main/java/com/javaselenium/portfolio/BrowserRunner.java](src/main/java/com/javaselenium/portfolio/BrowserRunner.java)
- Test base: [src/test/java/base/BaseTest.java](src/test/java/base/BaseTest.java)
- Tests: [src/test/java/tests/FirstTest.java](src/test/java/tests/FirstTest.java)

## Prerequisites
- Java 21 JDK installed (`JAVA_HOME` set to the JDK home).
- Maven 3.6+ (or newer) installed.
- A modern browser (Chrome recommended) present on the machine.
- Network access for `WebDriverManager` to download driver binaries, unless you provide drivers locally.

Verify environment:

```powershell
java -version
mvn -v
```

## Build
Compile the project:

```powershell
mvn clean compile
```

Run tests:

```powershell
mvn test
```

Run a single test class:

```powershell
mvn -Dtest=FirstTest test
```

## Running the example runner
The project configures `exec-maven-plugin` to run the `BrowserRunner` main class.

Run the default configured main:

```powershell
mvn exec:java
```

Or specify explicitly:

```powershell
mvn -Dexec.mainClass=com.javaselenium.portfolio.BrowserRunner exec:java
```

`BrowserRunner` uses `new ChromeDriver()` (Selenium Manager or WebDriverManager will resolve the driver).

## How tests and runner obtain browser binaries
- `BaseTest` calls `WebDriverManager.chromedriver().setup()` to download/install a chromedriver binary at runtime.
- `BaseTest` looks for a Chrome/Chromium binary via the `CHROME_BINARY` environment variable or the `chrome.binary` system property (set with `-Dchrome.binary=...`). Example:

```powershell
setx CHROME_BINARY "C:\Program Files\Google\Chrome\Application\chrome.exe"
# or when running Maven
mvn test -Dchrome.binary="C:\Program Files\Google\Chrome\Application\chrome.exe"
```

## Headless / CI-friendly configuration
The included `BaseTest` does not enable headless mode by default. To run headless in CI, either modify `BaseTest` to read a `headless` flag or add a snippet like this before creating `ChromeDriver`:

```java
ChromeOptions options = new ChromeOptions();
String headless = System.getProperty("headless", "false");
if (Boolean.parseBoolean(headless)) {
    options.addArguments("--headless=new"); // or "--headless=chrome" depending on Chrome version
}
// existing binary selection logic
```

Then run tests in CI:

```bash
mvn test -Dheadless=true
```

Alternatively, set `CHROME_BINARY` to a Chrome binary provided in the CI image.

## Example: GitHub Actions (basic)
This example shows how to run tests on Ubuntu using headless Chrome. Save as `.github/workflows/ci.yml`.

```yaml
name: CI
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - name: Set up JDK
        uses: actions/setup-java@v4
        with:
          java-version: '21'
          distribution: temurin
      - name: Install Chrome
        run: |
          wget -q -O - https://dl-ssl.google.com/linux/linux_signing_key.pub | sudo apt-key add -
          sudo sh -c 'echo "deb [arch=amd64] http://dl.google.com/linux/chrome/deb/ stable main" >> /etc/apt/sources.list.d/google-chrome.list'
          sudo apt-get update
          sudo apt-get install -y google-chrome-stable
      - name: Run tests
        run: mvn -B -Dheadless=true test
```

Notes: adjust Chrome install steps if you prefer using a prebuilt image or a container with Chrome already installed.

## Debugging & Troubleshooting
- If `mvn` or `java` are not found: ensure `JAVA_HOME` is set and `PATH` includes the JDK `bin` directory and Maven `bin`.
- Driver download failures: check the CI network or proxy settings, or provide a local driver. `WebDriverManager` logs helpful diagnostic info.
- Permission errors on Windows: run the terminal as Administrator if driver installation requires elevated rights.

## Code pointers and extension ideas
- `BaseTest` is a simple fixture: extend it to centralize browser options, timeouts, and reporting hooks.
- Consider adding explicit headless support, parallel test configuration (JUnit Platform), and a test report plugin (Surefire, Maven Failsafe or Allure).

## Contributing
- Fork the repo, create a branch, implement changes, run `mvn test`, and open a PR with a clear description of changes and rationale.

## License
There is no license file in this repository. Add a `LICENSE` at the project root if you want to publish under a specific license.

---

If you want, I can also:
- add a ready-to-use GitHub Actions workflow file to this repo, or
- update `BaseTest` to support `-Dheadless=true` out of the box and commit the change.
