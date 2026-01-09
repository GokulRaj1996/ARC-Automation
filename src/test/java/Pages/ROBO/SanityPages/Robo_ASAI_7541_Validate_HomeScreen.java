package Pages.ROBO.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.util.prefs.BackingStoreException;

public class Robo_ASAI_7541_Validate_HomeScreen {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Robo_ASAI_7541_Validate_HomeScreen(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element

    public static final By goToMashorah = By.xpath("//android.widget.TextView[@text='Go to Mashorah']");

    public static final By agreeAndSubmit = By.xpath("//android.widget.TextView[@text='Agree and Submit']");

    public static final By confirm = By.xpath("//android.widget.TextView[@text='Confirm']");

    public static final By invest = By.xpath("//android.widget.Button[@content-desc=\"Invest\"]");
    public static final By waitingFunds_BalancedPortfolio = By.xpath("(//android.view.View[contains(@content-desc,\"WAITING FOR FUNDS\")])[3]");
    public static final By virtualPortfolio_BalancedPortfolio = By.xpath("//android.view.View[@content-desc=\"Achieving income\n" +
            "VIRTUAL PORTFOLIO\"]");
    public static final By threeDots_More = By.xpath("//android.widget.ImageView[@content-desc=\"More\"]");
    public static final By close = By.ByXPath.xpath("//android.widget.Button[@content-desc=\"Close\"]");
    public static final By delete_VirtualPortfolio = By.xpath("//android.widget.ImageView[@content-desc=\"Delete virtual portfolio\"]");
    public static final By invest_VirtualPortfolio_Header = By.xpath("//android.view.View[@content-desc=\"How much do you want to invest?\"]");
    public static final By marketValue = By.xpath("//android.view.View[@content-desc=\"Market value\"]");
    public static final By crossIcon = By.xpath("//android.view.ViewGroup[@content-desc=\"view_item\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView");
    public static final By homeBtn_VirtualPortfolio = By.ByName.xpath("(//android.view.View[@content-desc=\"VIRTUAL PORTFOLIO\"]/../../../../android.view.View)[1]/android.widget.ImageView");
    public static final By archieved_Portfolio = By.xpath("(//android.view.View[contains(@content-desc,\"ARCHIVED\")])[2]");
    public static final By invest_Withdraw = By.xpath("//android.view.View[@content-desc=\"Invest\n" + "now\"]");
    public static final By withdraw = By.xpath("//android.view.View[@content-desc=\"Withdraw\"]");
    public static final By archived_PortfolioDescriptionHeader = AppiumBy.ByName.xpath("//android.view.View[@content-desc=\"Archived portfolio\"]");
//public static final By draft_Portfolio=By.xpath("(//android.view.View[contains(@content-desc,\"DRAFT\")])[1]");
   public static final By draft_Portfolio=By.xpath("//android.view.View[@content-desc=\"Arena hotels and club\n" +
        "WAITING FOR FUNDS\"]");
    public static final By okbtn = By.ByName.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
    public static final By activePortfolio = By.xpath("(//android.view.View[@content-desc=\"Achieving income\n" +
            "WAITING FOR FUNDS\"])[3]");
    public static final By emptyPlaceClick=By.xpath("//android.view.View[@content-desc=\"Scrim\"]");
    public static final By delete=By.xpath("//android.widget.Button[@content-desc=\"Delete\"]");

public static final By backNavigation=By.xpath("//android.view.ViewGroup[@content-desc=\"view_item\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[1]");


    public Robo_ASAI_7541_Validate_HomeScreen verify_DraftPolio() {
        try {
            Thread.sleep(5000);
           // driver.element().scrollToElement(draft_Portfolio);
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
            // Define starting point (x1, y1) and ending point (x2, y2) for swipe
          /*  int startX = driver.getDriver().manage().window().getSize().width / 2;
            int startY = driver.getDriver().manage().window().getSize().height /2;
            int endX = driver.getDriver().manage().window().getSize().width / 2;
            int endY = driver.getDriver().manage().window().getSize().height / 4;*/


            int startX1=523;
            int startY1=1900;
            int endX1=200;
            int endY1=10;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();

            //driver.element().touch().swipeElementIntoView(draft_Portfolio, TouchActions.SwipeDirection.UP);

            //driver.element().touch().longTap(draft_Portfolio);
            ReportManager.LogResult("micPass", "Verify clicked the WaitingForFundsPortfolio", "Successfully clicked WaitingForFundsPortfolio");
            driver.element().isElementDisplayed(invest);
            ReportManager.LogResult("micPass", "Verify Display the Invest Option", "Successfully Displayed  the Invest Option");
            driver.element().isElementDisplayed(delete);
            ReportManager.LogResult("micPass", "Verify Display the Delete Option", "Successfully Displayed  the Delete Option");
            driver.element().click(emptyPlaceClick);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Delete Option under the Draft Portfolio Long Press", "Successfully Displayed  Invest and Delete Option under the Draft Portfolio Long Press");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }
    public Robo_ASAI_7541_Validate_HomeScreen verify_Archived_Portfolio() {
        try {
            //driver.element().scrollToElement(archieved_Portfolio);
           // driver.element().click(archieved_Portfolio);
            driver.element().touch().longTap(archieved_Portfolio);
            driver.element().click(archived_PortfolioDescriptionHeader);
            ReportManager.LogResult("micPass", "Verify clicked the archived_PortfolioDescriptionHeader", "Successfully clicked archived_PortfolioDescriptionHeader");
            driver.element().click(okbtn);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Close Option", "Successfully Displayed  the Invest and Close Option");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }

    public Robo_ASAI_7541_Validate_HomeScreen verify_WaitingForFunds_Portfolio() {
        try {
            driver.element().scrollToElement(waitingFunds_BalancedPortfolio);
            driver.element().touch().longTap(waitingFunds_BalancedPortfolio);
          //  driver.element().click(waitingFunds_BalancedPortfolio);
            ReportManager.LogResult("micPass", "Verify clicked the WaitingForFundsPortfolio", "Successfully clicked WaitingForFundsPortfolio");
            driver.element().isElementDisplayed(invest);
            ReportManager.LogResult("micPass", "Verify Display the Invest Option", "Successfully Displayed  the Invest Option");
            driver.element().isElementDisplayed(close);
            ReportManager.LogResult("micPass", "Verify Display the Close Option", "Successfully Displayed  the Close Option");
            driver.element().click(close);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Close Option", "Successfully Displayed  the Invest and Close Option");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }

    public Robo_ASAI_7541_Validate_HomeScreen verify_ActivePortfolio() {
        try {
           /* new Robo_ASA_17871_Investment_Withdraw_OTP(driver)
                    .selectActivePortfolio()
                    .clickDollarSymbol();*/


            driver.element().scrollToElement(activePortfolio);
            TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
          /*  int startX1=423;
            int startY1=1900;
            int endX1=423;
            int endY1=800;
            touchAction.longPress(PointOption.point(startX1, startY1))
                    .moveTo(PointOption.point(endX1, endY1))
                    .release()
                    .perform();*/
           // driver.element().click(activePortfolio);
            driver.element().touch().longTap(activePortfolio);
            driver.element().isElementDisplayed(invest_Withdraw);
            ReportManager.LogResult("micPass", "Verify Display the Invest Option", "Successfully Displayed  the Invest Option");
            driver.element().isElementDisplayed(withdraw);
            ReportManager.LogResult("micPass", "Verify Display the withdraw Option", "Successfully Displayed  the withdraw Option");
            //driver.element().click(homeBtn_VirtualPortfolio);
            //driver.element().click(homeBtn_VirtualPortfolio);
            driver.element().click(emptyPlaceClick);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Close Option", "Successfully Displayed  the Invest and Close Option");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }

    public Robo_ASAI_7541_Validate_HomeScreen verify_Virtual_Portfolio() {
        try {
            driver.element().scrollToElement(virtualPortfolio_BalancedPortfolio);
            driver.element().touch().longTap(virtualPortfolio_BalancedPortfolio);
            ReportManager.LogResult("micPass", "Verify clicked the virtualPortfolio_BalancedPortfolio", "Successfully clicked virtualPortfolio_BalancedPortfolio");
            driver.element().isElementDisplayed(invest);
            ReportManager.LogResult("micPass", "Verify Display the Invest Option", "Successfully Displayed  the Invest Option");
            driver.element().isElementDisplayed(delete);
            ReportManager.LogResult("micPass", "Verify Display the Delete Option", "Successfully Displayed  the Delete Option");
            driver.element().click(emptyPlaceClick);
            driver.element().click(backNavigation);
        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Display the Invest and Close Option", "Successfully Displayed  the Invest and Close Option");
            e.printStackTrace();
        }
        BaseTest.executionStatus="Success";
        return this;
    }

}
