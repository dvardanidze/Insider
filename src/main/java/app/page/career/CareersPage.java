package app.page.career;

import app.component.common.SectionsComponent;
import app.page.LayoutPage;
import org.openqa.selenium.By;
import utils.Browser;

public class CareersPage extends LayoutPage {

    public final SectionsComponent locations;
    public final SectionsComponent teams;
    public final SectionsComponent lifeAtInsider;

    public CareersPage(Browser browser) {
        super(browser);
        locations = new SectionsComponent(browser, "//div[@id='location-slider']", "//li");
        teams = new SectionsComponent(browser, "//section[@id='career-find-our-calling']", "//div");
        lifeAtInsider = new SectionsComponent(browser, "//h2[text()='Life at Insider']//ancestor::section", "//div[contains(@class, 'swiper-slide')]");

    }

    public CareersPage(Browser browser, int initializeWaitTime) {
        super(browser, initializeWaitTime);
        locations = new SectionsComponent(browser, "//div[@id='location-slider']", "//li");
        teams = new SectionsComponent(browser, "//section[@id='career-find-our-calling']", "//div");
        lifeAtInsider = new SectionsComponent(browser, "//h2[text()='Life at Insider']//ancestor::section", "//div[contains(@class, 'swiper-slide')]");

    }

    @Override
    public void waitUntilVisibility(int initializeWaitTime) {
        assert browser.isVisible(By.id("location-slider"), initializeWaitTime);
    }
}
