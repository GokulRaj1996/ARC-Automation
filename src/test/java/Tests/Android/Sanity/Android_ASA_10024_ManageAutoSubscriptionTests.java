package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_10024_ManageAutoSubscriptionTests extends BaseTest {
    @Test(description = "AM || Manage auto subscribe || To verify whether manage auto subscription option is available when clicked on 3 dots in investment funds page ||Android view || ASA-10024"
          ,priority = 1)
    public void openManageAutoSubPage(){
        new Footer(driver).clickOnPorfolios();
        new PortfoliosPage(driver).clickOnInvestmentFundsTab()
                .clickOnInvestmentFundsPortfolio("1");
        new TopBar(driver).clickOn3DotsBtn();
        new InvestPortfolioPage(driver).clickOnManageAutoBtn();
        new ManageAutoSubscriptionPage(driver).validateOnManageAutoPage();
    }


}
