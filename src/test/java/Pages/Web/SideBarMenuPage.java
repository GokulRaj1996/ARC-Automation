package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SideBarMenuPage extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public SideBarMenuPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By alert = By.id("alerts-sidebar-button");
    private final By createAlertButton = By.id("alerts-create-button");
    private final By watchListButton = By.id("watch-list-sidebar-button");
    private final By tradeButton = By.id("trade");
    private final By cashButton = By.id("cash");
    private final By ordersButton = By.id("orders");
    private final By buyButton = By.xpath("//button[@id='trade-operation-button'][1]");
    private final By kycPopup = By.xpath("//*[text()='KYC expired!']/../preceding-sibling::div[2]/button");
    private final By orderDetail = By.xpath("//span[(text()='Sent mrk')]");
    public void handleKycPopup(){
       /* try {
            if (driver.element().isElementDisplayed(kycPopup)) {
                driver.element().click(kycPopup);
            }
        }catch (Exception e){

        }*/
    }

    @Step("Click on orders SideBar Button")
    public void clickOrdersButton() {
        verifyElement(ordersButton);;
        webClick(ordersButton);
        if (driver.element().isElementDisplayed(getPElement("All orders has been made"))) {
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Click on SideBar orders Btn", "SideBar orders  Btn Clicked Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Click on SideBar orders Btn", "Error in orders Trade btn");
        }
    }

    @Step("Click on Watchlist SideBar Button")
    public void clickWatchListButton() {
        verifyElement(watchListButton);;
        webClick(watchListButton);
        ReportManager.LogResult("micPass", "WatchList Button Clicked.", "WatchList Button Clicked Sucessfully");
    }

    @Step("Click on Trade SideBar Button")
    public void clickTradeButton() {
//        verifyElement(tradeButton);
//        webClick(tradeButton);
//        if (!driver.element().isElementDisplayed(buyButton)){
//            webClick(tradeButton);
//         }
//        if (driver.element().isElementDisplayed(buyButton)) {
//            BaseTest.executionStatus="Success";
//            ReportManager.LogResult("micPass", "Click on SideBar Trade Btn", "SideBar Trade  Btn Clicked Sucessfully");
//        }else {
//            BaseTest.loginStatus = false;
//            ReportManager.LogResult("micFail", "Click on SideBar Trade Btn", "Error in SideBar Trade btn");
//        }
    }

    @Step("Click on Alert SideBar Button")
    public void clickAlertButton() {
        verifyElement(alert);;
        webClick(alert);
        if (driver.element().isElementDisplayed(createAlertButton)) {
            BaseTest.loginStatus = true;
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Click on SideBar Alert Btn", "SideBar Alert  Btn Clicked Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Click on SideBar Alert Btn", "Error in SideBar Alert btn");
        }
    }

    @Step("Click on Cash SideBar Button")
    public void clickCashButton() {
        verifyElement(cashButton);;
        webClick(cashButton);
        if (driver.element().isElementDisplayed(By.xpath("//div[contains(text(),'Transactions')]"))) {
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Click on SideBar Cash Btn", "SideBar Cash  Btn Clicked Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Click on SideBar Cash Btn", "Error in SideBar Cash btn");
        }
    }

    /*@Step("Click on Order SideBar Button")
    public void clickOrderButton() {
        verifyElement(ordersButton);;
        webClick(ordersButton);
        if (driver.element().isElementDisplayed(orderDetail)) {
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Click on SideBar Order Btn", "SideBar Order  Btn Clicked Sucessfully");
        }else {
            BaseTest.loginStatus = false;
            ReportManager.LogResult("micFail", "Click on SideBar Order Btn", "Error in SideBar Order btn");
        }
    }*/

}
