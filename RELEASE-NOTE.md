# Release Notes - sb-oauth-java

## Overview

**sb-oauth-java** is a Java OAuth 2.0 client library supporting multiple providers including Naver, Kakao, Google, and Facebook. This document provides detailed release notes for each version.

---

## [sb-oauth-20251117-1-DEV] - 2025-01-22 🎉

### Highlights

This release focuses on **Java 21 LTS migration**, **code quality improvements**, and **test coverage enhancement**.

### 🎯 Major Improvements

#### Java 21 LTS Support
- ✅ **Full Java 21 LTS compatibility** - Migrated from Java 17
- ✅ **SpotBugs 4.9.8.1** - Updated for Java 21 bytecode analysis
- ✅ **Build tools updated** - Maven plugins updated for Java 21

#### Code Quality Transformation
- ✅ **Zero Checkstyle violations** - Fixed all 1,809 violations
- ✅ **Zero SpotBugs warnings** - Resolved 15+ UUF_UNUSED_FIELD warnings
- ✅ **Zero deprecated API usage** - Migrated to modern APIs
- ✅ **Zero unchecked operation warnings** - Added proper generic type handling

#### Test Coverage Enhancement
- ✅ **Coverage increased 18% → 40%** (+122% improvement)
- ✅ **119 total unit tests** (was 68, +51 new tests, +75%)
- ✅ **JaCoCo integration** - Automated coverage reporting
- ✅ **Comprehensive test suite** - Core OAuth classes fully tested

### 📦 What's New

#### Added Features
- Java 21 LTS official support
- JaCoCo test coverage reporting
- Checkstyle code style validation
- 51 new unit tests across core OAuth classes:
  - `SBStringDigestUtil` - Digest utility tests
  - `OAuthBaseConfig` - Configuration tests
  - OAuth 2.0 authorization endpoint generation tests
  - Token extractor tests
  - State/Verifier validation tests

#### API Enhancements
- **Getter methods added** to resolve SpotBugs warnings:
  - `OAuth20AccessTokenConfig`
  - `OAuth20AuthorizeTokenConfig`
  - `OAuth20ResourceConfig`

### 🔧 Changes

#### Dependency Updates
- **Apache HttpClient 5.x** - Migrated to non-deprecated `execute()` methods
- **Jackson 2.18.2** - Using `PropertyNamingStrategies` instead of deprecated `PropertyNamingStrategy`
- **SpotBugs Maven Plugin 4.9.8.1** - Java 21 compatibility

#### Code Refactoring
- **Lombok removal** - Replaced with manual getters/setters/constructors
  - Better IDE compatibility
  - Explicit code generation
  - Reduced magic/hidden behavior
- **HttpClient modernization** - Updated to latest HttpClient 5.x APIs
- **Generic type safety** - Added type parameters to eliminate warnings

### 🐛 Bug Fixes

#### OAuth 2.0 Spec Compliance
- **OAuth20Constants.REFRESH_TOKEN** - Fixed typo:
  - Before: `"refesh_token"` ❌
  - After: `"refresh_token"` ✅
  - Impact: Proper OAuth 2.0 specification compliance

#### Code Quality Fixes
- 1,809 Checkstyle violations resolved
- Multiple deprecated API warnings eliminated
- Unchecked operation compiler warnings fixed

### 🗑️ Removed

- **Lombok dependency** - Replaced with manual implementations
- **Deprecated APIs**:
  - Apache HttpClient deprecated execute methods
  - Jackson deprecated PropertyNamingStrategy

### ⚠️ Breaking Changes

**None** - This is a backward-compatible release.

### 📊 Metrics

| Metric | Before | After | Change |
|--------|--------|-------|--------|
| **Test Coverage** | 18% | 40% | +22% ✅ |
| **Unit Tests** | 68 | 119 | +51 (+75%) ✅ |
| **Checkstyle Violations** | 1,809 | 0 | -1,809 ✅ |
| **SpotBugs Warnings** | 15+ | 0 | -15+ ✅ |
| **Java Version** | 17 | 21 LTS | Upgraded ✅ |

### 🚀 Migration Guide

#### From Java 17 to Java 21

**Prerequisites:**
```bash
# Install JDK 21
# Update JAVA_HOME
export JAVA_HOME=/path/to/jdk-21
```

**No Code Changes Required** - Fully backward compatible

#### API Changes

**OAuth20Constants.REFRESH_TOKEN:**
```java
// Before (incorrect typo)
String tokenType = OAuth20Constants.REFRESH_TOKEN; // "refesh_token"

// After (correct)
String tokenType = OAuth20Constants.REFRESH_TOKEN; // "refresh_token"
```

