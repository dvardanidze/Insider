package utils;

import app.page.MainPage;

@SuppressWarnings("unchecked")
public class CommonSteps<T> {

    protected MainPage mainPage;
    protected final BrowserBridge browserBridge;
    protected Browser browser;

    public CommonSteps(BrowserBridge browserBridge, MainPage mainPage) {
        this.mainPage = mainPage;
        this.browserBridge = browserBridge;
    }

    public T reloadPage() {
        browserBridge.reloadPage();
        return (T) this;
    }

}