package steps;

import app.page.MainPage;
import app.page.career.CareersPage;
import io.qameta.allure.Step;
import utils.Browser;
import utils.CommonSteps;

public class MainPageSteps extends CommonSteps<MainPageSteps> {

    private final MainPage mainPage;

    public MainPageSteps(Browser browser, MainPage mainPage) {
        super(browser, mainPage);
        this.mainPage = mainPage;
    }

    @Step("Verify Insider home page is opened")
    public MainPageSteps verifyHomePageIsOpened() {
        mainPage
                .navigationHeaderComponent
                .insiderLogo
                .isVisible();
        return this;
    }

    @Step("Click Company on navigation bar")
    public MainPageSteps clickCompanyOnNavigationBar() {
        mainPage
                .navigationHeaderComponent
                .companyComponent
                .companyButton
                .click();
        return this;
    }

    @Step("Click Careers option in Company dropdown")
    public CareersPageSteps clickCareersOptionInCompanyDropdown() {
        CareersPage careersPage =
                mainPage
                .navigationHeaderComponent
                .companyComponent
                        .careersButton
                        .click(CareersPage.class);
        return new CareersPageSteps(browser, careersPage);
    }
}

