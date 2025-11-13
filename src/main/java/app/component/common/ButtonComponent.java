package app.component.common;

import org.openqa.selenium.By;
import utils.Browser;

public class ButtonComponent extends CommonComponent {

    private final By a;

    public ButtonComponent(Browser browser, String containerXpath) {
        super(browser, containerXpath);
        a = By.xpath(this.containerXpath);
    }

    public void click() {
        browser.click(a);
    }

    public <T> T click(Class<T> navigationClass) {
        return browser.click(a, navigationClass);
    }

    public <T> T click(Class<T> navigationClass, int initializeWaitTime) {
        return browser.click(a, navigationClass, initializeWaitTime);
    }

    public void isVisible() {
        browser.isVisible(a);
    }


}