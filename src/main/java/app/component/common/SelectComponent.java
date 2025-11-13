package app.component.common;

import org.openqa.selenium.By;
import utils.Browser;

public class SelectComponent extends CommonComponent {

    private final By selectLocator;

    public SelectComponent(Browser browser, String containerXpath) {
        super(browser, containerXpath);
        this.selectLocator = By.xpath(this.containerXpath);
    }

    public void selectOption(String visibleText, int minimumOptions) {
        browser.selectByVisibleText(selectLocator, visibleText, minimumOptions);
    }

}
