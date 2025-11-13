package app.page.career;

import app.component.common.SelectComponent;
import app.page.LayoutPage;
import org.openqa.selenium.By;
import utils.Browser;

public class AllOpenPositionsPage extends LayoutPage {

    public final SelectComponent
            locationSelect,
            departmentSelect;

    public final By
            jobsListContainerBy,
            resultCounterBy,
            positionsBy,
            departmentsBy,
            viewRoleBy,
            locationsBy;

    public AllOpenPositionsPage(Browser browser) {
        super(browser);
        locationSelect = new SelectComponent(browser, "//select[@id='filter-by-location']");
        departmentSelect = new SelectComponent(browser, "//select[@id='filter-by-department']");

        jobsListContainerBy = By.id("jobs-list");
        resultCounterBy = By.id("resultCounter");
        positionsBy = By.cssSelector("p.position-title, p[class*='position-title']");
        departmentsBy = By.cssSelector("p.position-department, p[class*='position-department']");
        locationsBy = By.cssSelector("p.position-location, p[class*='position-location']");
        viewRoleBy = By.xpath("//div[@id='jobs-list']//a");
    }

    public AllOpenPositionsPage(Browser browser, int initializeWaitTime) {
        super(browser, initializeWaitTime);
        locationSelect = new SelectComponent(browser, "//select[@id='filter-by-location']");
        departmentSelect = new SelectComponent(browser, "//select[@id='filter-by-department']");

        jobsListContainerBy = By.id("jobs-list");
        resultCounterBy = By.id("resultCounter");
        positionsBy = By.xpath(".//p[contains(@class, 'position-title')]");
        departmentsBy = By.xpath(".//p[contains(@class, 'position-department')]");
        locationsBy = By.xpath(".//p[contains(@class, 'position-location')]");
        viewRoleBy = By.xpath("//div[@id='jobs-list']//a");
    }

    @Override
    public void waitUntilVisibility(int initializeWaitTime) {
        assert browser.isVisible(By.id("jobs-list"), initializeWaitTime);
    }

}
