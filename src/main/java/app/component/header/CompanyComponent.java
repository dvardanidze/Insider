package app.component.header;

import app.component.Component;
import app.component.common.ButtonComponent;
import utils.Browser;

public class CompanyComponent extends Component {

    public final ButtonComponent companyButton;
    public final ButtonComponent careersButton;

    public CompanyComponent(Browser browser) {
        super(browser);
        companyButton = new ButtonComponent(browser, "//nav[@id='navigation']//a[normalize-space(text())='Company' or contains(@href, '/company')]");
        careersButton = new ButtonComponent(browser, "//nav[@id='navigation']//a[normalize-space(text())='Careers' or contains(@href, '/careers')]");

    }

}
