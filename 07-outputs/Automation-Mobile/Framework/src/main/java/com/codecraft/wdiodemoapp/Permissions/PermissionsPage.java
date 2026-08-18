package com.codecraft.wdiodemoapp.Permissions;

import com.codecraft.wdiodemoapp.Utils.Base;
import com.codecraft.wdiodemoapp.Utils.DriverFactory;
import org.openqa.selenium.WebElement;

public class PermissionsPage extends Base {

    private final PermissionsPageObjectRepository repo;

    public PermissionsPage() {
        repo = new PermissionsPageObjectRepository(DriverFactory.getDriverForFramework());
    }

    public boolean isPermissionsScreenDisplayed() {
        waitUntilElementIsVisible(repo.permissionsScreen);
        return isElementVisible(repo.permissionsScreen);
    }

    private WebElement switchFor(String permission) {
        return switch (permission.toLowerCase()) {
            case "camera" -> repo.cameraSwitch;
            case "microphone" -> repo.microphoneSwitch;
            case "location" -> repo.locationSwitch;
            case "photos" -> repo.photosSwitch;
            default -> throw new IllegalArgumentException("Unknown permission: " + permission);
        };
    }

    public boolean isPermissionGranted(String permission) {
        WebElement toggle = switchFor(permission);
        waitUntilElementIsVisible(toggle);
        return "true".equalsIgnoreCase(toggle.getAttribute("checked"));
    }

    public void togglePermission(String permission) {
        WebElement toggle = switchFor(permission);
        waitUntilElementIsClickable(toggle);
        toggle.click();
    }
}
