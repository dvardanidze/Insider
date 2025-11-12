package app.page;


import app.AppElement;
import utils.Browser;

public abstract class Page extends AppElement {

    protected Page(Browser browser, int initializeWaitTime) {
        super(browser, initializeWaitTime);
    }

}