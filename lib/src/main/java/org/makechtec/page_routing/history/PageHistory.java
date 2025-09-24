package org.makechtec.page_routing.history;

import java.util.Map;
import java.util.Stack;

public class PageHistory {

    private final Stack<VisitedPage> pagesStack = new Stack<>();


    public <T> void addToHistory(String pageId, T page){
        addToHistory(pageId, page, Map.of());
    }

    public <T> void addToHistory(String pageId, T page, Map<String, String> args) {
        
        if(isTheCurrentPage(pageId)) {
            return;
        }
        
        VisitedPage newPage = new VisitedPage(pageId, page.getClass(), args);

        pagesStack.push(newPage);
    }

    public void removeOneFromHistory() {
        if (hasOnlyOnePage()) return;

        pagesStack.pop();
    }
    
    public boolean hasOnlyOnePage() {
        return pagesStack.size() == 1;
    }
    
    public boolean isTheCurrentPage(String pageId) {
        if (pagesStack.isEmpty()) return false;
        
        return pagesStack.peek().getPageId().equals(pageId);
    }

    public boolean isHistoryEmpty() {
        return pagesStack.isEmpty();
    }

    public VisitedPage peekCurrentPage() {
        return pagesStack.peek();
    }

    
}

