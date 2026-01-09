package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12555_GlobalMarket_Trade_Order_Functionality;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_12555_GlobalMarket_Trade_Order_Functionality extends BaseTest{


    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    
    ASA_12555_GlobalMarket_Trade_Order_Functionality verifyGlobalMarketTradeOrderFunctionality;



    @Test(priority = 1)
    public void verifyGlobalMarketTradeOrderFunctionality(){
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyGlobalMarketTradeOrderFunctionality = new ASA_12555_GlobalMarket_Trade_Order_Functionality(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Global_Market_Trade_Order _Functionality",scriptname);
            verifyGlobalMarketTradeOrderFunctionality.verifyGlobalMarketTradeOrderFunctionality();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Global_Market_Trade_Order",
                    "Error on Verify_Global_Market_Trade_Order: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

    }


