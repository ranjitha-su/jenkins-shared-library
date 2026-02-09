# Jenkins Shared Library

This repository contains a **Jenkins Shared Library** that provides reusable pipeline steps to standardize and simplify CI/CD pipelines across multiple projects.

The library is written in **Groovy** and follows the standard Jenkins Shared Library structure.

---

## Repository Structure

```
.
├── README.md
├── src
│   └── Main.groovy
├── vars
│   ├── buildDockerImage.groovy
│   ├── buildJar.groovy
│   ├── dockerLogin.groovy
│   ├── gitlabApiCommitVersionUpdate.groovy
│   ├── pushDockerImage.groovy
│   ├── runMavenTests.groovy
│   └── runTests.groovy
└── lib
```

---

## How Jenkins Shared Libraries Work (Quick Primer)

- **`vars/`**  
  Each `.groovy` file defines a **global pipeline step** that can be called directly from a Jenkinsfile.

- **`src/`**  
  Contains helper classes and reusable Groovy code, usually namespaced by package.

- **`lib/`**  
  Reserved for additional libraries or extensions (optional).

---

## Usage in a Jenkinsfile

First, load the shared library in your Jenkins pipeline:

```groovy
@Library('jenkins-shared-library') _
```

You can now call any function defined under the `vars/` directory as a pipeline step.

---

## Available Pipeline Steps

### `buildJar()`
Builds a Java JAR artifact (typically using Maven or Gradle).

**Example:**
```groovy
buildJar()
```

---

### `runMavenTests()`
Runs Maven-based unit or integration tests.

**Example:**
```groovy
runMavenTests()
```

---

### `runTests()`
Generic test runner (can be extended to support multiple frameworks).

**Example:**
```groovy
runTests()
```

---

### `dockerLogin()`
Authenticates Docker with a container registry (e.g., Docker Hub, ECR, GitLab Registry).

**Example:**
```groovy
dockerLogin()
```

---

### `buildDockerImage(imageName, tag)`
Builds a Docker image.

**Example:**
```groovy
buildDockerImage(
    imageName: "my-app",
    tag: "v1.0.0"
)
```

---

### `pushDockerImage(imageName, tag)`
Pushes a Docker image to a remote registry.

**Example:**
```groovy
pushDockerImage(
    imageName: "my-app",
    tag: "v1.0.0"
)
```

---

### `gitlabApiCommitVersionUpdate(version)`
Updates commit/version metadata in GitLab using the GitLab API.

**Example:**
```groovy
gitlabApiCommitVersionUpdate("v1.0.0")
```

---

## `src/Main.groovy`

`Main.groovy` is intended for:
- Shared helper methods
- Business logic reused across multiple pipeline steps
- Keeping `vars/` steps thin and readable

Example usage inside a `vars/*.groovy` file:
```groovy
def main = new Main()
main.someHelperMethod()
```
