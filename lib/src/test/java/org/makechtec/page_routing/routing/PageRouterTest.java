package org.makechtec.page_routing.routing;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PageRouterTest {

    @Test
    void goToPage() {
        
        var router = new PageRouter();
        
        PageGenerator homePage = () -> params -> System.out.println("Navigated to Home Page");
        PageGenerator aboutPage = () -> params -> System.out.println("Navigated to About Page");
        
        router.registerAllPages(Map.of(
                "home",
                homePage,
                "about",
                aboutPage
        ));
        
        router.goToPage("home", Map.of());
        
    }
    
    
    
}