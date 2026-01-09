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

public class SuperAppLoginAllInOneExecution extends BaseTest {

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
	public void appLogin() {
		superapplogin = new SuperAppLogin(driver);
		changetheme = new ASA_11594_Settings_Change_Themes(driver);
		editpersonalInfo = new ASA_11592_Edit_Personal_Info(driver);
		verifydivident = new ASA_16388_Verify_Dividend_List(driver);
		createSARportfolio = new ASA_10117_Create_SAR_Portfolio(driver);
		reinvestdivident = new ASA_10094_ASA_10097_CheckReinvist_Divident_Button(driver);
		generatereport = new ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReport(driver);
		liquidateportfolio = new ASA_16649_Verify_Liquidate_Portfolio(driver);

		verifyActionMenu = new ASA_11590_SaudiMarket_Verify_Action_Menu(driver);
		String scriptname = this.getClass().getSimpleName();
//		try {
//			ReportManager.CreateResultFile("superAppLogin");
//			superapplogin.appLogin();
//			ReportManager.TestCaseExecutiveSummary();
//		} catch (Exception e) {
//			ReportManager.LogResult("micFail", "Login to App", "Error on Login: /n" + e.getMessage());
//			e.printStackTrace();
//
//		}
    	try {
			reportManager.CreateResultFile("ChangeTheme","scriptname");
    		changetheme.changetheme();
			reportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
			reportManager.LogResult("micFail","Change Themes","Error on Change Themes: /n"+e.getMessage());
			e.printStackTrace();
			
		}
    	try {
			reportManager.CreateResultFile("EditPersonalInfo","scriptname");
    		editpersonalInfo.editpersonalInfo();
			reportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
			reportManager.LogResult("micFail","Edit Personal Info","Error on Edit Personal Info: /n"+e.getMessage());
			e.printStackTrace();
			
		}
//    	try {
//    		ReportManager.CreateResultFile("Verify_Divident_list");
//    		verifydivident.verifydividentlist();
//			ReportManager.TestCaseExecutiveSummary();
//    	} catch (Exception e) {
//    		ReportManager.LogResult("micFail","Verify Divident List","Error on Verify Divident List: /n"+e.getMessage());
//			e.printStackTrace();
//			
//		}
//    	try {
//    		ReportManager.CreateResultFile("Create_SAR_Portfolio");
//    		createSARportfolio.createSARportfolio();
//			ReportManager.TestCaseExecutiveSummary();
//    	} catch (Exception e) {
//    		ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
//			e.printStackTrace();
//			
//		}
//    	try {
//    		ReportManager.CreateResultFile("Verify_ReInvest_Dividend_Button");
//    		reinvestdivident.reinvestdividendbutton();
//			ReportManager.TestCaseExecutiveSummary();
//    	} catch (Exception e) {
//    		ReportManager.LogResult("micFail","Verify ReInvest Dividend Button","Error on Verify ReInvest Dividend Button: /n"+e.getMessage());
//			e.printStackTrace();
//			
//		}
//		try {
//			ReportManager.CreateResultFile("Generate_Gain_LossReport");
//			generatereport.gainlossReport("Gain/Loss Report","Default");
//			ReportManager.TestCaseExecutiveSummary();
//		} catch (Exception e) {
//			ReportManager.LogResult("micFail", "Verify Generate Gain Loss Report",
//					"Error on Generate Gain LossRepor: /n" + e.getMessage());
//			e.printStackTrace();
//
//		}
//		try {
//			ReportManager.CreateResultFile("Online_Statement");
//			generatereport.onlinestatment("Online_Statement","Default");
//			ReportManager.TestCaseExecutiveSummary();
//		} catch (Exception e) {
//			ReportManager.LogResult("micFail", "Verify Online Statement Report",
//					"Error on GenerateOnline Statement Report: /n" + e.getMessage());
//			e.printStackTrace();
//
//		}
//		try {
//			ReportManager.CreateResultFile("Order_Search");
//			generatereport.ordersearch("Order_Search", "Default");
//			ReportManager.TestCaseExecutiveSummary();
//		} catch (Exception e) {
//			ReportManager.LogResult("micFail", "Verify Order Search Report",
//					"Error on Generate Order Search Report: /n" + e.getMessage());
//			e.printStackTrace();
//
//		}
//		try {
//			ReportManager.CreateResultFile("Cash_Transfer");
//			generatereport.cashtransfer("Cash_Transfer", "Default");
//			ReportManager.TestCaseExecutiveSummary();
//		} catch (Exception e) {
//			ReportManager.LogResult("micFail", "Verify Cash Transfer report",
//					"Error on Generate Cash Transfer report: /n" + e.getMessage());
//			e.printStackTrace();
//
//		}
//		try {
//			ReportManager.CreateResultFile("Local_Market_Transaction");
//			generatereport.localmarkettrans("Local_Market_Transaction", "Default");
//			ReportManager.TestCaseExecutiveSummary();
//		} catch (Exception e) {
//			ReportManager.LogResult("micFail", "Verify Generate Local Market Transaction report",
//					"Error on Generate Local Market Transaction report: /n" + e.getMessage());
//			e.printStackTrace();
//
//		}
//		try {
//			ReportManager.CreateResultFile("Verify_Liquidate_Portfolio");
//			liquidateportfolio.Liquidate_Portfolio();
//			ReportManager.TestCaseExecutiveSummary();
//		} catch (Exception e) {
//			ReportManager.LogResult("micFail", "Verify_Liquidate_Portfolio",
//					"Error on Verify_Liquidate_Portfolio: /n" + e.getMessage());
//			e.printStackTrace();
//
//		}
//		try {
//			ReportManager.CreateResultFile("Verify_Saudi_Market_Action_Menu");
//			verifyActionMenu.verifyActionMenu();
//			ReportManager.TestCaseExecutiveSummary();
//		} catch (Exception e) {
//			ReportManager.LogResult("micFail", "Verify_Liquidate_Portfolio",
//					"Error on Verify_Liquidate_Portfolio: /n" + e.getMessage());
//			e.printStackTrace();
//
//		}
	}

}
