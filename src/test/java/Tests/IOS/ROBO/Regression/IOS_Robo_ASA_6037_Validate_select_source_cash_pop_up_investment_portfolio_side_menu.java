package Tests.IOS.ROBO.Regression;


import Pages.ROBO.Regression.IOS.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6037_Validate_select_source_cash_pop_up_investment_portfolio_side_menu extends BaseTest {

    @Test(description = "ASA-17864 || Robo Advisory- Confirm Investment Details")
    public void Verify_Confirm_Investment_Details() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify Robo Advisory- Confirm Investment Details", scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new InvestMyGoal(driver).click_InvestMyGoal();
            new InvestMyGoal(driver)
            //new Robo_ASA_17864_Confirm_Investment_Details(driver)
                    .click_InvestMyGoal()
                    .selctSourceAndTo_USD("200")
                    .clickTransfer()
                    //.verify_ConfirmationDetails_USD()
                    .click_Cancel();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Robo Advisory- Confirm Investment Details:/n", e.getMessage());
        e.printStackTrace();
        }
    }
}
