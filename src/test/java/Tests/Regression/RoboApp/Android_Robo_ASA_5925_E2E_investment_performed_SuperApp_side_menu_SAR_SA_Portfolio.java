package Tests.Regression.RoboApp;


import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_5925_E2E_investment_performed_SuperApp_side_menu_SAR_SA_Portfolio extends BaseTest {

    @Test(description = "ASA-17864 || Robo Advisory- Confirm Investment Details")
    public void Verify_Confirm_Investment_Details() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify Robo Advisory- Confirm Investment Details", scriptname);
            new Footer(driver).clickOnDiscover();
            new InvestMyGoal(driver).click_InvestMyGoal()

                    /*.selctSourceAndTo_USD("200")
                    .clickTransfer()
                    .verify_ConfirmationDetails_USD()
                    .click_Cancel();*/
           // TODO: Defect ID: ASA-17771--Exchange rate issue, Once its resolved We need to uncomment the following Methods
                    .selctSourceAndTo("400")
                    .clickTransfer()
                    .verify_TransferConfirmation();
                   // .click_Confirm();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Robo Advisory- Confirm Investment Details:/n", e.getMessage());
        e.printStackTrace();
        }
    }
}
