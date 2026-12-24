# Wonder 8 + womodular examples

Two minimal WebObjects applications for experimenting with [Wonder 8.0.3](https://github.com/wocommunity/wonder) and [womodular](https://github.com/wocommunity/womodular) on **JDK 25**.

| Module | Layout | Purpose |
|--------|--------|---------|
| **fluffy** | Fluffy Bunny (`Sources/`, `Resources/`, `Components/`) | **WOOgnl** template parser; [wo-adaptor-jetty](https://www.whoacommunity.com/project/wo-adaptor-jetty) 0.12.6; IDE / `target/classes` preload via `MavenFluffyBunnyProjectAdaptor` |
| **play** | Standard Maven (`src/main/java`, `src/main/resources`, …) | **Parsley** template parser; Wonder **VertxWOAdaptor** (`vertxwoadaptor`); tests `NSBundle` when `src/main/*` is **not** fluffy-preloaded |

## Prerequisites

- JDK **25** (`JAVA_HOME`)
- Maven 3.9+

Artifacts resolve from [maven.wocommunity.org](https://maven.wocommunity.org/content/groups/public) (Wonder **8.0.3**, womodular **1.0.3**).

**WOOgnl** is not part of the published Wonder 8 core reactor; **fluffy** needs it built once and installed to your local `~/.m2` (from a Wonder tree that includes `Frameworks/Core/WOOgnl`, with womodular dependencies): `cd Frameworks/Core/WOOgnl && mvn install -DskipTests`.

## Build

```bash
export JAVA_HOME=/Library/Java/JavaVirtualMachines/zulu-25.jdk/Contents/Home
cd ~/Dev/eclipse-workspaces/wopatched-7.5-examples
mvn clean install -DskipTests
```

## Run from `.woa`

```bash
cd play/target/play.woa   # or fluffy/target/fluffy.woa
./play -launch.jvm="$JAVA_HOME/bin/java" \
  '-launch.jvmOptions=-Xmx512m' \
  -WOHost localhost
```

Open the URL printed at startup. Neither app sets `WOAdaptor` in Properties: **wo-adaptor-jetty** (fluffy) and **VertxWOAdaptor** (play) register the adaptor when their framework bundle loads. Watch NSLog / Log4j for `Preloaded main bundle from first classpath entry` — **fluffy** should show preload; **play** often does not (standard Maven layout).

## Eclipse

Import as existing Maven projects. Use **JDK 25** for the workspace and `m2e` classpath. For **play**, `build.properties` sets `dir.woresources`, `dir.components`, and `dir.webserverResources` so vermilingua and [ERProjectLayout](https://github.com/wocommunity/wonder-slim/tree/master/ERProjectLayout) agree on paths.

`Info.plist` uses the literal app names **fluffy** / **play** (not `${project.artifactId}`) so IntelliJ and Eclipse runs preload the correct bundle from `target/classes` without Maven resource filtering.

**play** (standard Maven layout) needs **wonder-modular-foundation** built with `MavenStandardLayoutProjectAdaptor` (wopatches + womodular `META-INF/services`). If IDE launch fails with `mainBundleName is null`, reinstall local `foundation-patches` and `wonder-modular-foundation` 1.0.3 and refresh the Maven project.