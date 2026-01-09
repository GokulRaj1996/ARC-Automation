package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SideMenuPage {
    private SHAFT.GUI.WebDriver driver;

    public SideMenuPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ////////////

    private final By burgerMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_drawer");
    private final By homeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_navigation_item_0");
    private final By internationalDrawer = AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_international_brokerage_toggle");
    private final By internationalCashTransfer = AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_international_brokerage_accordion_item_5");
    private final By scrollableSideMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_drawer_container");
    private final By internalTransferBtn = By.xpath("//android.widget.TextView[@text=\"Internal Transfer\"]");

    private final By cashOutBtn = By.xpath("//android.widget.TextView[@text=\"Cash Out\"]");
    private final By addCashBtn = By.xpath("//android.widget.TextView[@text=\"Add Cash\"]");
    private final By sourchOfCashTxt = By.xpath("//android.widget.TextView[@text=\"Select source of cash\"]");


    ////////// Actions ////////////
    ReportManager ReportManager;
    @Step("Click on burger menu")
    public SideMenuPage clickOnBurgerMenu(){
        ReportManager = new ReportManager(driver);

        driver.touch().tap(burgerMenu);
        ReportManager.LogResult("micPass","Click on burgerMenu","burgerMenu Clicked Sucessfully");

        return this;
    }
    @Step("Click on internal transfer")
    public SideMenuPage clickOnInternalTransfer(){
        driver.touch().tap(internalTransferBtn);
        ReportManager.LogResult("micPass","Click on internalTransferBtn","internalTransferBtn Clicked Sucessfully");

        return this;
    }
    @Step("Navigate to home screen")
    public SideMenuPage navigateToHomeScreen(){
        driver.touch().tap(burgerMenu)
                .tap(homeBtn);
        ReportManager.LogResult("micPass","Click on burgerMenu and homeBtn","burgerMenu and homeBtn Clicked Sucessfully");

        return this;
    }
    @Step("Click on cash out")
    public SideMenuPage clickOnCashOut(){
        driver.touch().tap(cashOutBtn);
        ReportManager.LogResult("micPass","Click on cashOutBtn","cashOutBtn Clicked Sucessfully");

        return this;
    }
    @Step("Click on add cash")
    public SideMenuPage clickOnAddCash(){
        driver.touch().tap(addCashBtn);
        ReportManager.LogResult("micPass","Click on addCashBtn","addCashBtn Clicked Sucessfully");

        return this;
    }

    @Step("Click on international brokerage drawer")
    public SideMenuPage clickOnInternationalDrawer(){
        driver.touch().tap(internationalDrawer);
        ReportManager.LogResult("micPass","Click on internationalDrawer","internationalDrawer Clicked Sucessfully");

        return this;
    }
    @Step("Click on international cash transfer ")
    public SideMenuPage clickOnInternationalCashTransfer(){
        driver.touch().swipeElementIntoView(scrollableSideMenu,internationalCashTransfer, TouchActions.SwipeDirection.DOWN)
                .tap(internationalCashTransfer);;
        ReportManager.LogResult("micPass","Swipe on internationalCashTransfer","internationalCashTransfer swiped Sucessfully");
        ReportManager.LogResult("micPass","Click on internationalCashTransfer","internationalCashTransfer Clicked Sucessfully");

        return this;
    }


    @Step("validate on cash out")
    public SideMenuPage validateOnCashOut(){
        driver.verifyThat().element(cashOutBtn).exists().perform();
        ReportManager.LogResult("micPass","Verify  on cashOutBtn","cashOutBtn verified ");


        return this;
    }
    @Step("validate on add cash")
    public SideMenuPage validateOnAddCash(){
        driver.verifyThat().element(sourchOfCashTxt).exists().perform();
        ReportManager.LogResult("micPass","Verify  sourchOfCashTxt","sourchOfCashTxt verified ");

        return this;
    }

}
