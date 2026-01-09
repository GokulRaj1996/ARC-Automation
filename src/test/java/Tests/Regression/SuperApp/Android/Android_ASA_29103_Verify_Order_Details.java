package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29103_Verify_Order_Details extends BaseTest {
    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;
    OrdersPage orderpage;
    @Test(description="Verify order Details")
    public void Edit_Personal_Information() {
        ReportManager = new ReportManager(driver);
        orderpage = new OrdersPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try{
            Report.ReportManager.CreateResultFile("Verify_Order_Details",scriptname);
            orderpage.clickOnOrder();

            orderpage.clickOnsaudhi_market();
            orderpage.Verify_Order_Details();


            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_Order_Details", "Verify_Order_Details");

            ReportManager.TestCaseExecutiveSummary();


        }
        catch(Exception e){
            ReportManager.LogResult("micFail", "Verify Order details",
                    "Error on Verify Order details /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
