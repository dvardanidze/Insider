package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class BrowserBridge {
    private final Browser browser;

    public BrowserBridge(Browser browser) {
        this.browser = browser;
    }

    public byte[] takeScreenShot() {
        return ((TakesScreenshot) browser.getDriver()).getScreenshotAs(OutputType.BYTES);
    }

    public String getTitle() {
        return browser.getDriver().getTitle();
    }

    public void reloadPage() {
        browser.getDriver().navigate().refresh();
    }
}
