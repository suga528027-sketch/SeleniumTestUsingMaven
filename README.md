This README describes the project's test workflow and layout.

## Project layout

```text
src/
├── main/java/com/selenium/       Application source
└── test/
    ├── java/com/selenium/
    │   ├── handlingwebelements/       Button, checkbox, and dropdown tests
    │   ├── logging/                   Selenium logging tests
    │   ├── datadriventesting/         DataProvider and parameter tests
    │   ├── listeners/                 Listener and listener tests
    │   ├── parallelexecution/         Parallel execution examples
    │   ├── reporting/                 TestNG reporting tests
    │   ├── testconfiguration/         Groups, dependencies, and priorities
    │   └── webdriverbasics/           Browser launch and navigation basics
    └── resources/                Test resources such as log4j2.xml
testng.xml                        TestNG suite configuration
```

Java package declarations follow these directories. `testng.xml` stays at the
project root and is configured in `pom.xml`.

The login and registration examples print thread IDs, so they are grouped under
`parallelexecution`. Other learning modules can get a package when their
first test is added; empty packages are not created.