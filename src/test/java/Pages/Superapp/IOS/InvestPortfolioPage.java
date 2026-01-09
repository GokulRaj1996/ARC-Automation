package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

public class InvestPortfolioPage {
    private SHAFT.GUI.WebDriver driver;

    public InvestPortfolioPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    Report.ReportManager ReportManager;

    ////////// Locators //////////

    private By sell_Btn(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_portfolio_fund_card_"+index);
    }
    private By switch_Btn(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_fund_"+index+"_switch");
    }
    private By swipeableHolding(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/swiper_swipeable_item_" + index);
    }

    private By arbAccount(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_" + index);
    }

    private final By switchBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_fund_0_switch");
    private final By sellBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/swiper_right_actions_0");
    private final By manageAutoSubBtn = By.xpath("//android.widget.TextView[@text=\"Manage Auto-Subscription\"]");
    private final By reInvestTxt = By.xpath("(//android.widget.TextView[@text=\"Re-Invest dividend\"])[2]");
    private final By unitsTxt = By.xpath("(//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Units\"])[1]");
    private final By unitsView = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/if_portfolio_fund_card_0\"]//child::android.view.ViewGroup[2]");
    private final By scrollView = By.xpath("//android.widget.ScrollView");
    private final By threeDotMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By manageAutoSub = AppiumBy.accessibilityId("com.alrajhicapital:id/if_option_1");
    private final By manageAutoSubIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[5]");
    private final By sourceOfCashBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/change_source_of_cash_button");
    private final By arbAccountsCard = AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arb_account");
    private final By arbAccountsCard2 = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/source_card_arb_account\"])[2]");
    private final By arbAccountsUSD = AppiumBy.xpath("(//XCUIElementTypeOther[@name='view_item'])[54]");
    private final By newInvestPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_1");
    private final By portfolioName = AppiumBy.accessibilityId("com.alrajhicapital:id/add_mutual_fund_portfolio_input_container");
    private final By nextBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/next");
    private final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By goToPortfolioBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_main_button");
    private final By returnBtn = AppiumBy.accessibilityId("Return");
    private final By sell = AppiumBy.accessibilityId("com.alrajhicapital:id/sell");
    private final By currencyDropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/asset_new_portfolio_currency_dropdown");
    private final By usdValue = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_1");
    private final By proceedWithLinking_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/proceed");
    private final By proceedWithOutLinking_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/proceed_without_linking_button");
    private final By newPortfolioConfirm_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button");
    private final By linkCurrentAccount_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/if_link_text_0");
    private final By xIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By portfoliosList = AppiumBy.accessibilityId("com.alrajhicapital:id/if_portfolio_screen_app_bar_select_portfolio");
    private final By newPortfolioBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button");
    private final By addCash_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash");
    private final By withdraw_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/withdraw");
    private final By transfer_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_button");
    private final By error_msg_for_profile = AppiumBy.accessibilityId("com.alrajhicapital:id/-_error");
    private final By back_button = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    private final By if_funds = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_0");
    private final By if_sell = AppiumBy.accessibilityId("com.alrajhicapital:id/if_fund_0_sell");
    private final By if_Sell = AppiumBy.accessibilityId("com.alrajhicapital:id/sell_button");
    private final By if_confirm = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By if_submit = AppiumBy.accessibilityId("com.alrajhicapital:id/submit");
    private By selectArbAccount(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_" + String.valueOf(index));
    }


    /////////// Actions //////////

    @Step("click on sell btn")
    public InvestPortfolioPage clickOnSellBtn(int index) {
        driver.element().verifyThat(sell_Btn(index)).exists().perform();
        driver.element().click(sell_Btn(index));
        Report.ReportManager.LogResult("micPass", "click on sell btn", "clicked Successfully");
        return this;
    }
    @Step("click on portfolio list")
    public InvestPortfolioPage selectPortfoliosList() {
        driver.touch().tap(portfoliosList);
        Report.ReportManager.LogResult("micPass", "select portfolios list", "selected Successfully");
        return this;
    }
    @Step("verify On Transfer Btns")
    public InvestPortfolioPage verifyOnTransferBtns() {
        driver.element().verifyThat(addCash_Btn).exists().perform();
        driver.element().verifyThat(withdraw_Btn).exists().perform();
        driver.element().verifyThat(transfer_Btn).exists().perform();
        Report.ReportManager.LogResult("micPass", "verify On Transfer Btns", "verified Successfully");
        return this;
    }

    @Step("select arb account")
    public InvestPortfolioPage selectArbAccount2() {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.touch().tap(arbAccountsCard).tap(selectArbAccount(0));
        Report.ReportManager.LogResult("micPass", "select ARB account", "ARB Account selected Successfully");
        return this;
    }

    @Step("click on add cash button")
    public InvestPortfolioPage clickOnAddCashIOS() throws InterruptedException {
        driver.element().verifyThat(addCash_Btn).exists().perform();
        driver.element().click(addCash_Btn);
        Report.ReportManager.LogResult("micPass", "click on add cash button", "button clicked Successfully");
        return this;
    }

    @Step("click on new portfolio button")
    public InvestPortfolioPage clickOnNewPortfolioBtn() throws InterruptedException {
        driver.element().verifyThat(newPortfolioBtn).exists().perform();
        driver.element().click(newPortfolioBtn);
       /* driver.element().verifyThat(newInvestPortfolio).exists().perform();
        driver.touch().tap(newInvestPortfolio);*/
        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "button clicked Successfully");
        return this;
    }

    @Step("create SAR portfolio")
    public InvestPortfolioPage createSarPortfolio(String name) throws InterruptedException {
        driver.element().verifyThat(portfolioName).exists().perform();
        driver.element().typeAppend(portfolioName, name).click(returnBtn).click(nextBtn);
        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "button clicked Successfully");
        return this;
    }

    @Step("create SAR portfolio error handling")
    public InvestPortfolioPage createSarPortfolioWithErrorHandling(String name,String errorMsg) throws InterruptedException {
        driver.element().verifyThat(portfolioName).exists().perform();
        driver.element().click(portfolioName).typeAppend(portfolioName, name).click(returnBtn);
        driver.element().verifyThat(error_msg_for_profile).text().contains(errorMsg);
        Report.ReportManager.LogResult("micPass", "verify on feedback text", "verified successfully");
        return this;
    }

    @Step("Click back button to come out from portfolio creation")
    public InvestPortfolioPage clickBackButton() throws InterruptedException {

        driver.element().click(back_button);
        Report.ReportManager.LogResult("micPass", "Back button clicked", "click successfully");
        return this;
    }


    @Step("create USD portfolio")
    public InvestPortfolioPage createUsdPortfolio(String name) throws InterruptedException {
        driver.element().verifyThat(portfolioName).exists().perform();
        driver.element().typeAppend(portfolioName, name).click(returnBtn);
        driver.touch().tap(nextBtn);
        //driver.touch().tap(usdValue).tap(nextBtn);
        Report.ReportManager.LogResult("micPass", "click on new portfolio button", "button clicked Successfully");
        return this;
    }

   @Step("Click on Proceed without Linking Btn")
    public InvestPortfolioPage clickOnProceedWithoutLinking() throws InterruptedException {
        driver.element().click(proceedWithOutLinking_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Proceed without Linking Btn", "button clicked Successfully");
        return this;
    }

   @Step("Validate that current account for the user is displayed")
    public InvestPortfolioPage validateCurrentAccount() throws InterruptedException {
        driver.element().verifyThat(linkCurrentAccount_TXT);
        driver.element().verifyThat(linkCurrentAccount_TXT).text().isEqualTo("Link Current Account");
        Report.ReportManager.LogResult("micPass", "Click on Proceed without Linking Btn", "button clicked Successfully");
        return this;
    }

      @Step("Click on x icon")
    public InvestPortfolioPage clickOnX() throws InterruptedException {
        driver.element().verifyThat(xIcon).exists().perform();
        driver.element().click(xIcon);
        Report.ReportManager.LogResult("micPass", "Click on x icon", "clicked Successfully");
        return this;
    }

    @Step("Click on x icon")
    public InvestPortfolioPage clickif_funds() throws InterruptedException {
        driver.element().verifyThat(if_funds).exists().perform();
        driver.element().click(if_funds);
        Report.ReportManager.LogResult("micPass", "Click on x icon", "clicked Successfully");
        return this;
    }

    @Step("Click on confirm")
    public InvestPortfolioPage clickif_confirm() throws InterruptedException {
        boolean elestatus=driver.getDriver().findElement(if_confirm).isDisplayed();
        try {
            driver.element().verifyThat(if_confirm).exists().perform();
            driver.element().click(if_confirm);
            Report.ReportManager.LogResult("micPass", "Click on x icon", "clicked Successfully");
        }
        catch (Exception e){
            Report.ReportManager.LogResult("micPass", "Check Confirm button is displayed", "Confirm button is not displayed");
        }
        return this;
    }

    @Step("Click on x icon")
    public InvestPortfolioPage clickif_submit() throws InterruptedException {
        driver.element().verifyThat(if_submit).exists().perform();
        driver.element().click(if_submit);
        Report.ReportManager.LogResult("micPass", "Click on x icon", "clicked Successfully");
        return this;
    }

    @Step("Click on x icon")
    public InvestPortfolioPage clickif_sell() throws InterruptedException {

        driver.element().verifyThat(if_sell).exists().perform();
        driver.element().click(if_sell);
        Report.ReportManager.LogResult("micPass", "Click on x icon", "clicked Successfully");
        return this;
    }

    @Step("Click on x icon")
    public InvestPortfolioPage clickif_Sellbtn() throws InterruptedException {
        driver.element().verifyThat(if_Sell).exists().perform();
        driver.element().click(if_Sell);
        Report.ReportManager.LogResult("micPass", "Click on x icon", "clicked Successfully");
        return this;
    }



   @Step("Click on Proceed with Linking Btn")
    public InvestPortfolioPage clickOnProceedWithLinking() throws InterruptedException {
        driver.element().verifyThat(proceedWithLinking_BTN).exists().perform();
        driver.element().click(proceedWithLinking_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Proceed without Linking Btn", "button clicked Successfully");
        return this;
    }
    @Step("Click on New Portfolio Summary Confirm BTN")
    public InvestPortfolioPage clickOnConfirmNewPortfolio() throws InterruptedException {
        driver.element().verifyThat(newPortfolioConfirm_BTN).exists().perform();
        driver.element().click(newPortfolioConfirm_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Proceed without Linking Btn", "button clicked Successfully");
        return this;
    }

    @Step("verify on success sheet")
    public InvestPortfolioPage verifyOnSuccessMsg() throws InterruptedException {
        driver.element().assertThat(successTxt).exists().perform();
        driver.element().assertThat(successTxt).text().contains("has been successfully created");
        driver.element().assertThat(goToPortfolioBtn).exists().perform();
        driver.element().click(goToPortfolioBtn);
        Report.ReportManager.LogResult("micPass", "verify on success message", "message verified Successfully");
        return this;
    }

    @Step("select ARB Account Option")
    public InvestPortfolioPage selectArbAccountOption() {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.element().click(arbAccountsCard);
        Report.ReportManager.LogResult("micPass", "select ARB account Option", "ARB Account selected Successfully");
        return this;
    }

    @Step("select ARB Account USD")
    public InvestPortfolioPage selectArbAccountUSD() {
        driver.element().verifyThat(selectArbAccount(0)).exists().perform();
        driver.element().click(selectArbAccount(0));
        Report.ReportManager.LogResult("micPass", "select ARB account USD", "ARB Account USD selected Successfully");
        return this;
    }


    @Step("select ARB Account")
    public InvestPortfolioPage selectArbAccount(String index) {
        driver.element().verifyThat(arbAccountsCard).exists().perform();
        driver.touch().tap(arbAccountsCard).tap(arbAccount("0"));
        Report.ReportManager.LogResult("micPass", "select ARB account", "ARB Account selected Successfully");
        return this;
    }

    @Step("Click on source of cash")
    public InvestPortfolioPage clickOnSourceOfCash() {
        driver.touch().tap(sourceOfCashBtn);
        Report.ReportManager.LogResult("micPass", "Click on source of cash button", "source of cash button Clicked Successfully");
        return this;
    }

    @Step("Click on Manage Auto-Subscription")
    public InvestPortfolioPage clickOnMangeAutoSub() throws InterruptedException {
        Thread.sleep(4000);
        driver.element().verifyThat(manageAutoSub).exists().perform();
        driver.touch().tap(manageAutoSub);
        Report.ReportManager.LogResult("micPass", "Click on manage auto subscription button", "mange auto subscription Clicked Successfully");
        return this;
    }

    @Step("Click on Manage Auto-Subscription")
    public InvestPortfolioPage clickOnMangeAutoSubIOS() {
        driver.touch().tap(manageAutoSubIOS);
        Report.ReportManager.LogResult("micPass", "Click on manage auto subscription button", "mange auto subscription Clicked Successfully");
        return this;
    }

    @Step("Click on 3 dot menu")
    public InvestPortfolioPage clickOn3dotMenu() {
        driver.touch().tap(threeDotMenu);
        Report.ReportManager.LogResult("micPass", "Click on 3 dots menu", "3 dots menu Clicked Successfully");
        return this;
    }

    @Step("Click on 3 dot menu")
    public InvestPortfolioPage clickOn3dotMenuIOS() throws InterruptedException {
//        new TouchAction((PerformsTouchActions) driver.getDriver())
//                .tap(PointOption.point(390, 85))
//                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5))).perform();
        utils.tapByLocation(driver,390, 85);
        Report.ReportManager.LogResult("micPass", "Click on 3 dots menu", "3 dots menu Clicked Successfully");
        return this;
    }

    @Step("Click on withdraw")
    public InvestPortfolioPage clickOnWithdrawIOS() throws InterruptedException {
        Thread.sleep(9000);
        utils.tapByLocation(driver,220, 385);
        Report.ReportManager.LogResult("micPass", "Click on withdraw button", "withdraw Clicked Successfully");
        return this;
    }

    @Step("Click on sell button")
    public InvestPortfolioPage clickOnSellBtnIOS() throws InterruptedException {
        Thread.sleep(3000);
        utils.tapByLocation(driver,216, 747);
        Report.ReportManager.LogResult("micPass", "Click on sell button", "sell Clicked Successfully");
        return this;
    }

    @Step("Swipe and click on switch")
    public InvestPortfolioPage clickOnSwitch(int index) throws InterruptedException {
       driver.element().verifyThat(switch_Btn(index)).exists().perform();
       driver.element().click(switch_Btn(index));
        Report.ReportManager.LogResult("micPass", "Click on switch", "switch btn Clicked Successfully");
        return this;
    }

    @Step("Swipe and click on switch")
    public InvestPortfolioPage clickOnSwitchIOS() throws InterruptedException {
        ReportManager = new ReportManager(driver);
        utils.tapByLocation(driver,325,747);
        ReportManager.LogResult("micPass", "Click on switch", "switch btn Clicked Sucessfully");

        return this;
    }

    @Step("Swipe and click on sell")
    public InvestPortfolioPage swipeAndClickOnSell() {
        driver.touch().swipeElementIntoView(driver.element().getText(unitsTxt), TouchActions.SwipeMovement.VERTICAL)
                .swipeElementIntoView(swipeableHolding("0"), sellBtn, TouchActions.SwipeDirection.RIGHT).tap(sellBtn);
        ReportManager.LogResult("micPass", "Click on ........", "........ Clicked Sucessfully");
        return this;
    }

    @Step("click on manage auto subscription button")
    public InvestPortfolioPage clickOnManageAutoBtn() {
        driver.touch().tap(manageAutoSubBtn);
        ReportManager.LogResult("micPass", "Click on Manage auto sub Button", " Manage auto sub Button Clicked Sucessfully");
        return this;
    }

    public InvestPortfolioPage clickOnSellBtn() throws InterruptedException {
        Thread.sleep(3000);
        driver.element().scrollToElement(sell);
        driver.element().click(sell);
        Report.ReportManager.LogResult("micPass", "Click on sell button", "sell Clicked Successfully");
        return this;
    }

}
