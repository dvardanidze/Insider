package app.component.common;

import app.component.Component;
import org.openqa.selenium.By;
import utils.Browser;
import utils.Configuration;

public abstract class CommonComponent extends Component {

    protected String containerXpath;
    protected By textInput;

    public CommonComponent(Browser browser, String containerXpath) {
        super(browser, Configuration.DEFAULT_WAIT_TIME);
        this.containerXpath = makeVisibleXpath(containerXpath);
        this.textInput = By.xpath(this.containerXpath + "//*[self::input or self::textarea]");
    }

}