package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class ASA_17595_SuperApp_LiteMode {
    private SHAFT.GUI.WebDriver driver;

    public ASA_17595_SuperApp_LiteMode(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By profile_Avator =By.id("com.alrajhicapital:id/avatar_press");
    private final By scrollableSideMenu = By.id("com.alrajhicapital:id/main_drawer_drawer_container");
    public final By MyPortfolio = By.id("com.alrajhicapital:id/home_portfolios__text");
    public final static By got_It_Btn=By.id("com.alrajhicapital:id/Got_it");
    //TODO: Need to Update the Locator When the ID is added for Toggle Button
    public final static By liteMode_toggleBtn=By.id("com.alrajhicapital:id/lite_mode_toggle");
    //public final static By liteMode_toggleBtn=By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[16]/android.view.ViewGroup[3]");

  public ASA_17595_SuperApp_LiteMode click_ProfileIcon()
  {
      try{
         // Thread.sleep(5000);
          utils.waitForElementToPresent(driver,profile_Avator,5);
          driver.element().click(profile_Avator);
          ReportManager.clickGotit();
          ReportManager.LogResult("micPass","Verify the click the Profle Icon","Successfully clicked on Profile Icon");
      } catch (Exception e) {
          ReportManager.LogResult("micFail","Verify the click the Profle Icon","Error clicked on Profile Icon");
          e.printStackTrace();
      }
      BaseTest.executionStatus="success";
      return this;
  }
    public ASA_17595_SuperApp_LiteMode click_GotItBtn()
    {
        try{
            driver.element().click(got_It_Btn);
        } catch (Exception e) {
           e.printStackTrace();
        }
        return this;
    }




    public ASA_17595_SuperApp_LiteMode verifyLiteModeDisabled()
{
    try{

        utils.waitForElementToPresent(driver,liteMode_toggleBtn,5);
        driver.element().click(liteMode_toggleBtn);
        BaseTest.executionStatus="Success";

    } catch (Exception e) {
        ReportManager.LogResult("micFail","Verify The display of LiteMode Enable or Disable ","Error verified the display of LiteMode Enable or Disable");
        e.printStackTrace();
    }
   
    return this;

}
}