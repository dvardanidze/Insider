package steps;

import app.page.career.AllOpenPositionsPage;
import app.page.career.CareersQualityAssurancePage;
import io.qameta.allure.Step;
import utils.Browser;
import utils.CommonSteps;
import utils.Configuration;

public class CareersQualityAssurancePageSteps extends CommonSteps<CareersQualityAssurancePageSteps> {

    private final CareersQualityAssurancePage qualityAssurancePage;

    public CareersQualityAssurancePageSteps(Browser browser, CareersQualityAssurancePage qualityAssurancePage) {
        super(browser, qualityAssurancePage);
        this.qualityAssurancePage = qualityAssurancePage;
    }

    @Step("Click 'See all QA jobs' button")
    public AllOpenPositionsPageSteps clickSeeAllQAJobs() {
        AllOpenPositionsPage allOpenPositionsPage = qualityAssurancePage.seeAllQAJobsButton.click(AllOpenPositionsPage.class, Configuration.DEFAULT_WAIT_TIME);
        return new AllOpenPositionsPageSteps(browser, allOpenPositionsPage);
    }
}

