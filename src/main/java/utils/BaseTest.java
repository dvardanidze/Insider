package utils;

import app.page.MainPage;
import io.qameta.allure.Allure;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

@Listeners({AllureTestNg.class, AllureScreenshotListener.class})
public abstract class BaseTest {
    private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static final ThreadLocal<MainPage> mainPage = new ThreadLocal<>();

    protected static MainPage getMainPage() {
        return mainPage.get();
    }

    protected static Browser getBrowser() {
        return browser.get();
    }

    @BeforeClass(alwaysRun = true)
    public void baseBeforeClass() {
        browser.set(new Browser());
        browser.get().setup(Configuration.ZOOM_PERCENTAGE);

        mainPage.set(new MainPage(browser.get()));
        browser.get().getDriver().get(Configuration.BASE_INSIDER_URL);
        browser.get().getDriver().manage().deleteAllCookies();

        Allure.step("Navigate to Insider home page: " + Configuration.BASE_INSIDER_URL);
    }

    @BeforeClass(alwaysRun = true)
    public abstract void beforeClass();

    @AfterClass(alwaysRun = true)
    public void baseAfterClass() {
        if (browser.get() != null) {
            browser.get().quitBrowser();
        }
    }
}