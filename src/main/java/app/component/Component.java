package app.component;

import app.AppElement;
import utils.Browser;

public abstract class Component extends AppElement {
    protected boolean hasLoader;

    public Component(Browser browser) {
        this(browser, 0, false);
    }

    public Component(Browser browser, int initializeWaitTime) {
        this(browser, initializeWaitTime, false);
    }

    public Component(Browser browser, int initializeWaitTime, boolean hasLoader) {
        super(browser, initializeWaitTime);
        this.hasLoader = hasLoader;
    }

    @Override
    public void waitUntilVisibility(int initializeWaitTime) {
    }
}