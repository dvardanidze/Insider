package test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import steps.InsiderSteps;
import utils.BaseTest;

public class testClass extends BaseTest {

    private InsiderSteps steps;

    @BeforeClass(alwaysRun = true)
    @Override
    public void beforeClass() {
        steps = new InsiderSteps(getBrowserBridge(), getMainPage());
    }

    @Test
    public void testCheck() {
        steps
                .checkIfInsiderHomePageIsOpened()
                .clickCompanyOnNavigationBar()
                .clickCompanyOnNavigationBar();
    }

}
