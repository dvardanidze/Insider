package utils;

import app.page.MainPage;
import app.page.Page;

public class CommonSteps<T> {

    protected MainPage mainPage;
    protected Browser browser;

    public CommonSteps(Browser browser, MainPage mainPage) {
        this.mainPage = mainPage;
        this.browser = browser;
    }

    public CommonSteps(Browser browser, Page page) {
        this.browser = browser;
        if (page instanceof MainPage) {
            this.mainPage = (MainPage) page;
        }
    }

    public <P> P goToPage(String url, Class<P> navigationClass) {
        return browser.goToPage(url, navigationClass);
    }

}