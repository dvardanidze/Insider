package utils;

import io.qameta.allure.Allure;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class AllureScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Browser browser = BaseTest.getBrowser();
        if (browser != null) {
            try {
                byte[] screenshot = browser.takeScreenshot();
                if (screenshot.length > 0) {
                    String testName = result.getMethod().getMethodName();
                    Allure.addAttachment(
                            "Screenshot on failure: " + testName,
                            "image/png",
                            new ByteArrayInputStream(screenshot),
                            ".png"
                    );
                }
            } catch (Exception e) {
                System.err.println("Failed to capture screenshot: " + e.getMessage());
            }
        }
    }
}

