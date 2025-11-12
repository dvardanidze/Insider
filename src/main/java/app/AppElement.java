package app;

import utils.Browser;

public abstract class AppElement {
    protected Browser browser;

    protected AppElement(Browser browser, int initializeWaitTime) {
        this.browser = browser;
        this.waitUntilVisibility(initializeWaitTime);
    }

    protected String makeVisibleXpath(String xpath) {
        String visibleElementFilter = " and not(ancestor::*[contains(@style, 'display: none')]) and not(contains(@style, 'display: none'))]";

        if (!xpath.contains(visibleElementFilter))
            return xpath.replaceFirst("]", visibleElementFilter);
        else return xpath;
    }

    public abstract void waitUntilVisibility(int initializeWaitTime);

}