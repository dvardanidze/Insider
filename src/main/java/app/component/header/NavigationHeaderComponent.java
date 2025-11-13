package app.component.header;

import app.component.Component;
import app.component.common.ButtonComponent;
import utils.Browser;

public class NavigationHeaderComponent extends Component {

    public final ButtonComponent insiderLogo;
    public final CompanyComponent companyComponent;

    public NavigationHeaderComponent(Browser browser) {
        super(browser);
        insiderLogo = new ButtonComponent(browser, "//nav[@id='navigation']//img[@alt= 'insider_logo']");
        companyComponent = new CompanyComponent(browser);

    }

}
