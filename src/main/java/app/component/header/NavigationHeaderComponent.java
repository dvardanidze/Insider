package app.component.header;

import app.component.Component;
import app.component.common.ButtonComponent;
import utils.Browser;

public class NavigationHeaderComponent extends Component {

    public final ButtonComponent companyButton;
    public final ButtonComponent insiderLogo;

    public NavigationHeaderComponent(Browser browser) {
        super(browser);
        companyButton = new ButtonComponent(browser, "//a[contains(text(), 'Company')]");
        insiderLogo = new ButtonComponent(browser, "//nav[@id='navigation']//a//img[@src='https://useinsider.com/assets/img/logo-old.png']");

    }

}
