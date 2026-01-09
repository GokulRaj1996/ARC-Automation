package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17518_Check_New_Fields_Holdings extends BaseTest {

    ReportManager ReportManager;
    DiscoverPage discover;
    Footer footer;
    PortfoliosPage portfolio;
    @Test(description = "LB || Portfolio Section || Check the new Fields are added for Change & Change percentage to each holding position or stock in the portfolio || Android View")
    public void new_fields_check() {
        ReportManager = new ReportManager(driver);
        footer =new Footer(driver);
        portfolio=new PortfoliosPage(driver);
        discover=new DiscoverPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Check_new_Fields_added_Change_and_Change_percentage",scriptname);
            footer.clickOnDiscover();
            //ReportManager.clickGotit();
            new DiscoverPage(driver).click_SM_Portfolio();
            footer.clickOnPorfolios_validate();
         new SaudiPortfolioPage(driver).selectPortfolio();
            portfolio.new_fields_validation();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Check_new_Fields_added_Change_and_Change_percentage", "Check_new_Fields_added_Change_and_Change_percentage");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Check the new Fields are added for Change & Change percentage to each holding position or stock in the portfolio", "Check the new Fields are added for Change & Change percentage to each holding position or stock in the portfolio /n" + e.getMessage());
            e.printStackTrace();
        }
    }




}
