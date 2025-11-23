# Test Coverage Improvement Plan

## Executive Summary

**Current Status**: 45% overall test coverage (180 tests, +61 since initial plan)
**Target**: 75% overall test coverage
**Timeline**: 3-6 months
**Priority**: High (blocking future releases)
**Progress**: Phase 1 COMPLETE - All 4 connectors completed ✅

---

## Current Coverage Analysis (2025-11-22)

### Module-Level Coverage

| Module | Current Coverage | Target | Gap | Priority |
|--------|------------------|--------|-----|----------|
| **oauth-client** | ~60% | 80% | +20% | P1 - High |
| **connector-naver** | **96.2%** ✅ | 90% | **COMPLETE** | ~~P0~~ **DONE** |
| **connector-kakao** | **94.1%** ✅ | 80% | **COMPLETE** | ~~P0~~ **DONE** |
| **connector-google** | **96.0%** ✅ | 80% | **COMPLETE** | ~~P0~~ **DONE** |
| **connector-facebook** | **96.5%** ✅ | 80% | **COMPLETE** | ~~P0~~ **DONE** |
| **storage-redis** | 0% | 70% | +70% | P1 - High |
| **storage-ehcache** | 0% | 70% | +70% | P1 - High |
| **integration-spring** | 0% | 60% | +60% | P2 - Medium |
| **test-helper** | N/A | N/A | N/A | N/A |

### Package-Level Coverage (oauth-client)

Based on JaCoCo CSV analysis:

#### ✅ Well-Tested (>80% coverage)
- `org.scriptonbasestar.oauth.client.config.OAuthBaseConfig` - **100%** ✅
- `org.scriptonbasestar.oauth.client.DefaultOAuth2GenerateAuthorizeEndpointFunction` - **100%** ✅
- `org.scriptonbasestar.oauth.client.OAuth20Constants` - **100%** ✅
- `org.scriptonbasestar.oauth.client.OAuth10aConstants` - **100%** ✅
- `org.scriptonbasestar.oauth.client.util.Preconditions` - **90%** ✅
- `org.scriptonbasestar.oauth.client.util.ParamUtil` - **91%** ✅
- `org.scriptonbasestar.oauth.client.http.Param` - **91%** ✅

#### ⚠️ Partially Tested (40-80% coverage)
- `org.scriptonbasestar.oauth.client.util.SBStringDigestUtil` - **67%**
- `org.scriptonbasestar.oauth.client.util.OAuthEncodeUtil` - **68%**
- `org.scriptonbasestar.oauth.client.http.ParamList` - **67%**

#### ❌ Untested (<40% coverage)
- `org.scriptonbasestar.oauth.client.http.HttpRequest` - **0%** 🚨
- `org.scriptonbasestar.oauth.client.DefaultOAuth2ResourceFunction` - **0%** 🚨
- `org.scriptonbasestar.oauth.client.util.SBSingleInstances` - **0%** 🚨
- `org.scriptonbasestar.oauth.client.util.SBSingleInstances.ObjectMapperHolder` - **0%** 🚨
- `org.scriptonbasestar.oauth.client.util.SBSingleInstances.GsonHolder` - **0%** 🚨
- `org.scriptonbasestar.oauth.client.OAuthConstants` - **0%** 🚨

### Connector Coverage Summary

**All 4 Connectors COMPLETE** ✅:
- **Facebook**: 96.5% (411/426 instructions)
- **Google**: 96.0% (361/376 instructions)
- **Naver**: 96.2% (381/396 instructions)
- **Kakao**: 94.1% (332/353 instructions)

**Average Coverage**: 95.7% across all connectors 🎉

---

## Priority 0 (P0) - Critical Gaps

### 1. ✅ Facebook Connector Test Suite - **COMPLETED** (2025-11-22)
**Before**: 1 test (15% coverage)
**After**: 44 tests (96.5% coverage) ✅
**Actual Effort**: 2 hours
**Commit**: `1a5c885`

