package org.makechtec.page_routing.routing;

import java.util.HashMap;
import java.util.Map;

public class PageRouter {
    
    private final Map<String, PageGenerator> pages = new HashMap<>();
    
    public void registerAllPages(Map<String, PageGenerator> pages){
        this.pages.putAll(pages);
    }

    public void goToPage(String pageId, Map<String, String> params) {
        var pageGenerator = pages.get(pageId);
        if(pageGenerator == null) {
            throw new IllegalArgumentException("No page registered with id: " + pageId);
        }
        
        pageGenerator.generatePage().performNavigation(params);
    }

    public void goToPage(String pageId) {
        var pageGenerator = pages.get(pageId);
        if(pageGenerator == null) {
            throw new IllegalArgumentException("No page registered with id: " + pageId);
        }

        pageGenerator.generatePage().performNavigation(Map.of());
    }
    
}
