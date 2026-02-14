# merit_badge_java_example

This repository contains a minimal Spring Boot web application intended to run in a Codespace or local environment. It exposes two HTTP routes for demonstration and testing.

**Routes:**
- `/` — returns "Hello, World"
- `/broken` — intentionally throws a divide-by-zero error to demonstrate an unhandled exception (stacktrace returned by default in development)

**Files added:**
- **`pom.xml`**: Maven project descriptor and dependencies ([pom.xml](pom.xml))
- **Application sources**: `DemoApplication.java` and `HelloController.java` ([src/main/java/com/example/demo/DemoApplication.java](src/main/java/com/example/demo/DemoApplication.java), [src/main/java/com/example/demo/HelloController.java](src/main/java/com/example/demo/HelloController.java))
- **`application.properties`**: Spring Boot properties file ([src/main/resources/application.properties](src/main/resources/application.properties))
- **Devcontainer**: `.devcontainer/devcontainer.json` and `.devcontainer/Dockerfile` to make Codespaces/devcontainer setup reproducible ([.devcontainer/devcontainer.json](.devcontainer/devcontainer.json), [.devcontainer/Dockerfile](.devcontainer/Dockerfile))
- **`.gitignore`** to ignore build artifacts ([.gitignore](.gitignore))

**Prerequisites:**
- Java 17 (the devcontainer uses Eclipse Temurin 17)
- Maven

**Run locally**

Build and run with Maven:

```bash
cd /workspaces/merit_badge_java_example
mvn -q -DskipTests package
mvn spring-boot:run
```

Or run the packaged jar:

```bash
java -jar target/merit-badge-java-example-0.0.1-SNAPSHOT.jar
```

Then open `http://localhost:8080/` for the hello page and `http://localhost:8080/broken` for the intentional error.

**Codespaces / Devcontainer setup**

- The repository includes a devcontainer in `.devcontainer/` that uses `maven:3.9.5-eclipse-temurin-17`.
- The devcontainer forwards port `8080` and runs `mvn -q -DskipTests package` as a `postCreateCommand` so the project is built on first spin-up.
- When the Codespace starts, open the forwarded port `8080` (automatically forwarded in Codespaces) and visit the routes above.

**Notes about the broken route**
- The `/broken` endpoint contains `int x = 1 / 0;` which throws `ArithmeticException` (divide by zero).
- This is intentional to demonstrate runtime errors and stacktraces. In production, enable proper exception handling and avoid deliberate faults.

**Testing**
- Quick smoke test with `curl`:

```bash
curl -i http://localhost:8080/
curl -i http://localhost:8080/broken
```

The second request should return a 500 response and show the exception in the logs.

**Automated tests (test harness)**

- A JUnit integration test `HelloControllerTest` exercises the two endpoints and verifies expected responses: success for `/` and a 500 for `/broken`.
- Run the tests from the command line:

```bash
./run-tests.sh
```

- Or run directly with Maven:

```bash
mvn test
```

**Running tests from VS Code**

- If you prefer a GUI, use the VS Code Testing panel (left activity bar). Install the `vscjava.vscode-java-pack` extension if not already installed (the devcontainer includes it).
- The `HelloControllerTest` class will appear in the testing UI; use the Run/Debug controls to execute individual tests or the whole suite.

If the environment cannot start the server during tests (for example, in limited sandboxed runtimes), run the app separately with `mvn spring-boot:run` and then run the test class or use the curl smoke tests above.

**Next steps**
- Add a global exception handler if you want a nicer error page or custom JSON error responses.
- Commit and push to trigger Codespace provisioning if using GitHub Codespaces.