**Tests Implemented**:
- ✅ OAuth2FacebookConfigTest (12 tests): Configuration validation, URL patterns, parameter validation
- ✅ OAuth2FacebookGenerateAuthorizeEndpointFunctionTest (9 tests): Authorization URL generation, state handling, scope encoding
- ✅ OAuth2FacebookAccessTokenEndpointFunctionTest (11 tests): Token issuance, refresh, revocation, error responses
- ✅ OAuth2FacebookTokenResTest (12 tests): TokenPack interface compliance, record equality, toString

**Coverage Details**:
- OAuth2FacebookConfig: 100% (18/18 lines)
- OAuth2FacebookGenerateAuthorizeEndpointFunction: 100% (12/12 lines)
- OAuth2FacebookAccessTokenEndpointFunction: 100% (31/31 lines)
- OAuth2FacebookTokenRes: 100% (6/6 lines)
- OAuth2FacebookCallbackRes: 0% (unused class)
- **Total**: 411/426 instructions (96.5%)

### 2. ✅ Kakao Connector Test Suite - **COMPLETED** (2025-11-22)
**Before**: 1 test (15% coverage)
**After**: 21 tests (94.1% coverage) ✅
**Actual Effort**: 1.5 hours
**Commit**: `9656e2f`

**Tests Implemented**:
- ✅ OAuth2KakaoConfigTest (10 tests): Configuration validation, optional client_secret
- ✅ OAuth2KakaoGenerateAuthorizeEndpointFunctionTest (4 tests): Authorization URL generation
- ✅ OAuth2KakaoAccesstokenFunctionTest (11 tests): Token issuance, refresh, revocation with Bearer auth
- ✅ OAuth2KakaoTokenResTest (10 tests): TokenPack interface, refreshTokenExpiresIn field, record equality

**Coverage Details**:
- OAuth2KakaoConfig: 100% (18/18 lines)
- OAuth2KakaoGenerateAuthorizeEndpointFunction: 100% (11/11 lines)
- OAuth2KakaoAccesstokenFunction: 100% (25/25 lines)
- OAuth2KakaoTokenRes: 81.8% (4/6 lines)
- OAuth2KakaoCallbackRes: 0% (unused class)
- **Total**: 332/353 instructions (94.1%)

**Kakao-Specific Features**:
- Optional client_secret support (Kakao allows REST API without secret)
- refreshTokenExpiresIn field (60 days = 5184000 seconds)
- Bearer authentication header for token revocation
- No state parameter in token issuance flow

### 3. ✅ Google Connector Test Suite - **COMPLETED** (2025-11-22)
**Before**: 1 test (15% coverage)
**After**: 43 tests (96.0% coverage) ✅
**Actual Effort**: 2 hours
**Commit**: `13b4698`

**Tests Implemented**:
- ✅ OAuth2GoogleConfigTest (12 tests): Configuration validation, revokeUrl field
- ✅ OAuth2GoogleGenerateAuthorizeUrlFunctionTest (8 tests): Authorization URL with space-separated scopes
- ✅ OAuth2GoogleAccessTokenEndpointFunction Test (11 tests): Token issuance, refresh, GET revocation
- ✅ OAuth2GoogleTokenResTest (12 tests): OIDC idToken, error fields, result field

**Coverage Details**:
- OAuth2GoogleConfig: 100% (20/20 lines)
- OAuth2GoogleGenerateAuthorizeUrlFunction: 100% (11/11 lines)
- OAuth2GoogleAccessTokenEndpointFunction: 100% (26/26 lines)
- OAuth2GoogleTokenRes: 85.7% (4/6 lines)
- OAuth2GoogleCallbackRes: 0% (unused class)
- **Total**: 361/376 instructions (96.0%)

