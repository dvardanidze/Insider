package jobFilteringTest;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import steps.AllOpenPositionsPageSteps;
import steps.CareersPageSteps;
import steps.CareersQualityAssurancePageSteps;
import steps.MainPageSteps;
import utils.BaseTest;

@Epic("Insider Career Portal")
@Feature("Job Application Flow")
@Story("Jobs Filtering and Verification")
public class JobFilteringTest extends BaseTest {

    MainPageSteps mainPageSteps;
    CareersPageSteps careersPageSteps;
    CareersQualityAssurancePageSteps qaPageSteps;
    AllOpenPositionsPageSteps allOpenPositionsPageSteps;
    JobFilteringTestData testData;

    @BeforeClass(alwaysRun = true)
    @Override
    public void beforeClass() {
        mainPageSteps = new MainPageSteps(getBrowser(), getMainPage());
    }

    @Test
    @Description("Verify job filtering functionality: Filter QA jobs by Location (Istanbul, Turkiye) and Department (Quality Assurance)")
    public void testFilterQAJobsByLocationAndDepartment() {

        testData = JobFilteringTestData.qaJobsInIstanbul();

        mainPageSteps
                .verifyHomePageIsOpened()
                .clickCompanyOnNavigationBar();

        careersPageSteps = mainPageSteps
                .clickCareersOptionInCompanyDropdown();

        careersPageSteps
                .verifyAllBlocksAreDisplayed();

        qaPageSteps = careersPageSteps
                .navigateToQualityAssurancePage(testData.getQualityAssuranceURL());

        allOpenPositionsPageSteps = qaPageSteps
                .clickSeeAllQAJobs();

        allOpenPositionsPageSteps
                .waitForJobsAPILFinished()
                .selectLocation(testData.getLocation())
                .selectDepartment(testData.getDepartment());

        allOpenPositionsPageSteps
                .verifyFilteredJobs(
                        testData.getExpectedPosition(),
                        testData.getExpectedDepartment(),
                        testData.getExpectedLocation())
                .hoverAndClickOnViewRole()
                .verifyLeverPage(testData.getLeverUrlPattern());
    }

}
