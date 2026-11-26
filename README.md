# Selenium Java TestNG Project

## Requirements

- Java 25 or newer
- Apache Maven 3.9 or newer
- Google Chrome installed for the browser test

The project compiles against Java 25. Selenium Manager automatically manages
the ChromeDriver needed by Selenium; a separate ChromeDriver installation is
not required.

Open this project folder (the folder containing `pom.xml`) in VS Code. The
workspace settings define `src/main/java` and `src/test/java` as Java source
roots so package declarations match the Maven layout.

## Run the tests

From this directory, run:

```powershell
mvn clean test
```

Maven executes the tests listed in `testng.xml`. TestNG/Surefire reports are
written to `target/surefire-reports/`.

The browser smoke test visits `https://example.com`, so it needs an internet
connection.
