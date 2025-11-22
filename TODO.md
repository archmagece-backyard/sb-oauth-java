# TODO - sb-oauth-java Roadmap

## 🎯 Current Status (2025-11-22)

- **Version**: sb-oauth-20251117-1-DEV
- **Java**: 21 LTS ✅
- **Test Coverage**: 40% (Target: 75%)
- **Checkstyle**: 0 violations ✅
- **SpotBugs**: All warnings resolved ✅

---

## ⚡ Immediate Priorities (Next 1-2 Weeks)

### Documentation
- [x] CONTRIBUTING.md - Contribution guidelines
- [ ] RELEASE-NOTE.md - Detailed release notes
- [ ] API documentation - Javadoc improvements for public APIs
- [ ] Examples directory - Real-world usage examples

### Testing (40% → 60%)
- [ ] **Facebook Connector**: 1 test → 10+ tests
  - Authorization URL generation
  - Access token retrieval
  - Token refresh flow
  - Error handling scenarios
  - User profile retrieval

- [ ] **Google Connector**: 1 test → 10+ tests
  - OAuth 2.0 flow validation
  - Scope handling
  - Token validation
  - Refresh token mechanism
  - Error responses

- [ ] **Kakao Connector**: 1 test → 10+ tests
  - Authorization with optional client_secret
  - Admin key scenarios
  - User info retrieval
  - Token lifecycle
  - Edge cases

### Code Quality
- [ ] JaCoCo report analysis - Identify untested code paths
- [ ] Integration test suite - End-to-end OAuth flows
- [ ] Performance benchmarks - Token generation/validation speed

---

## 🚀 Short-Term Goals (1-3 Months)

### Test Coverage Enhancement (60% → 75%)
- [ ] **OAuth Storage Modules**:
  - [ ] Redis storage implementation tests
  - [ ] EhCache storage implementation tests
  - [ ] Storage interface compliance tests
  - [ ] Concurrent access tests

- [ ] **Spring Integration Module**:
  - [ ] Spring Boot autoconfiguration tests
  - [ ] Spring Security integration tests
  - [ ] Bean lifecycle tests
  - [ ] Configuration properties validation

- [ ] **OAuth Client Core**:
  - [ ] State management edge cases
  - [ ] Verifier validation scenarios
  - [ ] Token extractor comprehensive tests
  - [ ] Config builder validation

### New Features
- [ ] **Token Management Enhancements**:
  - [ ] Automatic token refresh
  - [ ] Token expiration notifications
  - [ ] Secure token storage helpers

- [ ] **OAuth Provider Support**:
  - [ ] GitHub OAuth connector
  - [ ] Twitter/X OAuth connector
  - [ ] Microsoft Azure AD OAuth connector
  - [ ] Line OAuth connector

- [ ] **Developer Experience**:
  - [ ] OAuth playground example application
  - [ ] Spring Boot starter project template
  - [ ] CLI tool for OAuth testing
  - [ ] Docker Compose setup for local testing

### Documentation
- [ ] Migration guide improvements - More detailed upgrade paths
- [ ] Architecture documentation - System design and module interactions
- [ ] Security best practices guide
- [ ] Troubleshooting guide - Common issues and solutions

---

## 📈 Medium-Term Goals (3-6 Months)

### Performance & Optimization
- [ ] **HTTP Client Optimization**:
  - [ ] Connection pooling tuning
  - [ ] HTTP/2 support validation
  - [ ] Request/response compression
  - [ ] Timeout configuration best practices

- [ ] **Async Support**:
  - [ ] CompletableFuture-based API
  - [ ] Reactive (WebFlux) integration
  - [ ] Non-blocking token operations

### Advanced Features
- [ ] **OAuth 2.1 Support** (draft spec):
  - [ ] PKCE mandatory for public clients
  - [ ] Refresh token rotation
  - [ ] Authorization code replay prevention

- [ ] **OpenID Connect (OIDC)**:
  - [ ] ID Token validation
  - [ ] UserInfo endpoint support
  - [ ] Discovery document parsing

- [ ] **Multi-Provider Session Management**:
  - [ ] Unified session handling
  - [ ] Provider switching
  - [ ] Token synchronization