**Google-Specific Features**:
- revokeUrl field (separate endpoint: `https://accounts.google.com/o/oauth2/revoke`)
- idToken field (JWT for OIDC: OpenID Connect)
- error/errorDescription fields (structured error responses)
- result field ("success" on successful revocation)
- GET method for token revocation (unlike POST for other operations)
- Space-separated scopes (Google API format)

### 4. ✅ Naver Connector Test Suite - **COMPLETED** (2025-11-23)
**Before**: 1 test (~80% coverage)
**After**: 17 tests (96.2% coverage) ✅
**Actual Effort**: 1.5 hours
**Commit**: `abb90e4`

**Tests Implemented**:
- ✅ OAuth2NaverGenerateAuthorizeEndpointFunctionTest (5 tests): Authorization URL generation without scope
- ✅ OAuth2NaverConfigTest (3 tests): Configuration validation
- ✅ OAuth2NaverTokenResTest (9 tests): TokenPack interface, result/error fields

**Coverage Details**:
- OAuth2NaverConfig: 100% (18/18 lines)
- OAuth2NaverGenerateAuthorizeEndpointFunction: 100% (10/10 lines)
- OAuth2NaverAccesstokenFunction: 100% (30/30 lines)
- OAuth2NaverTokenRes: 83.3% (4/6 lines)
- OAuth2NaverCallbackRes: 0% (unused class)
- **Total**: 381/396 instructions (96.2%)

