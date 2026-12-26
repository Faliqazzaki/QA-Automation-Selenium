package com.qa.automation.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Locale;

/**
 * Manages thread-safe {@link WebDriver} instances via {@link ThreadLocal}
 * and encapsulates browser creation using the Factory pattern.
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<>();

    private DriverFactory() {
    }

    /** Initializes a new {@link WebDriver} for the current thread. */
    public static void initDriver(String browser, boolean headless) {
        if (DRIVER_THREAD_LOCAL.get() != null) {
            return;
        }
        WebDriver driver = createDriver(browser, headless);
        driver.manage().window().maximize();
        DRIVER_THREAD_LOCAL.set(driver);
    }

    /** Returns the active {@link WebDriver} bound to the current thread. */
    public static WebDriver getDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized for the current thread.");
        }
        return driver;
    }

    /** Quits the current thread's {@link WebDriver} and clears its {@link ThreadLocal} reference. */
    public static void quitDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver == null) {
            return;
        }
        try {
            driver.quit();
        } finally {
            DRIVER_THREAD_LOCAL.remove();
        }
    }

    private static WebDriver createDriver(String browser, boolean headless) {
        return switch (browser.toLowerCase(Locale.ROOT).trim()) {
            case "firefox" -> createFirefoxDriver(headless);
            case "chrome" -> createChromeDriver(headless);
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser + ". Supported values: firefox, chrome.");
        };
    }

    private static WebDriver createFirefoxDriver(boolean headless) {
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("-headless");
        }
        return new FirefoxDriver(options);
    }

    private static WebDriver createChromeDriver(boolean headless) {
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        return new ChromeDriver(options);
    }
}
