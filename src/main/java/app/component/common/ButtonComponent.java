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

    public void isVisible() {
        browser.isVisible(a);
    }


}