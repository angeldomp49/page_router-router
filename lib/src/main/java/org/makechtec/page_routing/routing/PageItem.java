package org.makechtec.page_routing.routing;

import java.util.Map;

public interface PageItem {
    
    void performNavigation(Map<String, String> params);
    
}
