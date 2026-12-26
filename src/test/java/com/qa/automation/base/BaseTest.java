package com.qa.automation.base;

import com.qa.automation.config.ConfigReader;
import com.qa.automation.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base class for TestNG test classes managing WebDriver setup and teardown per test method.
 */
public abstract class BaseTest {

    /** Initializes a fresh browser session before each test method. */
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver(ConfigReader.getBrowser(), ConfigReader.isHeadless());
    }

    /** Closes the browser session after each test method completes or fails. */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    /** Provides the active {@link WebDriver} for the current test thread. */
    protected WebDriver getDriver() {
        return DriverFactory.getDriver();
    }
}
