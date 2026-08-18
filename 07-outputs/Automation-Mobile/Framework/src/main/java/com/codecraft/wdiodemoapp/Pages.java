package com.codecraft.wdiodemoapp;

import com.codecraft.wdiodemoapp.Drag.DragPage;
import com.codecraft.wdiodemoapp.Forms.FormsPage;
import com.codecraft.wdiodemoapp.Home.HomePage;
import com.codecraft.wdiodemoapp.Login.LoginPage;
import com.codecraft.wdiodemoapp.Navigation.NavigationPage;
import com.codecraft.wdiodemoapp.Permissions.PermissionsPage;
import com.codecraft.wdiodemoapp.Swipe.SwipePage;
import com.codecraft.wdiodemoapp.Webview.WebviewPage;

public class Pages {

    private static <T> T getPage(Class<T> pageType) {
        try {
            return pageType.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Unable to instantiate page: " + pageType.getName(), e);
        }
    }

    public static HomePage HomePage() {
        return getPage(HomePage.class);
    }

    public static NavigationPage NavigationPage() {
        return getPage(NavigationPage.class);
    }

    public static WebviewPage WebviewPage() {
        return getPage(WebviewPage.class);
    }

    public static LoginPage LoginPage() {
        return getPage(LoginPage.class);
    }

    public static FormsPage FormsPage() {
        return getPage(FormsPage.class);
    }

    public static SwipePage SwipePage() {
        return getPage(SwipePage.class);
    }

    public static DragPage DragPage() {
        return getPage(DragPage.class);
    }

    public static PermissionsPage PermissionsPage() {
        return getPage(PermissionsPage.class);
    }
}
