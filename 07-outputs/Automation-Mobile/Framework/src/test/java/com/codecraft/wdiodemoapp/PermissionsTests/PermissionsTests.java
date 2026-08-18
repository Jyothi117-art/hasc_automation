package com.codecraft.wdiodemoapp.PermissionsTests;

import com.codecraft.wdiodemoapp.FrameWork.TestBase;
import com.codecraft.wdiodemoapp.Pages;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * The suite runs with Appium's {@code autoGrantPermissions} capability enabled for CI stability,
 * so all 4 permission switches are pre-granted before these tests observe them (verified live —
 * see AutomationSummary.md). These tests therefore assert the switches' granted state and their
 * ability to toggle, rather than a literal native OS permission dialog appearing.
 */
public class PermissionsTests extends TestBase {

    @Test(description = "TC-PERM-001/002 (adjusted): Camera permission switch reflects granted state",
            groups = {"smoke", "regression"})
    public void verifyCameraPermissionGranted() {
        Pages.NavigationPage().goToPermissionsViaSideMenu();
        Assert.assertTrue(Pages.PermissionsPage().isPermissionsScreenDisplayed());
        Assert.assertTrue(Pages.PermissionsPage().isPermissionGranted("camera"),
                "Camera permission switch should reflect the granted state under autoGrantPermissions");
    }

    @Test(description = "TC-PERM-004 (adjusted): Microphone permission switch reflects granted state", groups = {"regression"})
    public void verifyMicrophonePermissionGranted() {
        Pages.NavigationPage().goToPermissionsViaSideMenu();
        Assert.assertTrue(Pages.PermissionsPage().isPermissionGranted("microphone"));
    }

    @Test(description = "TC-PERM-005 (adjusted): Location permission switch reflects granted state", groups = {"regression"})
    public void verifyLocationPermissionGranted() {
        Pages.NavigationPage().goToPermissionsViaSideMenu();
        Assert.assertTrue(Pages.PermissionsPage().isPermissionGranted("location"));
    }

    @Test(description = "TC-PERM-006 (adjusted): Photo library permission switch reflects granted state", groups = {"regression"})
    public void verifyPhotoLibraryPermissionGranted() {
        Pages.NavigationPage().goToPermissionsViaSideMenu();
        Assert.assertTrue(Pages.PermissionsPage().isPermissionGranted("photos"));
    }

    @Test(description = "TC-PERM-003 (adjusted): Toggling a permission switch changes its state", groups = {"regression"})
    public void verifyTogglingPermissionSwitchChangesState() {
        Pages.NavigationPage().goToPermissionsViaSideMenu();
        boolean before = Pages.PermissionsPage().isPermissionGranted("camera");
        Pages.PermissionsPage().togglePermission("camera");
        boolean after = Pages.PermissionsPage().isPermissionGranted("camera");
        Assert.assertNotEquals(after, before, "Camera permission switch should flip state when tapped");
        // Restore original state so other tests in the suite see a consistent starting point.
        Pages.PermissionsPage().togglePermission("camera");
    }
}
