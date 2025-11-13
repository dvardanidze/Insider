package app.page;

import app.component.header.NavigationHeaderComponent;
import utils.Browser;
import utils.Configuration;

public abstract class LayoutPage extends Page {

    public NavigationHeaderComponent navigationHeaderComponent;

    public LayoutPage(Browser browser) {
        this(browser, Configuration.DEFAULT_WAIT_TIME);
        navigationHeaderComponent = new NavigationHeaderComponent(browser);

    }

    public LayoutPage(Browser browser, int initializeWaitTime) {
        super(browser, initializeWaitTime);
        navigationHeaderComponent = new NavigationHeaderComponent(browser);

    }
}