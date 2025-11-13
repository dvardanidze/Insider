package steps;

import app.page.career.AllOpenPositionsPage;
import io.qameta.allure.Step;
import lombok.SneakyThrows;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import utils.Browser;
import utils.CommonSteps;
import utils.Configuration;

import java.util.List;

public class AllOpenPositionsPageSteps extends CommonSteps<AllOpenPositionsPageSteps> {

    private final AllOpenPositionsPage allOpenPositionsPage;
    String currentUrl;

    public AllOpenPositionsPageSteps(Browser browser, AllOpenPositionsPage allOpenPositionsPage) {
        super(browser, allOpenPositionsPage);
        this.allOpenPositionsPage = allOpenPositionsPage;
    }

    /**
     * The application makes multiple API calls to fetch opening jobs when it should
     * only make a single call. The method waits for this text to appear and then adds an
     * additional delay to ensure all API calls have finished before proceeding with further actions.
     * TODO: Remove this workaround once the bug is fixed (API should only be called once).
     *
     */
    @Step("Wait until jobs API finishes calling")
    @SneakyThrows
    public AllOpenPositionsPageSteps waitForJobsAPILFinished() {

        browser.getWait(Configuration.MAX_WAIT_TIME)
                .until(ExpectedConditions.textToBePresentInElementLocated(
                        allOpenPositionsPage.resultCounterBy,
                        "Showing 1 -"
                ));

        browser.getWait(Configuration.MAX_WAIT_TIME)
                .until(ExpectedConditions.textToBePresentInElementLocated(
                        allOpenPositionsPage.resultCounterBy,
                        "Showing NaN - NaN of "
                ));

        browser.getWait(Configuration.MAX_WAIT_TIME)
                .until(ExpectedConditions.textToBePresentInElementLocated(
                        allOpenPositionsPage.resultCounterBy,
                        "Showing 1 -"
                ));

        Thread.sleep(3000);

        return this;
    }

    @Step("Select location filter: {location}")
    public AllOpenPositionsPageSteps selectLocation(String location) {

        allOpenPositionsPage.locationSelect.selectOption(location, 2);

        return this;

    }

    @Step("Select department filter: {department}")
    public AllOpenPositionsPageSteps selectDepartment(String department) {

        allOpenPositionsPage.departmentSelect.selectOption(department, 2);

        return this;

    }

    @Step("Verify positions contain: {expectedText}")
    public AllOpenPositionsPageSteps verifyPositionsContain(String expectedText) {

        List<WebElement> positions = getPositions();
        positions.forEach(position ->
                Assert.assertTrue(position.getText().contains(expectedText),
                        "Position should contain '" + expectedText + "', but found: " + position.getText())
        );
        return this;

    }

    @Step("Verify departments contain: {expectedText}")
    public AllOpenPositionsPageSteps verifyDepartmentsContain(String expectedText) {

        List<WebElement> departments = getDepartments();

        departments.forEach(department ->
                Assert.assertTrue(department.getText().contains(expectedText),
                        "Department should contain '" + expectedText + "', but found: " + department.getText())
        );

        return this;

    }

    @Step("Verify locations contain: {expectedText}")
    public AllOpenPositionsPageSteps verifyLocationsContain(String expectedText) {

        List<WebElement> locations = getLocations();

        locations.forEach(location ->
                Assert.assertTrue(location.getText().contains(expectedText),
                        "Location should contain '" + expectedText + "', but found: " + location.getText())
        );

        return this;

    }

    @Step("Verify filtered jobs - Position: {expectedPosition}, Department: {expectedDepartment}, Location: {expectedLocation}")
    @SneakyThrows
    public AllOpenPositionsPageSteps verifyFilteredJobs(String expectedPosition, String expectedDepartment, String expectedLocation) {

        Thread.sleep(5000);

        List<WebElement> positions = getPositions();
        Assert.assertFalse(positions.isEmpty(), "Jobs list should not be empty after filtering");

        verifyPositionsContain(expectedPosition);
        verifyDepartmentsContain(expectedDepartment);
        verifyLocationsContain(expectedLocation);

        return this;

    }

    @Step("Hover and Click on View Role button")
    public AllOpenPositionsPageSteps hoverAndClickOnViewRole() {

        currentUrl = browser.getCurrentWindowHandle();

        WebElement container = browser.waitForElementPresence(allOpenPositionsPage.jobsListContainerBy);
        WebElement viewRoleButton = browser.findElementsInContainer(container, allOpenPositionsPage.viewRoleBy).get(0);

        browser.hoverAndClick(viewRoleButton);

        return this;
    }

    @Step("Verify Lever Application form page")
    public AllOpenPositionsPageSteps verifyLeverPage(String urlPattern) {

        browser.switchToNewWindow(currentUrl);

        Assert.assertTrue(browser.urlContains(urlPattern),
                "Expected to be redirected to Lever Application form page, but current URL is: " + browser.getCurrentUrl());

        return this;
    }

    private List<WebElement> getPositions() {
        try {
            WebElement container = browser.waitForElementPresence(allOpenPositionsPage.jobsListContainerBy);
            return browser.findElementsInContainer(container, allOpenPositionsPage.positionsBy);
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            WebElement container = browser.waitForElementPresence(allOpenPositionsPage.jobsListContainerBy);
            return browser.findElementsInContainer(container, allOpenPositionsPage.positionsBy);
        }
    }

    private List<WebElement> getDepartments() {
        try {
            WebElement container = browser.waitForElementPresence(allOpenPositionsPage.jobsListContainerBy);
            return browser.findElementsInContainer(container, allOpenPositionsPage.departmentsBy);
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            WebElement container = browser.waitForElementPresence(allOpenPositionsPage.jobsListContainerBy);
            return browser.findElementsInContainer(container, allOpenPositionsPage.departmentsBy);
        }
    }

    private List<WebElement> getLocations() {
        try {
            WebElement container = browser.waitForElementPresence(allOpenPositionsPage.jobsListContainerBy);
            return browser.findElementsInContainer(container, allOpenPositionsPage.locationsBy);
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            WebElement container = browser.waitForElementPresence(allOpenPositionsPage.jobsListContainerBy);
            return browser.findElementsInContainer(container, allOpenPositionsPage.locationsBy);
        }
    }

}