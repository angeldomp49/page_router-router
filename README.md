# Page Routing Library

## Descripción

La Page Routing Library es una biblioteca Java ligera y flexible diseñada para manejar la navegación entre páginas de manera programática. Proporciona un sistema de enrutamiento simple que permite registrar generadores de páginas y navegar entre ellas utilizando identificadores únicos y parámetros personalizables.

## Dependencias

- **Java**: 17 o superior
- **JUnit Jupiter**: 5.12.1 (para testing)
- **Apache Commons Math**: 3.6.1
- **Google Guava**: 33.4.5-jre

## Instalación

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

## Uso

### Ejemplo básico

```java
import org.makechtec.page_routing.routing.PageRouter;
import org.makechtec.page_routing.routing.PageGenerator;
import java.util.Map;

// Crear una instancia del router
var router = new PageRouter();

// Definir generadores de páginas
PageGenerator homePage = () -> params -> 
    System.out.println("Navegado a la página de inicio");
    
PageGenerator aboutPage = () -> params -> 
    System.out.println("Navegado a la página acerca de");

// Registrar las páginas
router.registerAllPages(Map.of(
    "home", homePage,
    "about", aboutPage
));

// Navegar a una página
router.goToPage("home", Map.of());
```

### Ejemplo con parámetros

```java
PageGenerator profilePage = () -> params -> {
    String userId = params.get("userId");
    System.out.println("Navegado al perfil del usuario: " + userId);
};

router.registerAllPages(Map.of("profile", profilePage));

// Navegar con parámetros
router.goToPage("profile", Map.of("userId", "12345"));
```

## Changelog

### v1.0.0-BETA (Actual)
- Implementación inicial de la biblioteca de enrutamiento
- Soporte para registro y navegación de páginas
- Sistema de parámetros personalizable
- Interfaces `PageGenerator` y `PageItem` para flexibilidad
- Clase principal `PageRouter` para gestión de navegación