### Quality Assurance
- [ ] **Security Audit**:
  - [ ] Third-party security assessment
  - [ ] OWASP dependency check integration
  - [ ] Vulnerability scanning automation

- [ ] **Performance Testing**:
  - [ ] JMH benchmarks
  - [ ] Load testing scenarios
  - [ ] Memory leak detection

- [ ] **Compatibility Testing**:
  - [ ] Java 17/21/22 compatibility matrix
  - [ ] Spring Boot 3.x version compatibility
  - [ ] Provider API version tracking

---

## 🎨 Long-Term Vision (6+ Months)

### Ecosystem Expansion
- [ ] **Official Gradle Plugin** - OAuth setup automation
- [ ] **IntelliJ IDEA Plugin** - Code generation and templates
- [ ] **Quarkus Extension** - Native image support
- [ ] **Micronaut Module** - Lightweight framework integration

### Developer Tools
- [ ] **OAuth Debugging Dashboard**:
  - [ ] Visual flow inspection
  - [ ] Token lifecycle visualization
  - [ ] Request/response logging UI

- [ ] **Mock OAuth Server**:
  - [ ] Local testing server
  - [ ] Customizable responses
  - [ ] Integration test helper

### Community & Contribution
- [ ] **Community Examples Repository**:
  - [ ] Spring Boot + React SPA
  - [ ] Android app integration
  - [ ] iOS app integration
  - [ ] Desktop app (JavaFX) example

- [ ] **Localization**:
  - [ ] Error messages in Korean
  - [ ] Documentation in Korean
  - [ ] Javadoc multilingual support

### Platform Support
- [ ] **GraalVM Native Image**:
  - [ ] Reflection configuration
  - [ ] Native build optimization
  - [ ] Startup time benchmarks

- [ ] **Kotlin Support**:
  - [ ] Kotlin-friendly DSL
  - [ ] Extension functions
  - [ ] Coroutine support

---

## 🔍 Research & Investigation

### Future Technologies
- [ ] OAuth 2.1 specification finalization tracking
- [ ] FAPI (Financial-grade API) compliance
- [ ] DPoP (Demonstrating Proof of Possession) support
- [ ] JWT Secured Authorization Request (JAR)

### Provider-Specific Research
- [ ] Apple Sign In integration requirements
- [ ] WeChat/Weibo OAuth for China market
- [ ] Enterprise SSO providers (Okta, Auth0, Keycloak)

---

## 📋 Maintenance Tasks

### Regular Updates
- [ ] Dependency version updates (monthly)
- [ ] Security vulnerability patches (as needed)
- [ ] Provider API compatibility checks (quarterly)
- [ ] Documentation freshness review (quarterly)

### CI/CD Improvements
- [ ] GitHub Actions workflow optimization
- [ ] Automated release process
- [ ] Dependency vulnerability scanning
- [ ] Code coverage trend tracking

---

## 🚫 Out of Scope

**Not Planning to Support:**
- OAuth 1.0a (deprecated, most providers migrated to 2.0)
- Legacy Java versions (< Java 17)
- Non-standard OAuth extensions
- Proprietary authentication protocols

---

## 📊 Success Metrics

### Code Quality Targets
- **Test Coverage**: 75%+ (current: 40%)
- **Checkstyle Violations**: 0 (current: 0 ✅)
- **SpotBugs Warnings**: 0 (current: 0 ✅)
- **Security Vulnerabilities**: 0 critical/high

### Performance Targets
- **Token Generation**: < 100ms (p95)
- **Token Validation**: < 50ms (p95)
- **Memory Footprint**: < 50MB per client instance

### Adoption Metrics
- **Maven Central Downloads**: Track monthly growth
- **GitHub Stars**: Community interest indicator
- **Active Contributors**: Grow contributor base
- **Issue Resolution Time**: < 7 days (average)

---

## 🤝 How to Contribute

See [CONTRIBUTING.md](CONTRIBUTING.md) for detailed contribution guidelines.

**Quick Priorities for New Contributors:**
1. Pick a connector and increase test coverage
2. Add examples for Spring Boot integration
3. Improve Javadoc for public APIs
4. Write troubleshooting documentation

---

**Last Updated**: 2025-11-22
**Next Review**: 2025-12-22
