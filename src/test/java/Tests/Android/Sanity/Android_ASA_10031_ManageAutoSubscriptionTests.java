package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_10031_ManageAutoSubscriptionTests extends BaseTest {


      @Test(description = "AM || Manage auto subscribe || To verify whether user is able to manage auto subscribe orders || Android view || ASA-10031"
            ,priority = 2)
      public void updateAutoSubPlan(){
        openManageAutoSubPage();
        new ManageAutoSubscriptionPage(driver).clickOnActivePlan()
                .clickOnSavePlan()
                .validateOnUpdateAutoPlan();
    }

    public void openManageAutoSubPage(){
        new Footer(driver).clickOnPorfolios();
        new PortfoliosPage(driver).clickOnInvestmentFundsTab()
                .clickOnInvestmentFundsPortfolio("1");
        new TopBar(driver).clickOn3DotsBtn();
        new InvestPortfolioPage(driver).clickOnManageAutoBtn();
        new ManageAutoSubscriptionPage(driver).validateOnManageAutoPage();
    }




}
