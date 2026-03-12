# Selenium + TestNG + POM (Java)

A small, portfolio-friendly UI automation framework using:

- Java 21
- Selenium WebDriver 4
- TestNG
- Page Object Model (POM)

The demo tests run against [SauceDemo](https://www.saucedemo.com/) (public training site).

## Project structure

```
src
└─ test
   ├─ java
   │  └─ io/github/lukakurkhuli/aqa
   │     ├─ core        (driver + base test)
   │     ├─ pages       (page objects)
   │     └─ tests       (tests)
   └─ resources
      └─ testng.xml
```

## Prerequisites

- Java 21 installed (`java -version`)
- Maven installed (`mvn -v`)
- Google Chrome installed (Selenium Manager will download the matching driver automatically)

## Run tests

From the `selenium-testng-pom` folder:

```bash
mvn test
```

### Useful options

- Headless (default `true` in CI-style usage):

```bash
mvn test -Dheadless=true
```

- Run headed:

```bash
mvn test -Dheadless=false
```

- Base URL override:

```bash
mvn test -DbaseUrl=https://www.saucedemo.com/
```

## Notes (good practices)

- Uses **explicit waits** instead of `Thread.sleep`.
- Keeps Selenium calls inside **page objects**; tests read like business flows.

