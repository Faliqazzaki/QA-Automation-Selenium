package com.qa.automation.pages;

import com.qa.automation.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base class for all Page Objects, providing shared WebDriver access
 * and explicit-wait interaction helpers.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getTimeoutSeconds()));
    }

    /** Navigates the browser to the given URL. */
    protected void openUrl(String url) {
        driver.get(url);
    }

    /** Waits until the element located by {@code locator} is visible and returns it. */
    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until the element is clickable and performs a click. */
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** Clears existing text and types {@code text} into the visible element. */
    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /** Returns the visible text of the element located by {@code locator}. */
    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    /** Returns the current page title. */
    public String getTitle() {
        return driver.getTitle();
    }
}
