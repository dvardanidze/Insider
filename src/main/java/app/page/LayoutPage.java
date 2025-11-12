package app.page;

import app.component.header.NavigationHeaderComponent;
import utils.Browser;

public abstract class LayoutPage extends Page {

    public NavigationHeaderComponent navigationHeaderComponent;

    public LayoutPage(Browser browser, int initializeWaitTime) {
        super(browser, initializeWaitTime);
        navigationHeaderComponent = new NavigationHeaderComponent(browser);

    }
}