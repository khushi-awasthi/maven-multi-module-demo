# Maven Demo Project

![Build Status](https://github.com/khushi-awasthi/maven-multi-module-demo/actions/workflows/maven.yml/badge.svg)

A small **multi-module Maven project** built as a portfolio piece to demonstrate practical Maven skills:
parent POM, dependency management, inter-module dependencies, plugins, profiles, and a CI pipeline.

```
maven-demo-project/
├── pom.xml                # parent POM (packaging=pom): modules, dependencyManagement, profiles
├── core/                  # reusable library module, no dependencies
│   └── Calculator.java
├── api/                   # consumes core, builds a runnable "fat jar"
│   └── App.java
└── .github/workflows/     # GitHub Actions CI: build + test on every push
```

## What this project demonstrates

| Concept | Where |
|---|---|
| Parent POM & multi-module setup | root `pom.xml` `<modules>` |
| Centralized dependency versions | root `pom.xml` `<dependencyManagement>` |
| Inter-module dependency (`api` → `core`) | `api/pom.xml` |
| Test scope dependencies (JUnit 5) | both `pom.xml` files |
| Build lifecycle plugins (compiler, surefire, shade) | `pluginManagement` + module poms |
| Fat/executable JAR packaging | `api/pom.xml` shade plugin |
| Environment profiles (`dev` / `prod`) | root `pom.xml` `<profiles>` |
| CI/CD pipeline | `.github/workflows/maven.yml` |

## How to run it

```bash
# Build everything and run all tests
mvn clean install

# Run only tests
mvn test

# Package the api module into a runnable jar
mvn -pl api package
java -jar api/target/api-1.0.0.jar

# Build using the "prod" profile
mvn clean install -Pprod
```

Expected output from running the jar:
```
2 + 3 = 5
5 - 2 = 3
4 * 6 = 24
10 / 4 = 2.5
```

## Why this is a good interview talking point

This project is small on purpose — the goal isn't complexity, it's being able to explain **every line**
of the POM files confidently: why `dependencyManagement` exists, what `scope=test` does, why the shade
plugin is needed to produce a runnable jar, and how Maven resolves the `core` → `api` dependency graph.

Push this to GitHub and the Actions badge will show a live green build, which is a strong, visible signal
in a resume/portfolio link.
