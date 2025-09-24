package org.makechtec.page_routing.history;

import java.util.Map;

public class VisitedPage {
    private final String pageId;
    private final Class<?> pageClass;
    private final Map<String, String> arguments;

    public VisitedPage(String pageId, Class<?> pageClass, Map<String, String> arguments) {
        this.pageId = pageId;
        this.pageClass = pageClass;
        this.arguments = arguments;
    }
    
    public String getPageId() {
        return pageId;
    }

    public Class<?> getPageClass() {
        return pageClass;
    }

    public Map<String, String> getArguments() {
        return arguments;
    }
}
