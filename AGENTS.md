# Repository guidance

## Project

- This is a Java Maven plugin that provides `trim` and `verify` goals for trailing whitespace.
- Production sources are under `src/main/java/com/github/dantwining/whitespace`; tests are under `src/test/java`.
- The project compiles to the Java 11 API (`java.release.version`), while CI currently tests with Java 25. Use a JDK supported by the configured OpenRewrite Java parser when running the normal build.
- The Maven wrapper is the canonical build entry point. `.mvn/extensions.xml` declares the Maven profiler extension; `.mvn/maven.config` also supplies shared resolver and validation options.

## Build and tests

- Run the full verification suite with `./mvnw test` (PowerShell: `./mvnw.cmd test`). CI runs this command on Java 25 across Linux, macOS, and Windows.
- Run a focused test with `./mvnw -Dtest=WhitespaceUtilsTest test` or `./mvnw.cmd '-Dtest=WhitespaceUtilsTest' test` on PowerShell.
- The Maven Plugin Testing Harness is already configured. Prefer harness tests for goal injection, parameter configuration, and end-to-end Mojo execution; use direct unit tests for utility behavior or helper logic that cannot be expressed through the harness.
- Tests use JUnit 5, `@TempDir`, Mockito, and reflection helpers for private Mojo parameters where needed. Keep test fixtures in temporary directories or `src/test/resources`.
- JaCoCo output is written under `target/site/jacoco`. Add tests for meaningful uncovered behavior and inspect the report after a successful test run.
- OpenRewrite runs as part of the Maven lifecycle. If local JDK/parser incompatibility prevents a test run, use a compatible JDK for the normal command; `-Drewrite.skip` can be used only to isolate tests from the rewrite goal.

## Implementation conventions

- Keep the existing Java style, SPDX license header, and four-space indentation. Maven formatters and other checks run in the build.
- Preserve Java 11 source/API compatibility.
- Keep `trim` and `verify` behavior aligned through `WhitespaceUtils`; the Mojos should remain thin configuration and execution wrappers.
- Test file processing with temporary files, including clean files, trailing whitespace, extension filtering, encodings, read failures, and nested directories as relevant to a change.
- Avoid editing generated files under `target/`; generated `HelpMojo` source is produced by `maven-plugin-plugin`.
- Do not alter unrelated working-tree changes while completing a task.
