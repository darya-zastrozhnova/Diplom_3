package ru.yandex.practicum.utilits;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserUtilits {
    private WebDriver driver;

    public BrowserUtilits(String browserName) {
        this.driver = openBrowser(browserName);
    }

    private WebDriver openBrowser(String browserName) {
        switch (browserName.toUpperCase()) {
            case "CHROME":
                driver = new ChromeDriver();
                break;
            case "YANDEX":
                System.setProperty("webdriver.chrome.driver", "src/test/resources/yandexdriver.exe");
                ChromeOptions options = new ChromeOptions();
                options.setBinary("C:\\Users\\D\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
                return new ChromeDriver(options);
            default:
                throw new RuntimeException("Нераспознанный браузер: " + browserName);
        }
        return driver;
    }

    public WebDriver getDriver() {
        return this.driver;
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
