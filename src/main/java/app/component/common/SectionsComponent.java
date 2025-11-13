package app.component.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.Browser;

import java.util.List;

public class SectionsComponent extends CommonComponent {

    private final By tagList;

    public SectionsComponent(Browser browser, String containerXpath, String tagList) {
        super(browser, containerXpath);
        this.tagList = By.xpath(this.containerXpath + tagList);
    }

    public List<WebElement> getList() {

        return browser.getDriver().findElements(this.tagList);

    }

}
