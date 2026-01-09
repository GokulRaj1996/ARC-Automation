package Pages.Superapp.SanityPages;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;


public class ASA_16654_Verify_if_user_is_able_to_update_Suitablity_questionaire {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	

	public ASA_16654_Verify_if_user_is_able_to_update_Suitablity_questionaire(SHAFT.GUI.WebDriver driver)

	{
		this.driver=driver;
	}
	public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	public static final By mysuitablity=By.id("com.alrajhicapital:id/if_my_suitability");
	public static final By edit_button=By.id("com.alrajhicapital:id/if_suitability_edit_save_button");
	public static final By investmentgoal_1=By.id("com.alrajhicapital:id/if_suitability_step_question_0_dropdown");
	public static final By purchase_an_asset=By.id("com.alrajhicapital:id/radio_button_sheet_container_6");
	public static final By period_during_which_client=By.id("com.alrajhicapital:id/if_suitability_step_question_1_dropdown");
	public static final By long_term=By.id("com.alrajhicapital:id/radio_button_sheet_container_2");
	public static final By approximate_net_wealth =By.id("com.alrajhicapital:id/if_suitability_step_question_2_dropdown");
	public static final By approximate_net_wealth_value =By.id("com.alrajhicapital:id/radio_button_sheet_container_1");
	public static final By client_risk_ape1=By.id("com.alrajhicapital:id/if_suitability_step_question_3_dropdown");
    public static final By client_risk_ape_value=By.id("com.alrajhicapital:id/radio_button_sheet_container_0");
	public static final By investment_knowledge=By.id("com.alrajhicapital:id/if_suitability_step_question_4_dropdown");
    public static final By investment_kno_val =By.id("com.alrajhicapital:id/radio_button_sheet_container_0");
    public static final By education_level_drop_down =By.id("com.alrajhicapital:id/if_suitability_step_question_5_dropdown");
    public static final By education_level__value_inter =By.id("com.alrajhicapital:id/radio_button_sheet_container_1");
    public static final By client_invest_portfolio =By.id("com.alrajhicapital:id/if_suitability_step_question_6_dropdown");
    public static final By client_invest_portf_value=By.id("com.alrajhicapital:id/radio_button_sheet_container_1");
    public static final By save_button=By.id("com.alrajhicapital:id/if_suitability_edit_save_button");
			
	public void update_suitability_questionaire()
	{
		try
		{
			ReportManager=new ReportManager(driver);
			driver.element().click(discover_icon);
			ReportManager.LogResult("micpass", "discover_icon", "discover_icon is clicked");
			driver.element().click(got_it);
		//	Thread.sleep(3000);
			driver.element().touch().swipeElementIntoView("My Suitability");
			//hread.sleep(2000);
			driver.element().click(mysuitablity);
			ReportManager.LogResult("micpass", "my suitability", "my suitability is clicked");
			driver.element().click(edit_button);
			ReportManager.LogResult("micpass", "Edit Button", "Edit Button is clicked");
			driver.element().click(investmentgoal_1);
			ReportManager.LogResult("micpass", "Investment Goal", "Investment Goal is clicked");
			driver.element().click(purchase_an_asset);
			ReportManager.LogResult("micpass", "purchase an asset", "purchase an asset is selected");
			driver.element().click(period_during_which_client);
			ReportManager.LogResult("micpass", "Period during which Client", "Period during which Client is selected");
			
			driver.element().click(long_term);
			ReportManager.LogResult("micpass", "long term", "Long term is selected");
			
			driver.element().click(approximate_net_wealth);
			ReportManager.LogResult("micpass", "approximate_net_wealth", "Approximate net wealth is clicked");
			driver.element().click(approximate_net_wealth_value);
			ReportManager.LogResult("micpass", "approximate_net_wealth", "Approximate net wealth value is selected");
			driver.element().click(client_risk_ape1);
			ReportManager.LogResult("micpass", "Client Risk", "Client Risk is clicked");
			driver.element().click(client_risk_ape_value);
			ReportManager.LogResult("micpass", "Client Risk", "Client Risk value is selected");
			
			driver.element().click(investment_knowledge);
			ReportManager.LogResult("micpass", "Investment knowledge", "Investment Knowledge is Clicked");
			driver.element().click(investment_kno_val);
			ReportManager.LogResult("micpass", "Investment knowledge value", "Investment Knowledge value is selected");
			
			driver.element().click(education_level_drop_down);
			ReportManager.LogResult("micpass", "Education Level dropdown", "Education Level Drop down is clicked");
			
			
			driver.element().click(education_level__value_inter);
			ReportManager.LogResult("micpass", "Education Level value", "Education Level value is selected");
			
			
			driver.element().click(client_invest_portfolio);
			ReportManager.LogResult("micpass", "client invest portfolio", "client invest portfolio is clicked");
			
			driver.element().click(client_invest_portf_value);
			ReportManager.LogResult("micpass", "client invest portfolio value", "client invest portfolio value is selected");
			
			driver.element().click(save_button);
			ReportManager.LogResult("micpass", "Save Button", "Save Button is Clicked");
			  BaseTest.executionStatus="Success";				
			
		}	
		
		catch (Exception e) 
		{
			ReportManager.LogResult("micFail", "Verify if user is able to update suitability questionaire", "errror in  Verify if user is able to update suitability questionaire /n" + e.getMessage());
			e.printStackTrace();
			
		
		}
		

}
}