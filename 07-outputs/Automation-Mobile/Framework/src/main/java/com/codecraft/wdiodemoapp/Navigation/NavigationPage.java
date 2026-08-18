package com.codecraft.wdiodemoapp.Navigation;

import com.codecraft.wdiodemoapp.Utils.Base;
import com.codecraft.wdiodemoapp.Utils.DriverFactory;

public class NavigationPage extends Base {

    private final NavigationPageObjectRepository repo;

    public NavigationPage() {
        repo = new NavigationPageObjectRepository(DriverFactory.getDriverForFramework());
    }

    public void goToWebviewTab() {
        waitUntilElementIsClickable(repo.tabWebview);
        repo.tabWebview.click();
    }

    public void goToLoginTab() {
        waitUntilElementIsClickable(repo.tabLogin);
        repo.tabLogin.click();
    }

    public void goToFormsTab() {
        waitUntilElementIsClickable(repo.tabForms);
        repo.tabForms.click();
    }

    public void goToSwipeTab() {
        waitUntilElementIsClickable(repo.tabSwipe);
        repo.tabSwipe.click();
    }

    public void goToDragTab() {
        waitUntilElementIsClickable(repo.tabDrag);
        repo.tabDrag.click();
    }

    public void goToHomeTab() {
        waitUntilElementIsClickable(repo.tabHome);
        repo.tabHome.click();
    }

    public void openMenu() {
        waitUntilElementIsClickable(repo.tabMenu);
        repo.tabMenu.click();
        waitUntilElementIsVisible(repo.sideMenuPanel);
    }

    public boolean isSideMenuDisplayed() {
        return isElementVisible(repo.sideMenuPanel);
    }

    public void goToPermissionsViaSideMenu() {
        openMenu();
        waitUntilElementIsClickable(repo.sideMenuItemPermissions);
        repo.sideMenuItemPermissions.click();
    }

    public void goToDataManagementViaSideMenu() {
        openMenu();
        waitUntilElementIsClickable(repo.sideMenuItemDataManagement);
        repo.sideMenuItemDataManagement.click();
    }

    public boolean isSideMenuItemVisible(String module) {
        return switch (module.toLowerCase()) {
            case "home" -> isElementVisible(repo.sideMenuItemHome);
            case "webview" -> isElementVisible(repo.sideMenuItemWebview);
            case "login" -> isElementVisible(repo.sideMenuItemLogin);
            case "forms" -> isElementVisible(repo.sideMenuItemForms);
            case "swipe" -> isElementVisible(repo.sideMenuItemSwipe);
            case "drag" -> isElementVisible(repo.sideMenuItemDrag);
            case "permissions" -> isElementVisible(repo.sideMenuItemPermissions);
            case "data-management" -> isElementVisible(repo.sideMenuItemDataManagement);
            default -> false;
        };
    }
}
