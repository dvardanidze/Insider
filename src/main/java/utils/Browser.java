package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import lombok.Getter;
import lombok.SneakyThrows;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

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

    public boolean isVisible(By by) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(by)).isDisplayed();
        } catch (TimeoutException ex) {
            return false;
        }
    }

    public boolean isVisible(By by, int actionWaitTime) {
        try {
            return getWait(actionWaitTime).until(ExpectedConditions.visibilityOfElementLocated(by)).isDisplayed();
        } catch (TimeoutException ex) {
            return false;
        }
    }

    public void click(By by) {
        WebElement webElement = wait.until(elementToBeClickable(by));
        webElement.click();
    }

    public void click(By by, int actionWaitTime) {
        WebElement webElement = getWait(actionWaitTime).until(elementToBeClickable(by));
        webElement.click();
    }

    @SneakyThrows
    public <T> T click(By by, Class<T> navigationClass) {
        this.click(by);

        return navigationClass.getDeclaredConstructor(Browser.class).newInstance(this);
    }

    @SneakyThrows
    public <T> T click(By by, Class<T> navigationClass, int initializeWaitTime) {
        this.click(by, initializeWaitTime);

        return navigationClass.getDeclaredConstructor(Browser.class, int.class).newInstance(this, initializeWaitTime);
    }

    @SneakyThrows
    public <T> T goToPage(String url, Class<T> navigationClass) {
        getDriver().get(url);
        return navigationClass.getDeclaredConstructor(Browser.class).newInstance(this);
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

    public void selectByVisibleText(By by, String visibleText) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(by));
        Select select = new Select(element);
        select.selectByVisibleText(visibleText);
    }

    public void waitForSelectOptions(By by, int minimumOptions) {
        wait.until((ExpectedCondition<Boolean>) driver -> {
            try {
                WebElement element = driver.findElement(by);
                if (!element.isDisplayed()) {
                    return false;
                }
                Select select = new Select(element);
                return select.getOptions().size() >= minimumOptions;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public void selectByVisibleText(By by, String visibleText, int minimumOptions) {
        waitForSelectOptions(by, minimumOptions);
        selectByVisibleText(by, visibleText);
    }

    public WebDriverWait getWait(int waitSeconds) {
        return new WebDriverWait(this.driver, Duration.ofSeconds(waitSeconds));
    }

    public byte[] takeScreenshot() {
        if (driver instanceof TakesScreenshot) {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        }
        return new byte[0];
    }

    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    public String waitForAndSwitchToNewWindow(String currentWindowHandle, int timeoutSeconds) {
        WebDriverWait wait = getWait(timeoutSeconds);
        wait.until(driver -> {
            java.util.Set<String> handles = driver.getWindowHandles();
            return handles.size() > 1;
        });
        
        java.util.Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(currentWindowHandle)) {
                driver.switchTo().window(handle);
                return handle;
            }
        }
        throw new TimeoutException("New window did not open within " + timeoutSeconds + " seconds");
    }

    public String waitForAndSwitchToNewWindow(String currentWindowHandle) {
        return waitForAndSwitchToNewWindow(currentWindowHandle, Configuration.DEFAULT_WAIT_TIME);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean urlContains(String expectedText) {
        return getCurrentUrl().contains(expectedText);
    }

    public void hoverAndClick(WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).click().perform();
    }

    public java.util.List<WebElement> findElementsInContainer(WebElement container, By locator) {
        return container.findElements(locator);
    }

    public WebElement waitForElementPresence(By by) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }

    @SneakyThrows
    public String switchToNewWindow(String originalWindowHandle) {
        return waitForAndSwitchToNewWindow(originalWindowHandle);
    }

}