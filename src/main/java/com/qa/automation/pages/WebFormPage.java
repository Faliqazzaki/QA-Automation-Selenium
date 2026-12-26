package com.qa.automation.pages;

import com.qa.automation.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing Selenium's sample web form page.
 */
public class WebFormPage extends BasePage {

    private static final By TEXT_INPUT = By.id("my-text-id");
    private static final By SUBMIT_BUTTON = By.cssSelector("button");
    private static final By MESSAGE_TEXT = By.id("message");

    public WebFormPage(WebDriver driver) {
        super(driver);
    }

    /** Opens the web form page configured in {@code config.properties}. */
    public WebFormPage open() {
        openUrl(ConfigReader.getBaseUrl());
        return this;
    }

    /** Types a value into the text input field. */
    public WebFormPage enterText(String value) {
        type(TEXT_INPUT, value);
        return this;
    }

    /** Clicks the form submit button. */
    public WebFormPage submit() {
        click(SUBMIT_BUTTON);
        return this;
    }

    /** Returns the confirmation message displayed after submitting the form. */
    public String getConfirmationMessage() {
        return getText(MESSAGE_TEXT);
    }
}