**Naver-Specific Features**:
- No scope parameter in authorization URL (Naver doesn't use it)
- result field ("success" on successful operations)
- error/errorDescription fields (structured error responses)
- Simplified OAuth flow (fewer parameters than other providers)

---

## Priority 1 (P1) - High Priority

### 4. OAuth Client Core - Untested Classes

#### HttpRequest (0% coverage) 🚨
**Estimated Effort**: 6-8 hours

```java
// HTTP Methods
- testGet_withParams_sendsCorrectRequest()
- testPost_withFormData_sendsCorrectRequest()
- testPost_withJsonBody_sendsCorrectRequest()

// Headers
- testAddHeader_withCustomHeaders_includesInRequest()
- testSetAuthorizationBearer_addsCorrectHeader()

// Response Handling
- testExecute_successfulResponse_returnsBody()
- testExecute_errorResponse_throwsHttpException()
- testExecute_networkFailure_throwsIOException()

// Timeout & Retry
- testExecute_withTimeout_timesOut()
- testExecute_withRetry_retriesOnFailure()
```

#### DefaultOAuth2ResourceFunction (0% coverage) 🚨
**Estimated Effort**: 4-6 hours

```java
// Resource Access
- testRun_withValidAccessToken_returnsResource()
- testRun_withExpiredToken_throwsOAuthException()
- testRun_withInvalidToken_throwsOAuthException()

// HTTP Methods
- testRunGet_sendsGetRequest()
- testRunPost_sendsPostRequest()

// Error Handling
- testResourceServerError_throwsException()
```

#### SBSingleInstances (0% coverage) 🚨
**Estimated Effort**: 2-3 hours

```java
// ObjectMapper Singleton
- testGetObjectMapper_returnsSameInstance()
- testGetObjectMapper_configuredCorrectly()

// Gson Singleton
- testGetGson_returnsSameInstance()
- testGetGson_configuredCorrectly()

// Thread Safety
- testConcurrentAccess_returnsSameInstance()
```

### 5. Storage Modules (0% coverage) 🚨

#### Redis Storage
**Estimated Effort**: 8-10 hours

```java
// Token Storage
- testSaveToken_withValidToken_storesInRedis()
- testGetToken_withExistingToken_retrievesFromRedis()
- testDeleteToken_removesFromRedis()

// Expiration
- testTokenExpiration_withTTL_expiresAutomatically()
- testRefreshToken_updatesExpiration()

// Connection Handling
- testConnectionFailure_throwsStorageException()
- testReconnection_retriesOnFailure()

// Concurrent Access
- testConcurrentWrites_handlesProperly()
```

#### EhCache Storage
**Estimated Effort**: 6-8 hours

```java
// Token Storage
- testSaveToken_withValidToken_storesInCache()
- testGetToken_withExistingToken_retrievesFromCache()
- testDeleteToken_removesFromCache()

// Eviction Policy
- testCacheFull_evictsOldestEntry()
- testTokenExpiration_removesExpiredTokens()

// Configuration
- testCacheConfiguration_loadsCorrectly()
```

---

## Priority 2 (P2) - Medium Priority

### 6. Spring Integration Module (0% coverage)
**Estimated Effort**: 12-15 hours

```java
// Autoconfiguration
- testAutoConfiguration_withProperties_createsBean()
- testAutoConfiguration_withoutProperties_doesNotCreateBean()

// Spring Security Integration
- testOAuthFilter_validToken_allowsAccess()
- testOAuthFilter_invalidToken_deniesAccess()

// Bean Lifecycle
- testOAuthConfigBean_injectsCorrectly()
- testTokenStorageBean_configuresProperly()

// Configuration Properties
- testConfigurationProperties_bindCorrectly()
- testConfigurationProperties_validationWorks()
```

---

## Test Coverage Roadmap

### Phase 1 (Weeks 1-2): Critical Connectors
**Target**: 40% → 55% overall coverage
**Status**: ✅ **COMPLETE** (4/4 completed - 100% connector coverage)

- [x] **Facebook Connector**: 1 test → 44 tests (96.5% coverage) ✅ **DONE**
- [x] **Kakao Connector**: 1 test → 21 tests (94.1% coverage) ✅ **DONE**
- [x] **Google Connector**: 1 test → 43 tests (96.0% coverage) ✅ **DONE**
- [x] **Naver Connector**: 1 test → 17 tests (96.2% coverage) ✅ **DONE**

**Progress**:
- ✅ 125 new tests added (44 Facebook + 21 Kakao + 43 Google + 17 Naver)
- ✅ Facebook Connector complete (96.5% > 80% target)
- ✅ Kakao Connector complete (94.1% > 80% target)
- ✅ Google Connector complete (96.0% > 80% target)
- ✅ Naver Connector complete (96.2% > 90% target)
- ✅ **Average connector coverage: 95.7%** 🎉

**Deliverables** (Final):
- Target: 75+ new tests total
- **Result: 125 tests completed (167% of target) 🎉**
- **Phase 1: COMPLETE ✅**
- **All connectors: 100% completion (4/4) ✅**

### Phase 2 (Weeks 3-4): Core OAuth Client
**Target**: 55% → 65% overall coverage

- [ ] HttpRequest: 0% → 80% (10+ tests)
- [ ] DefaultOAuth2ResourceFunction: 0% → 80% (6+ tests)
- [ ] SBSingleInstances: 0% → 80% (5+ tests)
- [ ] Partial coverage improvements

**Deliverables**:
- 21+ new tests
- +10% coverage increase
- Core HTTP/resource handling tested

### Phase 3 (Weeks 5-6): Storage Modules
**Target**: 65% → 72% overall coverage

- [ ] Redis Storage: 0% → 70% (12+ tests)
- [ ] EhCache Storage: 0% → 70% (10+ tests)

**Deliverables**:
- 22+ new tests
- +7% coverage increase
- Token persistence tested

### Phase 4 (Weeks 7-8): Spring Integration & Edge Cases
**Target**: 72% → 75% overall coverage

- [ ] Spring Integration: 0% → 60% (15+ tests)
- [ ] Edge case coverage for oauth-client
- [ ] Integration tests for multi-provider scenarios

**Deliverables**:
- 15+ new tests
- +3% coverage increase
- Framework integration tested
- **75% overall coverage achieved** ✅

---

## Test Quality Standards

### Code Coverage Metrics
- **Instruction Coverage**: >75%
- **Branch Coverage**: >70%
- **Line Coverage**: >75%
- **Method Coverage**: >80%

### Test Requirements
- **Naming**: `test{Method}_{scenario}_{expectedBehavior}()`
- **Structure**: Given-When-Then pattern
- **Assertions**: Specific, not generic `assertTrue()`
- **Mocking**: Use Mockito for external dependencies
- **Data**: Use realistic test data (not "test", "foo", "bar")

### Test Categories
```java
@Category(UnitTest.class)        // Fast, isolated
@Category(IntegrationTest.class) // External dependencies
@Category(E2ETest.class)         // Full OAuth flow
```

---

## Success Metrics

### Coverage Targets by Module

| Module | Week 2 | Week 4 | Week 6 | Week 8 | Final |
|--------|--------|--------|--------|--------|-------|
| **oauth-client** | 60% | 70% | 75% | 80% | ✅ |
| **connector-naver** | 80% | 85% | 90% | 90% | ✅ |
| **connector-kakao** | 15% | 80% | 80% | 80% | ✅ |
| **connector-google** | 15% | 80% | 80% | 80% | ✅ |
| **connector-facebook** | 15% | 80% | 80% | 80% | ✅ |
| **storage-redis** | 0% | 0% | 70% | 70% | ✅ |
| **storage-ehcache** | 0% | 0% | 70% | 70% | ✅ |
| **integration-spring** | 0% | 0% | 0% | 60% | ✅ |
| **Overall** | 55% | 65% | 72% | 75% | ✅ |

### Quality Gates

Each phase must pass:
- ✅ All new tests pass
- ✅ No Checkstyle violations introduced
- ✅ No SpotBugs warnings introduced
- ✅ Coverage increase matches target
- ✅ Build time < 5 minutes
- ✅ PR review approved

---

## Tools & Infrastructure

### Test Frameworks
- **JUnit 4.13.2** - Test framework
- **Mockito 5.x** - Mocking framework
- **AssertJ 3.x** - Fluent assertions
- **WireMock 3.x** - HTTP mocking for connectors

### Coverage Tools
- **JaCoCo 0.8.12** - Coverage analysis
- **Maven Surefire 3.5.2** - Test execution
- **GitHub Actions** - CI/CD

### Development Workflow
```bash
# Run tests with coverage
mvn clean test jacoco:report

# View coverage report
open target/site/jacoco/index.html

# Run specific module tests
mvn test -pl oauth-connector/connector-kakao

# Run specific test class
mvn test -Dtest=OAuth2KakaoAccesstokenFunctionTest
```

---

## Risk Mitigation

### Risks & Mitigation

| Risk | Impact | Probability | Mitigation |
|------|--------|-------------|------------|
| **API changes break tests** | High | Medium | Use contract testing, provider versioning |
| **Network tests flaky** | Medium | High | Use WireMock, avoid real HTTP calls |
| **Slow test execution** | Medium | Medium | Parallel execution, mock external deps |
| **Coverage regression** | High | Low | GitHub Actions coverage checks, fail on decrease |
| **Test maintenance burden** | Medium | High | Centralize test utilities, use page objects |

---

## Next Steps

### Immediate Actions (This Week)
1. ✅ Create this test coverage plan
2. [ ] Set up WireMock for connector testing
3. [ ] Create test data fixtures for all providers
4. [ ] Start Phase 1: Facebook Connector tests

### Continuous Monitoring
- Weekly coverage reports
- Track coverage trend in CI/CD
- Update this plan as needed
- Review and adjust targets quarterly

---

## References

- [JaCoCo Documentation](https://www.jacoco.org/jacoco/trunk/doc/)
- [Mockito Guide](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- [OAuth 2.0 RFC 6749](https://tools.ietf.org/html/rfc6749)
- [TODO.md](../TODO.md) - Overall project roadmap
- [CONTRIBUTING.md](../CONTRIBUTING.md) - Testing guidelines

---

**Last Updated**: 2025-11-23
**Next Review**: 2025-12-06 (before Phase 2)
