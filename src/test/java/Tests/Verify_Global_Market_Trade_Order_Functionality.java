package Tests;

import Pages.Superapp.SanityPages.*;
import Pages.Superapp.IOS.SuperAppLogin;
import org.testng.annotations.Test;

public class Verify_Global_Market_Trade_Order_Functionality extends AppiumTest {


    SuperAppLogin superapplogin;
    ASA_11594_Settings_Change_Themes changetheme;
    ASA_11592_Edit_Personal_Info editpersonalInfo;
    ASA_16388_Verify_Dividend_List verifydivident;
    ASA_10117_Create_SAR_Portfolio createSARportfolio;
    ASA_10094_ASA_10097_CheckReinvist_Divident_Button reinvestdivident;
    ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport generatereport;
    ASA_16649_Verify_Liquidate_Portfolio liquidateportfolio;
    ASA_12552_GlobalMarket_Trade verifyGlobalMarket;

    ASA_12555_GlobalMarket_Trade_Order_Functionality verifyGlobalMarketTradeOrderFunctionality;


    @Test(priority = 1)
    public void verifyGlobalMarketTradeOrderFunctionality() {
        superapplogin = new SuperAppLogin(driver);
        changetheme = new ASA_11594_Settings_Change_Themes(driver);
        editpersonalInfo = new ASA_11592_Edit_Personal_Info(driver);
        verifydivident = new ASA_16388_Verify_Dividend_List(driver);
        createSARportfolio = new ASA_10117_Create_SAR_Portfolio(driver);
        reinvestdivident = new ASA_10094_ASA_10097_CheckReinvist_Divident_Button(driver);
        generatereport = new ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport(driver);
        liquidateportfolio = new ASA_16649_Verify_Liquidate_Portfolio(driver);
        verifyGlobalMarket = new ASA_12552_GlobalMarket_Trade(driver);
        verifyGlobalMarketTradeOrderFunctionality = new ASA_12555_GlobalMarket_Trade_Order_Functionality(driver);
        verifyGlobalMarketTradeOrderFunctionality.verify_Select_TradeGlobal();
        verifyGlobalMarketTradeOrderFunctionality.verify_TradeGlobal_SelectAAPLStack();
        verifyGlobalMarketTradeOrderFunctionality.verify_BuyStack();

    }

}
