# Page Routing Library

## Description

The Page Routing Library is a lightweight and flexible Java library designed to handle programmatic page navigation. It provides a simple routing system that allows you to register page generators and navigate between them using unique identifiers and customizable parameters.

## Dependencies

- **Java**: 17 or higher
- **JUnit Jupiter**: 5.12.1 (for testing)
- **Apache Commons Math**: 3.6.1
- **Google Guava**: 33.4.5-jre

## Installation

### Maven

```xml
<dependency>
    <groupId>org.makechtec.page_routing</groupId>
    <artifactId>routing</artifactId>
    <version>1.0.0-BETA</version>
</dependency>
```

### Gradle

```gradle
implementation 'org.makechtec.page_routing:routing:1.0.0-BETA'
```

### Gradle Kotlin DSL

```kotlin
implementation("org.makechtec.page_routing:routing:1.0.0-BETA")
```

## Usage

### Basic Example

```java
import org.makechtec.page_routing.routing.PageRouter;
import org.makechtec.page_routing.routing.PageGenerator;
import java.util.Map;

// Create a router instance
var router = new PageRouter();

// Define page generators
PageGenerator homePage = () -> params -> 
    System.out.println("Navigated to Home Page");
    
PageGenerator aboutPage = () -> params -> 
    System.out.println("Navigated to About Page");

// Register pages
router.registerAllPages(Map.of(
    "home", homePage,
    "about", aboutPage
));

// Navigate to a page
router.goToPage("home", Map.of());
```

### Example with Parameters

```java
PageGenerator profilePage = () -> params -> {
    String userId = params.get("userId");
    System.out.println("Navigated to user profile: " + userId);
};

router.registerAllPages(Map.of("profile", profilePage));

// Navigate with parameters
router.goToPage("profile", Map.of("userId", "12345"));
```

## Changelog

### v1.0.0-BETA (Current)
- Initial routing library implementation
- Support for page registration and navigation
- Customizable parameter system
- `PageGenerator` and `PageItem` interfaces for flexibility
- Main `PageRouter` class for navigation management
