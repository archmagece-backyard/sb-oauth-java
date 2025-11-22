# Contributing to sb-oauth-java

Thank you for your interest in contributing to **sb-oauth-java**! This document provides guidelines and instructions for contributing to this OAuth 2.0 client library.

## Table of Contents

- [Code of Conduct](#code-of-conduct)
- [Getting Started](#getting-started)
- [How to Contribute](#how-to-contribute)
- [Development Guidelines](#development-guidelines)
- [Pull Request Process](#pull-request-process)
- [Review Process](#review-process)
- [Getting Help](#getting-help)

## Code of Conduct

This project adheres to professional and respectful collaboration principles. By participating, you are expected to:

- Be respectful and constructive in discussions
- Focus on technical merit and project goals
- Welcome feedback and different perspectives
- Help maintain a positive community environment

## Getting Started

### Prerequisites

- **Java**: 17 or higher (Java 21 LTS recommended)
- **Maven**: 3.9.x or higher
- **Git**: For version control
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code with Java extensions (recommended)

### Setup

1. **Fork and clone the repository**

```bash
# Fork via GitHub UI, then clone your fork
git clone https://github.com/YOUR_USERNAME/sb-oauth-java.git
cd sb-oauth-java
```

2. **Add upstream remote**

```bash
git remote add upstream https://github.com/ScriptonBasestar-io/sb-oauth-java.git
```

3. **Build the project**

```bash
# Clean build with tests
mvn clean install

# Quick build without tests
mvn clean install -DskipTests
```

4. **Verify code style**

```bash
# Run Checkstyle
mvn checkstyle:check

# Run SpotBugs
mvn spotbugs:check
```

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=OAuth2NaverAccesstokenFunctionTest

# Run tests with coverage report
mvn clean test jacoco:report

# View coverage report
open oauth-client/target/site/jacoco/index.html
```

## How to Contribute

### Reporting Issues

Before creating a new issue:

1. **Search existing issues** to avoid duplicates
2. **Check CHANGELOG.md** to see if it's already fixed
3. **Use issue templates** when available

When reporting bugs, include:

- Java version (`java -version`)
- Maven version (`mvn -v`)
- Operating system
- Minimal reproduction steps
- Expected vs actual behavior
- Relevant stack traces or logs

### Suggesting Enhancements

For feature requests or enhancements:

1. **Create an issue** describing the feature
2. **Explain the use case** and benefits
3. **Discuss the approach** before implementation
4. **Wait for approval** from maintainers

### Submitting Changes

#### For Small Changes (< 50 lines)

- Bug fixes
- Documentation updates
- Minor refactoring
- Typo corrections

**Process:**
1. Create a feature branch
2. Make your changes
3. Submit a pull request

#### For Large Changes (> 50 lines)

- New OAuth providers
- Major refactoring
- New features or APIs
- Breaking changes

**Process:**
1. **Create an issue first** to discuss
2. Get approval from maintainers
3. Follow the small changes process
4. Ensure comprehensive tests

## Development Guidelines

### Code Style

This project uses **Checkstyle** based on Google Java Style with relaxations:

- **Line length**: 120 characters (enforced: warning only)
- **Indentation**: 4 spaces (no tabs)
- **Abbreviations allowed**: OAuth, API, DTO, ID, URL, URI, JSON
- **Javadoc**: Required for public classes and methods
- **Star imports**: Allowed in test code only

**Auto-format with Maven:**

```bash
# Check code style
mvn checkstyle:check

# View Checkstyle report
mvn checkstyle:checkstyle
open target/site/checkstyle.html
```

**IDE Setup:**

- **IntelliJ IDEA**: Import `checkstyle.xml` in Settings → Editor → Code Style → Java
- **Eclipse**: Install Checkstyle plugin and configure with `checkstyle.xml`

### Testing Requirements

- **Unit tests required** for all new features and bug fixes
- **Integration tests** for OAuth flow changes
- **Test coverage**: Minimum 60% for new code (project target: 75%)
- **Edge cases**: Test error handling, null inputs, invalid tokens

**Test Structure:**

```java
@Test
public void testMethodName_scenario_expectedBehavior() {
    // Given (arrange)
    OAuth2Config config = OAuth2Config.builder()...;

    // When (act)
    String result = function.execute(config);

    // Then (assert)
    assertEquals("expected", result);
}
```

### Commit Message Convention

Follow [Conventional Commits](https://www.conventionalcommits.org/) with **mandatory scope**:

```
<type>(<scope>): <description>

[optional body]

Model: claude-sonnet-4-5
Co-Authored-By: Claude <noreply@anthropic.com>
```

**Types:**
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation only
- `style`: Code formatting (no logic change)
- `refactor`: Code restructuring
- `test`: Adding or updating tests
- `chore`: Build, dependencies, tooling
- `perf`: Performance improvements

**Scopes (examples):**
- `oauth-client`: Core OAuth client module
- `connector-naver`: Naver OAuth connector
- `connector-kakao`: Kakao OAuth connector
- `storage-redis`: Redis token storage
- `integration-spring`: Spring integration
- `docs`: Documentation
- `build`: Build configuration
- `ci`: CI/CD workflows

**Examples:**

```bash
# Good
feat(connector-naver): add refresh token support
fix(oauth-client): correct token expiration calculation
docs(readme): update Java 21 migration guide
test(connector-kakao): increase coverage to 80%

# Bad (missing scope)
feat: add new feature
fix: bug fix
```

### Naming Conventions

- **Classes**: `PascalCase` (e.g., `OAuth2NaverConfig`)
- **Methods**: `camelCase` (e.g., `generateAuthorizeUrl`)
- **Constants**: `UPPER_SNAKE_CASE` (e.g., `GRANT_TYPE_AUTHORIZATION_CODE`)
- **Packages**: `lowercase` (e.g., `org.scriptonbasestar.oauth.client`)

## Pull Request Process

1. **Update your branch**

```bash
git fetch upstream
git rebase upstream/master
```

2. **Ensure all checks pass**

```bash
# Build, test, and validate
mvn clean install
mvn checkstyle:check
mvn spotbugs:check
```

3. **Update documentation**

- Add/update Javadoc for public APIs
- Update README.md if adding features
- Update CHANGELOG.md (Unreleased section)

4. **Create the pull request**

- Use a clear, descriptive title
- Reference related issues (e.g., "Fixes #123")
- Provide context and testing evidence
- Include before/after behavior if applicable

5. **Respond to feedback**

- Address review comments promptly
- Use additional commits (don't force-push during review)
- Mark conversations as resolved when addressed

## Review Process

### What We Look For

✅ **Code Quality:**
- Clean, readable, maintainable code
- Proper error handling
- No code duplication
- Follows project conventions

✅ **Testing:**
- Comprehensive test coverage
- Tests actually verify behavior
- Edge cases covered

✅ **Documentation:**
- Javadoc for public APIs
- README updates if needed
- Clear commit messages

✅ **Compatibility:**
- No breaking changes (unless discussed)
- Java 17+ compatibility
- Backward-compatible APIs

### Timeline

- **Initial review**: Within 3-5 business days
- **Follow-up reviews**: Within 1-2 business days
- **Merge**: After approval + CI passing

### Merging

PRs are merged when:
- ✅ At least one maintainer approval
- ✅ All CI checks passing (build, tests, code quality)
- ✅ No unresolved review comments
- ✅ Up-to-date with master branch

## Release Process

Releases follow [Semantic Versioning](https://semver.org/):

- **Major** (2.0.0): Breaking changes
- **Minor** (2.1.0): New features (backward-compatible)
- **Patch** (2.0.1): Bug fixes

Release workflow:
1. Update CHANGELOG.md
2. Create release branch
3. Update version in pom.xml
4. Tag release
5. Deploy to Maven Central (maintainers only)

## Getting Help

- **GitHub Issues**: For bugs, features, and questions
- **GitHub Discussions**: For general questions and ideas
- **Email**: Contact maintainers for private inquiries

## Recognition

Contributors are recognized in:

- **Git history**: Via `git log` and GitHub contributors page
- **CHANGELOG.md**: Significant contributions noted in release notes
- **Release notes**: Feature/fix credits

## Additional Resources

- [README.md](README.md): Project overview and quick start
- [CHANGELOG.md](CHANGELOG.md): Version history and changes
- [MIGRATION_GUIDE.md](MIGRATION_GUIDE.md): Upgrade instructions
- [Maven Central](https://search.maven.org/): Published releases

---

**Thank you for contributing to sb-oauth-java!**
