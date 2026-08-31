# AndroidDriver Bean Fix

## Problem
The tests were failing with:
```
NoSuchBeanDefinitionException: No qualifying bean of type 'io.appium.java_client.android.AndroidDriver' available
```

This occurred because `ApkManager` was trying to autowire an `AndroidDriver` bean, but the bean was never exposed to Spring's context. The driver was created internally in `AppiumDriverConfig` but not registered as a Spring bean.

## Solution

### 1. AppiumDriverConfig.java
- Added `@Bean` method `androidDriver()` to create and expose the AndroidDriver as a Spring-managed bean
- Removed the private driver field and `initDriver()` method (no longer needed)
- Updated `quitDriver()` to accept the driver as a parameter

### 2. AppiumHooks.java
- Added `@Autowired` injection for `AndroidDriver`
- Simplified `@Before` setup (driver initialization is now handled by Spring)
- Updated `@After` to pass the injected driver to `quitDriver()`

### 3. application-test.properties (NEW)
- Created test profile configuration for running tests
- Can be activated with `-Dspring.profiles.active=test` when running tests

## Running Tests

### With default profile (production config):
```bash
mvn clean test -Dtest=MainRunner -Dcucumber.filter.tags="@Test"
```

### With test profile:
```bash
mvn clean test -Dtest=MainRunner -Dcucumber.filter.tags="@Test" -Dspring.profiles.active=test
```

## Key Changes
- Spring now manages the AndroidDriver lifecycle
- The driver is created once when Spring context initializes
- All components can safely autowire the AndroidDriver
- Proper cleanup happens when the context shuts down
