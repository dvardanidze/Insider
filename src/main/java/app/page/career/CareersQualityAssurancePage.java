package app.page.career;

import app.component.common.ButtonComponent;
import app.page.LayoutPage;
import org.openqa.selenium.By;
import utils.Browser;

public class CareersQualityAssurancePage extends LayoutPage {

    public final ButtonComponent seeAllQAJobsButton;

    public CareersQualityAssurancePage(Browser browser) {
        super(browser);
        seeAllQAJobsButton = new ButtonComponent(browser, "//section[@id='page-head']//a");
    }

    public CareersQualityAssurancePage(Browser browser, int initializeWaitTime) {
        super(browser, initializeWaitTime);
        seeAllQAJobsButton = new ButtonComponent(browser, "//section[@id='page-head']//a");
    }

    @Override
    public void waitUntilVisibility(int initializeWaitTime) {
        assert browser.isVisible(By.xpath("//section[@id='page-head']//a"), initializeWaitTime);
    }
}
