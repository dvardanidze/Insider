package steps;

import app.page.MainPage;
import utils.BrowserBridge;
import utils.CommonSteps;

public class InsiderSteps extends CommonSteps<InsiderSteps> {

    private MainPage mainPage;

    public InsiderSteps(BrowserBridge browserBridge, MainPage mainPage) {
        super(browserBridge, mainPage);
        this.mainPage = mainPage;
    }

    public InsiderSteps checkIfInsiderHomePageIsOpened() {

        mainPage.navigationHeaderComponent.insiderLogo.isVisible();

        return this;
    }

    public InsiderSteps clickCompanyOnNavigationBar() {

        mainPage.navigationHeaderComponent.companyButton.click();

        return this;
    }


}