**Config Getters (SpotBugs compliance):**
```java
// Before - fields were private without getters (SpotBugs warning)
OAuth20AccessTokenConfig config = ...;
// Could not access fields

// After - public getters added
OAuth20AccessTokenConfig config = ...;
String tokenUrl = config.getTokenUrl(); // ✅ Works now
```

### 📚 Documentation Updates

- README.md enhanced with recent improvements section
- Test coverage badge added
- Code quality badge added
- Java 21 LTS emphasized in documentation

---

## [2.0.0] - Earlier Release

### Features

- **Initial OAuth 2.0 client library**
- **Multi-provider support**:
  - Naver OAuth 2.0
  - Kakao OAuth 2.0
  - Google OAuth 2.0
  - Facebook OAuth 2.0
- **Java 17 support**
- **Apache HttpClient 5.x integration**
- **Basic OAuth 2.0 flow implementation**:
  - Authorization URL generation
  - Access token retrieval
  - Token refresh
  - Resource access

### Module Structure

```
sb-oauth-java/
├── oauth-client          # Core OAuth 2.0 client
├── oauth-connector       # Provider-specific connectors
│   ├── connector-naver
│   ├── connector-kakao
│   ├── connector-google
│   └── connector-facebook
├── oauth-storage         # Token storage implementations
│   ├── storage-redis
│   └── storage-ehcache
├── oauth-integration     # Framework integrations
│   └── integration-spring
└── test-helper          # Test utilities
```

---

## Upcoming Releases

### Next Release (Planned)

**Focus: Test Coverage Enhancement**

Target improvements:
- Test coverage: 40% → 60%
- Facebook connector: comprehensive test suite
- Google connector: comprehensive test suite
- Kakao connector: comprehensive test suite
- Integration tests: end-to-end OAuth flows

See [TODO.md](TODO.md) for the complete roadmap.

---

## Version History

| Version | Release Date | Java | Test Coverage | Key Features |
|---------|--------------|------|---------------|--------------|
| **sb-oauth-20251117-1-DEV** | 2025-01-22 | 21 LTS | 40% | Java 21, Quality improvements |
| **2.0.0** | Earlier | 17 | 18% | Initial release, Multi-provider |

---

## Support & Resources

### Documentation
- [README.md](README.md) - Quick start and overview
- [CONTRIBUTING.md](CONTRIBUTING.md) - Contribution guidelines
- [CHANGELOG.md](CHANGELOG.md) - Detailed change log
- [MIGRATION_GUIDE.md](MIGRATION_GUIDE.md) - Upgrade instructions
- [TODO.md](TODO.md) - Roadmap and future plans

### Links
- **GitHub**: https://github.com/ScriptonBasestar-io/sb-oauth-java
- **Issues**: https://github.com/ScriptonBasestar-io/sb-oauth-java/issues
- **Maven Central**: https://search.maven.org/artifact/org.scriptonbasestar.oauth/sb-oauth-java

### System Requirements
- **Java**: 17+ (Java 21 LTS recommended)
- **Maven**: 3.9.x+
- **Build Tool**: Maven or Gradle

---

## Compatibility Matrix

### Java Versions

| Java Version | sb-oauth-20251117-1-DEV | 2.0.0 |
|--------------|-------------------------|-------|
| Java 17 | ✅ | ✅ |
| Java 21 LTS | ✅ | ❌ |
| Java 22+ | ⚠️ Untested | ❌ |

### Dependency Versions

| Dependency | Version | Notes |
|------------|---------|-------|
| Apache HttpClient | 5.x | Latest non-deprecated APIs |
| Jackson | 2.18.2 | PropertyNamingStrategies |
| Spring Boot | 3.4.1 | Integration module |
| JUnit | 4.13.2 | Test framework |

### OAuth Provider Support

| Provider | Authorization | Token Retrieval | Refresh | User Info |
|----------|---------------|-----------------|---------|-----------|
| **Naver** | ✅ | ✅ | ✅ | ✅ |
| **Kakao** | ✅ | ✅ | ✅ | ✅ |
| **Google** | ✅ | ✅ | ✅ | ✅ |
| **Facebook** | ✅ | ✅ | ✅ | ✅ |

---

## Known Issues

**None reported for current release.**

### Reporting Issues

If you encounter any issues:

1. Check [GitHub Issues](https://github.com/ScriptonBasestar-io/sb-oauth-java/issues)
2. Search existing issues to avoid duplicates
3. Create a new issue with:
   - Java version (`java -version`)
   - Maven version (`mvn -v`)
   - Minimal reproduction steps
   - Stack traces or error logs

---

## License

Apache License 2.0 - See [LICENSE](LICENSE) file for details.

---

**Last Updated**: 2025-11-22
