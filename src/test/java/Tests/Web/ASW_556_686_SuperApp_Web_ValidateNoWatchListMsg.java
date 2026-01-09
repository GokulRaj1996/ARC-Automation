package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_556_686_SuperApp_Web_ValidateNoWatchListMsg extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_556_686_SuperApp_Web_ValidateNoWatchListMsg() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_556_686_SuperApp_Web_ValidateNoWatchListMsg",scriptname);
            landingPage.clickPortfoliosTab();
            sideBarMenuPage.clickWatchListButton();
            watchListPage.validateAddWatchListEmptyPopup();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_556_686_SuperApp_Web_ValidateNoWatchListMsg",
                    "Error on ASW_556_686_SuperApp_Web_ValidateNoWatchListMsg: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
