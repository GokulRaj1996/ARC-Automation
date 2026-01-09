package Pages.Superapp.SanityPages;

import Helper.JsonReaderutils;
import Helper.utils;
import Report.ReportManager;
import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;

public class ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio {
    public SHAFT.GUI.WebDriver driver;

    public ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final By myPortfolios = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/if_my_portfolios\"]");
    public final By investmentFundsBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/select_market_modal_option_1\"]");
    public final By portfolioName = By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/-\"]");
   public final By newPortfolioBtn=By.id("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");
    // public final By currencyDropDown=By.xpath("//android.widget.EditText[@content-desc=\"undefined_dropdown\"]");
    public final By currencyDropDown=By.id("com.alrajhicapital:id/c");
    public final By sAR_CurrencyRadioBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/list_item_0\"]");
    public final By uSD_CurrencyRadioBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/list_item_1\"]");
    public final By nextBtn = By.xpath("//android.widget.TextView[@text='Next']");
    public final By goToInvestmentFundBtn = By.xpath("//android.widget.TextView[@text='Go to Investment Funds']");
    public final By goToHomeBtn = By.xpath("//android.widget.TextView[@text='Go to Home']");

    //503,1342 click New Portofolios
    //403,1055 empty space click
    public ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio verify_Click_MyPortofolios_InvestmentFunds() {
        try {
            String eleSelector = "new UiSelector().text(\"Explore Funds\")";
            ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "up")
                    .build();
            driver.element().executeNativeMobileCommand("mobile: scroll", imap);
            driver.element().click(myPortfolios);
          //  Thread.sleep(3000);
            ReportManager.LogResult("micPass", "Click My Portfolios under Investment Tab", "Clicked My Portfolios under Investment Tab");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click My Portfolios under Investment Tab", "Not Clicked the My Portfolios under Investment Tab");
            e.printStackTrace();
        }
        return this;
    }

    public ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio verify_click_NewPortfolios() {
        try {
            driver.element().click(newPortfolioBtn);
                    ReportManager.LogResult("micPass", "Click New Portfolio Btn", "Clicked New Portfolio Btn Suuccessful");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click New Portfolio Btn", "Clicked New Portfolio Btn Not Suuccessful");
            e.printStackTrace();
        }
        return  this;
    }

    public ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio verify_click_InvestmentFundsBtn() {
        try {
driver.element().click(investmentFundsBtn);
            ReportManager.LogResult("micPass","Click on Investment fund Btn","Clicked on Investment fund Btn successful");
        }catch (Exception e)
        {
            ReportManager.LogResult("micFail","Click on Investment fund Btn","Not Clicked on Investment fund Btn ");
       e.printStackTrace();
        }
        return this;
    }
    public ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio verify_EnterPortfolio()
    {
        try{
            driver.element().click(portfolioName);
         //   Thread.sleep(3000);
            utils.waitForElementToPresent(driver,portfolioName,5);
            driver.element().type(portfolioName, JsonReaderutils.getValueByKey("Testdata","portfolioName"));
            ReportManager.LogResult("micPass","Enter the character to create new Portfolio","Entered the character to create new Portfolio successful");
        }catch(Exception e){
      ReportManager.LogResult("micPass","Enter the character to create new Portfolio","Entered the character to create new Portfolio Not successful");
        e.printStackTrace();
        }
        return this;
    }
    public ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio verify_ViewOf_SAR_USD_CurrencyOptions()
    {
        try
        {
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(432, 640))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(432, 640))
                    .perform();
           // Thread.sleep(3000);
            utils.waitForElementToPresent(driver,sAR_CurrencyRadioBtn,5);
            if(driver.element().isElementDisplayed(sAR_CurrencyRadioBtn)&&driver.element().isElementDisplayed(uSD_CurrencyRadioBtn)){
             ReportManager.LogResult("micPass","Verify View Of SAR and UAR currency options","Successfully Verified View Of SAR and UAR currency options");
           driver.element().click(sAR_CurrencyRadioBtn);
            }
        }catch (Exception e){
            ReportManager.LogResult("micPass","Verify View Of SAR and UAR currency options","Not Verified View Of SAR and UAR currency options");
        e.printStackTrace();
        }
        return this;
    }
    public ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio verify_ClickNextBtn(){
        try{
            driver.element().click(nextBtn);
            ReportManager.LogResult("micPass","Click on Next Btn","Clicked on the Next btn Successful");
        }catch (Exception e){
            ReportManager.LogResult("micFail","Click on Next Btn","Not Clicked on the Next btn");
        }
        return this;
    }
    public ASA_16664_MyInvestments_VerifyIfUserIsAbleAddNewSARPortfolio verify_SuccessfulMessagePage()
    {
        try
        {
            if(driver.element().isElementDisplayed(goToInvestmentFundBtn)&&driver.element().isElementDisplayed(goToHomeBtn)){
                ReportManager.LogResult("micPass","verify te view of Go to Home and Go to Investment Btn","Successfully verified");
            }
        }catch (Exception e){
        ReportManager.LogResult("micPass","verify te view of Go to Home and Go to Investment Btn","Not Successfully verified");
        e.printStackTrace();

        }
        return this;
    }
}


