# CLI-Wedding-Booking-Manager

Captures wedding details, venue reservations, capacity warnings and estimated cost.

This is a full application. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Captures wedding details, venue reservations, capacity warnings and estimated cost.

## Stack and structure

Java SE; Java SE. Build system: Maven. Verified with JDK 21.0.1. Original configured Java level: 20.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Maven 3.8+. Run from this repository root.

```text
mvn test package
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "target/classes;lib/*" com.mycompany.question2_prog6112a1.WeddingMain
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `com.mycompany.question2_prog6112a1.WeddingMain`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

## Verification

Build passed. Interactive application flow was not exercised. 

## Known limitations

- In-memory only; date check permits impossible dates and fails on nonnumeric input; no duplicate date conflict detection; empty names fail.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
