package Tests.Android.Sanity;

import Pages.Superapp.Android.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_10044_ManageAutoSubscriptionTests extends BaseTest {


      @Test(description = "AM || Manage auto subscribe || To verify whether user is able to cancel manage auto subscribe orders || Android view || ASA-10044"
            ,priority = 3)
      public void cancelAutoSubPlan(){
        openManageAutoSubPage();
        new ManageAutoSubscriptionPage(driver).clickOnActivePlan()
                .clickOnCancelPlan()
                .clickOnConfirmCancelAutoSubPlan()
                .validateOnCancelAutoPlan();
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
