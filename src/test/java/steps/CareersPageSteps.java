package steps;

import app.page.career.CareersPage;
import app.page.career.CareersQualityAssurancePage;
import io.qameta.allure.Step;
import org.testng.Assert;
import utils.Browser;
import utils.CommonSteps;

public class CareersPageSteps extends CommonSteps<CareersPageSteps> {

    private final CareersPage careersPage;

    public CareersPageSteps(Browser browser, CareersPage careersPage) {
        super(browser, careersPage);
        this.careersPage = careersPage;
    }

    @Step("Verify Locations block is displayed")
    public CareersPageSteps verifyLocationsAreDisplayed() {
        Assert.assertFalse(careersPage.locations.getList().isEmpty(), 
            "Locations block is empty");
        Assert.assertTrue(careersPage.locations.getList().get(0).isDisplayed(), 
            "Locations block is not displayed");
        return this;
    }

    @Step("Verify Teams block is displayed")
    public CareersPageSteps verifyTeamsAreDisplayed() {
        Assert.assertFalse(careersPage.teams.getList().isEmpty(), 
            "Teams block is empty");
        Assert.assertTrue(careersPage.teams.getList().get(0).isDisplayed(), 
            "Teams block is not displayed");
        return this;
    }

    @Step("Verify Life at Insider block is displayed")
    public CareersPageSteps verifyLifeAtInsiderIsDisplayed() {
        Assert.assertFalse(careersPage.lifeAtInsider.getList().isEmpty(), 
            "Life at Insider block is empty");
        return this;
    }

    @Step("Verify all blocks (Locations, Teams, Life at Insider) are displayed")
    public CareersPageSteps verifyAllBlocksAreDisplayed() {
        verifyLocationsAreDisplayed();
        verifyTeamsAreDisplayed();
        verifyLifeAtInsiderIsDisplayed();
        return this;
    }

    @Step("Navigate to Quality Assurance careers page")
    public CareersQualityAssurancePageSteps navigateToQualityAssurancePage(String url) {
        CareersQualityAssurancePage qualityAssurancePage = goToPage(
            url,
            CareersQualityAssurancePage.class
        );
        return new CareersQualityAssurancePageSteps(browser, qualityAssurancePage);
    }
}

