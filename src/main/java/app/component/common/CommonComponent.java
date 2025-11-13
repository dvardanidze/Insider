package app.component.common;

import app.component.Component;
import utils.Browser;
import utils.Configuration;

public abstract class CommonComponent extends Component {

    protected String containerXpath;

    public CommonComponent(Browser browser, String containerXpath) {
        super(browser, Configuration.DEFAULT_WAIT_TIME);
        this.containerXpath = makeVisibleXpath(containerXpath);
    }

}