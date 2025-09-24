# Bibliothèque de Routage de Pages

## Description

La Bibliothèque de Routage de Pages est une bibliothèque Java légère et flexible conçue pour gérer la navigation entre pages de manière programmatique. Elle fournit un système de routage simple qui permet d'enregistrer des générateurs de pages et de naviguer entre elles en utilisant des identifiants uniques et des paramètres personnalisables.

## Dépendances

- **Java** : 17 ou supérieur
- **JUnit Jupiter** : 5.12.1 (pour les tests)
- **Apache Commons Math** : 3.6.1
- **Google Guava** : 33.4.5-jre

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

## Utilisation

### Exemple de Base

```java
import org.makechtec.page_routing.routing.PageRouter;
import org.makechtec.page_routing.routing.PageGenerator;
import java.util.Map;

// Créer une instance du routeur
var router = new PageRouter();

// Définir les générateurs de pages
PageGenerator homePage = () -> params -> 
    System.out.println("Navigation vers la page d'accueil");
    
PageGenerator aboutPage = () -> params -> 
    System.out.println("Navigation vers la page à propos");

// Enregistrer les pages
router.registerAllPages(Map.of(
    "home", homePage,
    "about", aboutPage
));

// Naviguer vers une page
router.goToPage("home", Map.of());
```

### Exemple avec Paramètres

```java
PageGenerator profilePage = () -> params -> {
    String userId = params.get("userId");
    System.out.println("Navigation vers le profil utilisateur : " + userId);
};

router.registerAllPages(Map.of("profile", profilePage));

// Naviguer avec des paramètres
router.goToPage("profile", Map.of("userId", "12345"));
```

## Historique des Modifications

### v1.0.0-BETA (Actuelle)
- Implémentation initiale de la bibliothèque de routage
- Support pour l'enregistrement et la navigation des pages
- Système de paramètres personnalisable
- Interfaces `PageGenerator` et `PageItem` pour la flexibilité
- Classe principale `PageRouter` pour la gestion de la navigation
