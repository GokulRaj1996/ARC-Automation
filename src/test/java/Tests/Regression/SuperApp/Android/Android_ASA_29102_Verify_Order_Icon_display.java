package Tests.Regression.SuperApp.Android;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29102_Verify_Order_Icon_display extends BaseTest {
    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;
    OrdersPage orderpage;
    @Test(description="The main section of the dashboard prominently displays the icons")
    public void Edit_Personal_Information() {
        ReportManager = new ReportManager(driver);
        orderpage = new OrdersPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try{
            Report.ReportManager.CreateResultFile("Verify_Order_Icon_display",scriptname);
            orderpage.clickOnOrder();

            orderpage.clickOnsaudhi_market();


            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Verify_Order_Icon_display", "Verify_Order_Details");

            ReportManager.TestCaseExecutiveSummary();


        }
        catch(Exception e){
            ReportManager.LogResult("micFail", "Verify Order Icon display",
                    "Error on Verify Order Icon display /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
