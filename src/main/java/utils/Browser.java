package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.Getter;
import lombok.SneakyThrows;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static java.lang.Thread.sleep;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

@Getter
public class Browser {

    private final WebDriver driver;
    private final JavascriptExecutor js;
    private final WebDriverWait wait;

    @SneakyThrows
    Browser() {

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> preferences = new HashMap<>();
        preferences.put("safebrowsing.enabled", true);

        options.setExperimentalOption("prefs", preferences);
        preferences.put("profile.default_content_setting_values.notifications", 2);
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--allow-running-insecure-content");

        WebDriverManager.chromedriver().setup();
        this.driver = new ChromeDriver(options);

        js = (JavascriptExecutor) driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(Configuration.DEFAULT_WAIT_TIME));
    }

    public void quitBrowser() {
        this.driver.quit();
    }

    public void setZoom(int percent) {
        this.driver.get("chrome://settings/");
        this.js.executeScript("chrome.settingsPrivate.setDefaultZoom(%f);".formatted(percent / 100.0));
    }

    public void setup(int zoomPercentage) {
        this.driver.manage().window().maximize();
        setZoom(zoomPercentage);
    }

    public WebDriverWait getWait(int waitSeconds) {
        return new WebDriverWait(this.driver, Duration.ofSeconds(waitSeconds));
    }

    public boolean isVisible(By by) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).isDisplayed();
        } catch (TimeoutException ex) {
            return false;
        }
    }

    @SneakyThrows
    public void click(By by) {
        sleep(1000);
        WebElement webElement = wait.until(elementToBeClickable(by));
        webElement.click();
    }

    public ExpectedCondition<WebElement> elementToBeClickable(By locator) {
        return driver -> {
            try {
                WebElement element = visibilityOfElementLocated(locator).apply(driver);
                String classAttribute = element != null ? element.getDomAttribute("class") : "";
                return (element != null && element.isEnabled() && (classAttribute == null || !classAttribute.contains("x-disabled"))) ? element : null;
            } catch (StaleElementReferenceException e) {
                return null;
            }
        };
    }
}