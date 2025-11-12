package utils;

import app.page.MainPage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BaseTest {
    private static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    private static final ThreadLocal<MainPage> mainPage = new ThreadLocal<>();
    private static final ThreadLocal<BrowserBridge> browserBridge = new ThreadLocal<>();

    protected static MainPage getMainPage() {
        return mainPage.get();
    }

    protected static BrowserBridge getBrowserBridge() {
        return browserBridge.get();
    }

    @BeforeClass(alwaysRun = true)
    public void baseBeforeClass() {

        browser.set(new Browser());
        browser.get().setup(Configuration.ZOOM_PERCENTAGE);

        browserBridge.set(new BrowserBridge(browser.get()));
        mainPage.set(new MainPage(browser.get()));
        browser.get().getDriver().get(Configuration.BASE_INSIDER_URL);
        browser.get().getDriver().manage().deleteAllCookies();

    }

    @BeforeClass(alwaysRun = true)
    public abstract void beforeClass();

    @AfterClass(alwaysRun = true)
    public void baseAfterClass() {
        browser.get().quitBrowser();
    }

}