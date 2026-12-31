# BinManager Database

SQLDelight database library for BinManager.

## Coordinates

```
com.sunriseinnovations.binmanager:database:1.0.1
```

GitHub Packages:

```
https://maven.pkg.github.com/sunriseinnovations/bin-manager-database
```

## Publish

```
./gradlew publish
```

GitHub Packages needs a classic personal access token with `write:packages`. Put it in `~/.gradle/gradle.properties`:

```
gpr.user=GITHUB_USERNAME
gpr.key=GITHUB_TOKEN
```

## Consume

Add the GitHub Packages repository and the dependency:

```
maven {
    url = uri("https://maven.pkg.github.com/sunriseinnovations/bin-manager-database")
    credentials {
        username = providers.gradleProperty("gpr.user").orNull
        password = providers.gradleProperty("gpr.key").orNull
    }
}

implementation("com.sunriseinnovations.binmanager:database:1.0.1")
```
