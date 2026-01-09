package Tests;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10094_ASA_10097_CheckReinvist_Divident_Button;
import Pages.Superapp.SanityPages.ASA_10117_Create_SAR_Portfolio;
import Pages.Superapp.SanityPages.ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport;
import Pages.Superapp.SanityPages.ASA_11590_SaudiMarket_Verify_Action_Menu;
import Pages.Superapp.SanityPages.ASA_11592_Edit_Personal_Info;
import Pages.Superapp.SanityPages.ASA_11594_Settings_Change_Themes;
import Pages.Superapp.SanityPages.ASA_16388_Verify_Dividend_List;
import Pages.Superapp.SanityPages.ASA_16649_Verify_Liquidate_Portfolio;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;

public class Create_SAR_Portfolio extends AppiumTest {

	SuperAppLogin superapplogin;
	ASA_11594_Settings_Change_Themes changetheme;
	ASA_11592_Edit_Personal_Info editpersonalInfo;
	ASA_16388_Verify_Dividend_List verifydivident;
	ASA_10117_Create_SAR_Portfolio createSARportfolio;
	ASA_10094_ASA_10097_CheckReinvist_Divident_Button reinvestdivident;
	ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport generatereport;
	ASA_16649_Verify_Liquidate_Portfolio liquidateportfolio;
	ASA_11590_SaudiMarket_Verify_Action_Menu verifyActionMenu;
	
	@Test(priority = 1)
	public void createSARPOrtfolio() {
		superapplogin = new SuperAppLogin(driver);
		changetheme = new ASA_11594_Settings_Change_Themes(driver);
		editpersonalInfo = new ASA_11592_Edit_Personal_Info(driver);
		verifydivident = new ASA_16388_Verify_Dividend_List(driver);
		createSARportfolio = new ASA_10117_Create_SAR_Portfolio(driver);
		reinvestdivident = new ASA_10094_ASA_10097_CheckReinvist_Divident_Button(driver);
		generatereport = new ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport(driver);
		liquidateportfolio = new ASA_16649_Verify_Liquidate_Portfolio(driver);
		verifyActionMenu = new ASA_11590_SaudiMarket_Verify_Action_Menu(driver);

    	try {
    		ReportManager.CreateResultFile("Create_SAR_Portfolio","create SAR_POrtfolio");
    		createSARportfolio.createSARportfolio();
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
			e.printStackTrace();
			
		}

	}

}
