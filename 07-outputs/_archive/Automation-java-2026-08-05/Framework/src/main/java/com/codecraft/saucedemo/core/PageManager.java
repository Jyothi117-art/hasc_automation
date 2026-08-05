package com.codecraft.saucedemo.core;

import com.microsoft.playwright.Page;

import java.util.HashMap;
import java.util.Map;

/**
 * ThreadLocal registry for "the current page." Supports registering additional
 * pages for popups/new tabs. {@code PageFactory} always resolves the active page
 * through this class, never a field passed around manually.
 */
public final class PageManager {

    private static final ThreadLocal<Page> mainPage = new ThreadLocal<>();
    private static final ThreadLocal<Map<String, Page>> extraPages = ThreadLocal.withInitial(HashMap::new);

    private PageManager() {
    }

    public static void setMainPage(Page page) {
        mainPage.set(page);
    }

    public static Page getPage() {
        return mainPage.get();
    }

    public static void addPage(String name, Page page) {
        extraPages.get().put(name, page);
    }

    public static Page getPage(String name) {
        return extraPages.get().get(name);
    }

    public static void clear() {
        mainPage.remove();
        extraPages.remove();
    }
}
