package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16654_Verify_if_user_is_able_to_update_Suitablity_questionaire;
import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16654_Verify_if_user_is_able_to_update_Suitablity_questionaire extends BaseTest {

	ASA_16654_Verify_if_user_is_able_to_update_Suitablity_questionaire update_suitability;

	
	@Test(priority = 1)
	    public void suitability() {
		update_suitability = new ASA_16654_Verify_if_user_is_able_to_update_Suitablity_questionaire(driver);
		 String scriptname = this.getClass().getSimpleName();

    	try {
    		ReportManager.CreateResultFile("Verify_ReInvest_Dividend_Button",scriptname);
    		update_suitability.update_suitability_questionaire();
			ReportManager.TestCaseExecutiveSummary();
    	} catch (Exception e) {
    		ReportManager.LogResult("micFail","ASA_16654_Verify_if_user_is_able_to_update_Suitablity_questionaire update_suitability","Error on ASA_16654_Verify_if_user_is_able_to_update_Suitablity_questionaire update_suitability /n"+e.getMessage());
			e.printStackTrace();
			
		}

	}

}
