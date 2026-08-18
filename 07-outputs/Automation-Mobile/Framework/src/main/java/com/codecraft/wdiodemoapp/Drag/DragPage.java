package com.codecraft.wdiodemoapp.Drag;

import com.codecraft.wdiodemoapp.Utils.Base;
import com.codecraft.wdiodemoapp.Utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DragPage extends Base {

    private static final List<String> GRID_POSITIONS =
            List.of("l1", "c1", "r1", "l2", "c2", "r2", "l3", "c3", "r3");

    private final DragPageObjectRepository repo;

    public DragPage() {
        repo = new DragPageObjectRepository(DriverFactory.getDriverForFramework());
    }

    public boolean isDragScreenDisplayed() {
        waitUntilElementIsVisible(repo.dragScreen);
        return isElementVisible(repo.dragScreen);
    }

    private WebElement dropSlot(String position) {
        return driver.findElement(By.xpath("//*[@content-desc='drop-" + position + "']"));
    }

    private WebElement piece(String position) {
        return driver.findElement(By.xpath("//*[@content-desc='drag-" + position + "']"));
    }

    public int puzzlePieceCount() {
        return driver.findElements(By.xpath("//*[starts-with(@content-desc,'drag-')]")).size();
    }

    public int dropSlotCount() {
        return driver.findElements(By.xpath("//*[starts-with(@content-desc,'drop-')]")).size();
    }

    /** Drags one arbitrary available piece onto one arbitrary drop slot. */
    public void dragFirstAvailablePieceToSlot(String slotPosition) {
        List<WebElement> pieces = driver.findElements(By.xpath("//*[starts-with(@content-desc,'drag-')]"));
        if (pieces.isEmpty()) {
            throw new IllegalStateException("No draggable puzzle pieces found");
        }
        dragAndDrop(pieces.get(0), dropSlot(slotPosition));
    }

    public void dragPieceToMatchingSlot(String position) {
        dragAndDrop(piece(position), dropSlot(position));
    }

    public void resetPuzzle() {
        waitUntilElementIsClickable(repo.renewButton);
        repo.renewButton.click();
    }

    public boolean isCompletionMessageDisplayed() {
        return isElementVisible(repo.retryButton);
    }

    public void retryPuzzle() {
        waitUntilElementIsClickable(repo.retryButton);
        repo.retryButton.click();
    }

    public List<String> gridPositions() {
        return GRID_POSITIONS;
    }
}
