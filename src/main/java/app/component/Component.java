package app.component;

import app.AppElement;
import utils.Browser;

public abstract class Component extends AppElement {

    public Component(Browser browser) {
        this(browser, 0);
    }

    public Component(Browser browser, int initializeWaitTime) {
        super(browser, initializeWaitTime);
    }

    @Override
    public void waitUntilVisibility(int initializeWaitTime) {
    }
}