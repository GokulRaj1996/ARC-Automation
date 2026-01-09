package Tests.Web;

import Pages.Web.PortFoliosPage;
import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_358_Action_menu_stock_Transfer_validate_transfer_of_stocks_from_source_to_destination_portfolio extends BaseTestWeb {

	PortFoliosPage  Global_Portfolio_Landing_PageCheck ;
	ReportManager ReportManager;

	@Test(priority = 1)
	public void validation_transfer_stocks_from_source_to_destination() {

		Global_Portfolio_Landing_PageCheck  = new PortFoliosPage(driver);
		ReportManager = new ReportManager(driver);

		String scriptname = this.getClass().getSimpleName();
		try {

			ReportManager.CreateResultFile("ASW_358_Action_menu_stock_transfer_validation_transfer_stocks_from_source_to_destination",scriptname);
			Global_Portfolio_Landing_PageCheck.ASW_358_Action_menu_stock_transfer_validation_transfer_stocks_from_source_to_destination();

			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "ASW_358_Action_menu_stock_transfer_validation_transfer_stocks_from_source_to_destination ",
					"Error on fetching the portfolio details second section : /n" + e.getMessage());
			e.printStackTrace();

		}

	}
}
