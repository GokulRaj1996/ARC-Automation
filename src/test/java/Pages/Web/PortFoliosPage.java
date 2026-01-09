package Pages.Web;
import java.util.concurrent.TimeUnit;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
// or if using old Selenium:
import java.util.concurrent.TimeUnit;

import java.time.Duration;
import java.util.List;
import java.awt.*;
import java.sql.Driver;

public class PortFoliosPage extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public PortFoliosPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private final By addCash = By.id("portfolio-add-cash-button");
    private final By withDrawCash = By.id("portfolio-withdraw-button");
    private final By internalTransferButton = By.id("portfolio-internal-transfer-button");
    private final By refreshButton = By.id("portfolio-refresh-button");
    private final By portfolioSaudiMarketFilterButton = By.id("portfolio-saudi-market-filter-button");
    private final By portfolioIBFilterButton = By.id("portfolio-international-brokerage-filter-button");
    private final By portfolioAMFilterButton = By.id("portfolio-alrajhi-mashura-filter-button");
    private final By portfolioInvestmentFundsFilterButton = By.id("portfolio-investment-funds-market-filter-button");
    private final By portfolioPillDropDownButton = By.xpath("(//div[@id='portfolio-pill-drop-down-button'])[1]");
    private final By cashDetailsButton = By.id("portfolio-cash-details-button");
    private final By totalCashLabel = By.xpath("(//p[contains(text(),'Total Cash')])[1]");
    private final By totalValueLabel = By.xpath("//p[contains(text(),'Total Value')]");


    private final By totalValue = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[1]/div/div[1]/p[2]/span[1]");
    private final By totalCash = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[1]/div[2]/div[1]/div[2]/p[2]/span[1]");

    private final By watchListLabel = By.xpath("//p[contains(text(),'Add holdings to watchlist')]");
    private final By watchListItems = By.xpath("//div[@role='radiogroup']");

    private final By menuItemReportingButton = By.id("undefinedmenu-item-reporting-button");
    private final By menuItemDisablePortfolioButton = By.id("undefinedmenu-item-disable_portfolio-button");
    private final By menuItemRenamePortfolioButton = By.id("undefinedmenu-item-rename_portfolio-button");
    private final By menuItemPortfolioPreferencesButton = By.id("undefinedmenu-item-portfolio_preferences-button");
    private final By menuItemStockTransferButton = By.id("undefinedmenu-item-stock_transfer-button");
    private final By menuItemAddHoldingsToWatchlistButton = By.id("undefinedmenu-item-add_holdings_to_watchlist-button");
    private final By menuItemLiquidatePortfolioButton = By.id("undefinedmenu-item-liquidate_portfolio-button");
    private final By menuItemIPOServicesButton = By.id("undefinedmenu-item-IPO Services-button");
    private final By menuItemDownloadPortfolioDetailsButton = By.id("undefinedmenu-item-download_portfolio_details-button");
    private final By menuItemApplyFinanceButton = By.id("undefinedmenu-item-apply_finance-button");
    private final By menuItemTradableRightsButton = By.id("undefinedmenu-item-tradable_rights-button");

    private final By portfolioAddWatchlistCloseButton = By.id("portfolio-add-watchlist-close-button");
    private final By addWatchListHoldingsButton = By.id("portfolio-add-watchlist-holdings-button");
    private final By newWatchListButton = By.id("portfolio-new-watchlist-button");
    private final By addToWatchlistButton = By.xpath("//button[text()='Add to Watchlist']");
    private final By successMsg = By.xpath("//*[text()='The stocks have been successfully added to the selected watchlist.']");
    private final By watchListSideBarButton = By.xpath("//*[@id='watch-list-sidebar-button']");
    private final By editWatchList = By.xpath("//*[@id='watch-list-display-select-button']");
    private final By selectAllWatchList = By.xpath("//button[@id='watch-list-display-select-button']");
    private final By stockCheckBoxes = By.xpath("//*[@type='button' and @role='checkbox']");
    private final By liquidatePortfolio = By.xpath("//*[text()='Yes, liquidate entire portfolio']");
    private final By liquidatePortfolioTab = By.xpath("//span[text()='Liquidate Portfolio']");
    private final By IPOServicesPortfolioTab = By.xpath("//span[text()='IPO Services']");
    private final By confirmationMessagesNo = By.xpath("//*[text()='No, I want to select holdings']");
    private final By confirmationMessagesYes = By.xpath("//*[text()='Yes, liquidate entire portfolio']");
    private final By confirmationMessages = By.xpath("//*[text()='Do you want to liquidate your entire portfolio at the market price ?']");
    private final By firstSuccessMessageLiquidity = By.xpath("//*[text()='The Portfolio Liquidation successfully']");
    private final By secondSuccessMessageLiquidity = By.xpath("//*[text()='Portfolio was successfully Liquidation']");
    private final By SuccessMessageLiquidity = By.xpath("//*[text()='The Portfolio Liquidation successfully']");
    private final By firstMarketPrice = By.xpath("(//div[@id='portfolio-liquidate-drop-down-input']/div/p[text()='Market price'])[1]");
    private final By selectLimitPrice = By.xpath("//*[text()='Limit price']");
    private final By selectedLimitPrice = By.xpath("//div[@id='portfolio-liquidate-drop-down-input']/div/p[text()='Limit price']");
    private final By inp_quantity = By.xpath("(//*[@id='portfolio-liquidate-quantity-input'])[1]");
    private final By firstCheckbox = By.xpath("(//*[@type='button' and @role='checkbox' and @id='portfolio-liquidate-checkbox-select'])[1]");
    private final By firstMessageOnNo = By.xpath("//*[text()='Liquidate holdings']");
    private final By secondMessageOnNo = By.xpath("//*[text()='Do you want to liquidate the selected holding?']");
    private final By btn_yesLiquidity = By.xpath("//button[text()='Yes, liquidate']");
    private final By btn_Confirm = By.xpath("//button[text()='Confirm']");
    private final By btn_cancelLiquidity = By.xpath("//button[text()='Cancel']");
    private final By yesButtonAfterNo = By.xpath("//*[text()='Yes, liquidate Select portfolio']");
    private final By successMessageOnConfirmYesAfterNo = By.xpath("//*[text()='Sell orders have been sent to the market. You can monitor them in the orders page']");


    private final By newPortfolioButton = By.id("portfolio-new-portfolio-button");
    private final By renamePortFolioTitleText = By.id("portfolio-rename-input");
    private final By portFolioRenameSaveButton = By.id("portfolio-save-rename-button");
    private final By portFolioRenameCancelButton = By.id("portfolio-cancel-rename-button");
    private final By portFolioSMAllHolding = By.id("sm-all_portfolios-portfolio-pill-button");
    private final By portFolioAMAllHolding = By.id("if-all_portfolios-portfolio-pill-button");

    private final By newPortFoliosPopup = By.xpath("//p[contains(text(),'Create Portfolio')]");
    private final By reNamePortFoliosPopup = By.xpath("//p[contains(text(),'Rename Portfolio')]");
    private final By reNamePortFoliosPopupErrorMsg = By.xpath("//p[contains(text(),'This field is required')]");
    private final By reNamePortFoliosPopupErrorMsgForSamePortFolioName = By.xpath("//p[contains(text(),'Portfolio name already exists')]");
    private final By reNamePortFoliosPopupErrorMsgForAlphanumeric = By.xpath("//p[contains(text(),'Please specify only alphanumeric characters')]");
    private final By smAllPortFoliosPillButtonText = By.xpath("//*[@id=\"sm-all_portfolios-portfolio-pill-button\"]/div/p");
    private final By smAllPortFoliosPillButtonTotal = By.xpath("//*[@id=\"sm-all_portfolios-portfolio-pill-button\"]/div/div/p[1]/span[1]");
    private final By smAllPortFoliosPillButtonDifference = By.xpath("//*[@id=\"sm-all_portfolios-portfolio-pill-button\"]/div/div/p[2]");
    private final By smAllPortFoliosPillCurrency = By.xpath("//*[@id=\"sm-all_portfolios-portfolio-pill-button\"]/div/div/p[1]/span[2]/span");
    private final By totalPortfoliosValue = By.xpath("(//p[text()='Total Portfolios Value']/following-sibling::p)[1]");
    private final By marketValue = By.xpath("(//p[text()='Market Value']/following-sibling::div/p)[1]");
    private final By totalCashValue = By.xpath("(//p[text()='Total Cash']/../following-sibling::p)[1]");

    private final By Portfolio_Tab = By.xpath("//a[contains(text(), 'Portfolios')]");
    private final By Fund_Tab = By.xpath("//a[contains(text(), 'Funds')]");
    private final By timestamp = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[1]/div[1]/div/p");
    private final By cashdetails_link = By.id("portfolio-cash-details-button");
    private final By totalPortfoliosvalue = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[1]/div/div[1]/p[2]");
    private final By market_value = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[1]/div/div[2]/div/p[1]/span[1]");
    private final By change_market_value = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[1]/div/div[2]/div/p[2]");
    private final By buyingpower_value = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[2]/div/div/div[1]/div/p/span[1]");
    private final By totalcash_2nd_section = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[2]/div/div/div[2]/div/p/span[1]");
    private final By blockedamount = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[2]/div/div/div[3]/div/p");
    private final By saudimarket_value = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[4]/div[1]/div[3]/p[1]");
    private final By investmentfund_value = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[4]/div[2]/div[3]/p[1]/span[1]");
    private final By internationalmarket_value = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[4]/div[3]/div[3]/p[1]/span[1]");
    private final By alrajhi_mashorah_value = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[4]/div[4]/div[3]/p[1]/span[1]");
    private final By saudimarket_opt_percentage = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[4]/div[1]/div[2]/div");
    private final By investmentfund__opt_percentage = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[4]/div[2]/div[2]/div");
    private final By internationalmarket_opt_percentage = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[4]/div[3]/div[2]/div");
    private final By alrajhi_mashorah_opt_percentage = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/section/div[1]/div[2]/div[4]/div[4]/div[2]/div");
    private final By Scrollbar = By.xpath("//*[@id=\"__app\"]/div[1]/div[1]/div[2]");
    private final By saudi_main_portfolio = By.id("sm-01200122891-portfolio-pill-button");
    private final By pill_drop_down_button = By.xpath("//*[@id=\"portfolio-pill-drop-down-button\"]/i");
    private final By stock_transfer_button = By.id("undefinedmenu-item-stock_transfer-button");
    private final By quantity = By.id("stock-transfer-quantity-input");
    private final By stock_transfer_next_button = By.id("stock-transfer-next-button");
    private final By stock_transfer_confirm_button = By.id("stock-transfer-confirm-button");
    private final By btn_accountAndCards = By.xpath("//button[text()='Accounts & Cards']");
    private final By btn_editAccounts = By.xpath("//p[text()='Accounts']/following-sibling::div[2]/div/div[2]/button");
    private final By btn_editNickName = By.xpath("//div[@role='menuitem']/p[text()='Edit Nickname']/..");
    private final By btn_deleteAccount = By.xpath("//div[@role='menuitem']/p[text()='Delete Account']/..");
    private final By btn_update = By.xpath("//button[text()='Update']");
    private final By inp_nickname = By.id("nickName");
    private final By deleteAccountConfirmMsz = By.xpath("//p[text()='Do you want to delete account?']");
    private final By specialCharInNicknameErrorMsz = By.xpath("//p[text()='Nickname validation failed. Please provide a valid Nickname.']");
    private final By portfoliosTab = By.xpath("//a[contains(text(), 'Portfolios')]");
//  private final By

    String TotalCash;
    String TotalValue;
    String saudimarket_holdings;
    String investmentfund_holdings;
    String internationalmarket_holdings;
    String alrajhi_mashorah_holdings;
    String Total_portfolio_value_text;
    String buying_power_text;
    String blocked_amount_txt;
    String saudimarket_opt;
    String investmentfund_opt;
    String internationalmarket_opt;
    String alrajhi_mashorah_opt;

    @Step("Verify Total Portfolios Values")
    public void verifyTotalPortfoliosValues(){
        verifyElement(totalPortfoliosValue);;
       String actualTotalPortfoliosValue= driver.getDriver().findElement(totalPortfoliosValue).getText();

                if(actualTotalPortfoliosValue.contains("SAR") && actualTotalPortfoliosValue.contains(",") && actualTotalPortfoliosValue.contains(".")){
                    ReportManager.LogResult("micPass", "Verify Total Portfolios Values", "verify Sucessfully");
                    BaseTest.executionStatus = "Success";
                }else{
                    ReportManager.LogResult("micFail", "Verify Total Portfolios Values"," not verify successfully");
                }

    }

    @Step("Verify Market Values")
    public void verifyMarketValues(){
        verifyElement(marketValue);;
        String actualMarketValue= driver.getDriver().findElement(marketValue).getText();

        if(actualMarketValue.contains("SAR") && actualMarketValue.contains(",") && actualMarketValue.contains(".")){
            ReportManager.LogResult("micPass", "Verify Market Values", "verify Sucessfully");
            BaseTest.executionStatus = "Success";
        }else{
            ReportManager.LogResult("micFail", "Verify Market Values"," not verify successfully");
        }

    }

    @Step("Click portfoliosTab")
    public void clickPortfoliosTab() {
        verifyElement(portfoliosTab);;
        webClick(portfoliosTab);
        if (driver.element().isElementDisplayed(totalValueLabel)) {
            ReportManager.LogResult("micPass", "Click on portfoliosTab", "PortfoliosTab Clicked Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Click on portfoliosTab", "Error in portfoliosTab click");
        }
    }


    @Step("Verify Total Cash Values")
    public void verifyTotalCashValues(){
        verifyElement(totalCashValue);;
        String actualTotalCashValue= driver.getDriver().findElement(totalCashValue).getText();

        if(actualTotalCashValue.contains("SAR") && actualTotalCashValue.contains(",") && actualTotalCashValue.contains(".")){
            ReportManager.LogResult("micPass", "Verify Total Cash Values", "verify Successfully");
            BaseTest.executionStatus = "Success";
        }else{
            ReportManager.LogResult("micFail", "Verify Total Cash Values"," not verify successfully");
        }

    }
    public void clickAllHoldingPillAM(){
        verifyElement(portFolioAMAllHolding);;
        webClick(portFolioAMAllHolding);
    }

    public void clickAllHoldingPillSM(){
        verifyElement(portFolioSMAllHolding);;
        webClick(portFolioSMAllHolding);
        ReportManager.LogResult("micPass", "All holding SM Pill clicked.", "Click Successful");
    }

    @Step("SaudiMarketAllHoldingDetails")
    public void validateSaudiMarketAllHoldingDetails(){
        validateElement(smAllPortFoliosPillButtonText," SaudiMarket All Holding Title -");
        validateElement(smAllPortFoliosPillButtonTotal," SaudiMarket All Holding Total  -");
        validateElement(smAllPortFoliosPillButtonDifference," SaudiMarket All Holding Difference  -");
    }
    @Step("Get Text from SaudiMarketAllHolding Currency")
    public void getSaudiMarketAllHoldingCurrency(String text){
        validateElementText(driver.element().getText(smAllPortFoliosPillCurrency),text, "SaudiMarketAllHolding Currency");

    }
    @Step("Get Text from SaudiMarketAllHolding Label")
    public void getSaudiMarketAllHoldingTitle(String text){
        validateElementText(driver.element().getText(smAllPortFoliosPillButtonText),text, "SaudiMarketAllHolding Label");

    }

    @Step("Get Text from SaudiMarketAllHolding Difference Label")
    public void getSaudiMarketAllHoldingDifference(String text){
        validateElementText(driver.element().getText(smAllPortFoliosPillButtonDifference),text, "SaudiMarketAllHolding Difference Label");

    }



    @Step("Validate Market Place Filter Button On Portfolios")
    public void validateMarketPlaceFilterButtonOnPortfolios(){
        driver.element().scrollToElement(portfolioSaudiMarketFilterButton);
        validateElement(portfolioSaudiMarketFilterButton," SaudiMarket Filter Button -");
        validateElement(portfolioIBFilterButton," IB Filter Button -");
        validateElement(portfolioAMFilterButton," AM Filter Button -");
        validateElement(portfolioInvestmentFundsFilterButton,"IF Filter Button -");
        ReportManager.LogResult("micPass", "Market Place Filter Button On Portfolios webpage",   "Market Place Filter Button On Portfolios present.");

    }


    @Step("Click ReName portfolio Cancel Button")
    public void clickRenamePortFolioCancelButton() {
        verifyElement(portFolioRenameCancelButton);;
        webClick(portFolioRenameCancelButton);
        ReportManager.LogResult("micPass", "Portfolio name Cancel button Clicked.", "Click Successful");

    }

    @Step("Click ReName portfolio Save Button")
    public void clickRenamePortFolioSaveButtonAndValidateAlphanumericError() {
        verifyElement(portFolioRenameSaveButton);;
        webClick(portFolioRenameSaveButton);
        validateElement(reNamePortFoliosPopupErrorMsgForAlphanumeric, " Please specify only alphanumeric characters -");
    }

    @Step("Click ReName portfolio Save Button")
    public void clickRenamePortFolioSaveButton() {
        verifyElement(portFolioRenameSaveButton);;
        webClick(portFolioRenameSaveButton);
        BaseTest.executionStatus = "Success";
    }

    @Step("Click ReName portfolio Save Button")
    public void clickRenamePortFolioSaveButtonAndValidatePortfolioNameAlreadyExistsError() {
        verifyElement(portFolioRenameSaveButton);;
        webClick(portFolioRenameSaveButton);
        ReportManager.LogResult("micPass", "Portfolio name Save button Clicked.", "Click Successful");

        validateElement(reNamePortFoliosPopupErrorMsgForSamePortFolioName, " Portfolio name already exists error message -");
    }

    @Step("Clear PortFolioName")
    public void clearPortFolioName() {
        verifyElement(renamePortFolioTitleText);;
        driver.element().clear(renamePortFolioTitleText);
        ReportManager.LogResult("micPass", "Clear ReName Portfolio text field", "ReName Portfolio Field Clear Sucessfully");
    }

    @Step("Enter PortFolioName")
    public void enterPortFolioName(String name) {
        verifyElement(renamePortFolioTitleText);;
        driver.element().typeAppend(renamePortFolioTitleText, name);
        ReportManager.LogResult("micPass", "Type ReName Portfolio text field", "ReName Portfolio Field typed Sucessfully");
    }

    @Step("Click ReName portfolio Save Button")
    public void clickRenamePortFolioSaveButtonAndValidateFieldIsRequiredError() {
        verifyElement(portFolioRenameSaveButton);;
        webClick(portFolioRenameSaveButton);
        validateElement(reNamePortFoliosPopupErrorMsg, " Field is Required error message -");
    }

    @Step("Click ReName portfolio Button")
    public void clickRenamePortFolioButton() {
        verifyElement(menuItemRenamePortfolioButton);;
        webClick(menuItemRenamePortfolioButton);
        ReportManager.LogResult("micPass", "Click on ReName portFolios PopUp", "Clicked Sucessfully");

        validateElement(reNamePortFoliosPopup, " ReName portFolios PopUp Title -");
    }

    @Step("Click New portfolio Button")
    public void clickNewPortFolioButton() {
        verifyElement(newPortfolioButton);;
        webClick(newPortfolioButton);
        ReportManager.LogResult("micPass", "Click on New portFolios Creation button.", "Clicked Sucessfully");

        validateElement(newPortFoliosPopup, " New portFolios Creation Title -");
    }

    @Step("Click Saudi Filter for Portfolios")
    public void clickSaudiPortFolios() throws InterruptedException {
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.element().scrollToElement(portfolioSaudiMarketFilterButton);
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        verifyElement(portfolioSaudiMarketFilterButton);;
        ReportManager.LogResult("micPass", "Click on Saudi portfolios", "Saudi Portfolio Clicked Sucessfully");
    }

    @Step("Click Saudi Filter for Portfolios")
    public void clickInvestmentFundsFolios() {
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        verifyElement(portfolioInvestmentFundsFilterButton);;
        webClick(portfolioInvestmentFundsFilterButton);
        ReportManager.LogResult("micPass", "Click on InvestmentFunds PortFolio.", "Clicked Sucessfully");

    }

    @Step("Click Three Dots for Saudi Portfolios")
    public void clickSaudiPortFoliosThreeDot() {
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        verifyElement(portfolioPillDropDownButton);;
        webClick(portfolioPillDropDownButton);
        ReportManager.LogResult("micPass", "Click on portfolios three dot", "Saudi Portfolio three dot Clicked Sucessfully");
    }

    @Step("Click Add To WatchList")
    public void clickAddHoldingToWatchList() {
        verifyElement(menuItemAddHoldingsToWatchlistButton);;
        webClick(menuItemAddHoldingsToWatchlistButton);
    }

    @Step("Validate AddWatchList Popup")
    public void validateAddWatchListPopup() {
        ReportManager = new ReportManager(driver);
        validateElement(portfolioAddWatchlistCloseButton, "portfolioAddWatchlistCloseButton");
        validateElement(addWatchListHoldingsButton, "addWatchListHoldingsButton");
        validateElement(newWatchListButton, "newWatchListButton");
        validateElement(watchListLabel, "watchListLabel");
        validateElement(watchListItems, "watchListItems");
        validateElementClickable(addWatchListHoldingsButton, "addWatchListHoldingsButton");
        BaseTest.executionStatus = "Success";
    }

    @Step("Validate AddWatchList Popup when no holiding")
    public void validateAddWatchListPopupWhenNoHolding() {
        ReportManager = new ReportManager(driver);
        validateElement(portfolioAddWatchlistCloseButton, "portfolioAddWatchlistCloseButton");
        validateElement(addWatchListHoldingsButton, "addWatchListHoldingsButton");
        validateElement(newWatchListButton, "newWatchListButton");
        validateElement(watchListLabel, "watchListLabel");
        validateElementIsNotClickable(addWatchListHoldingsButton, "addWatchListHoldingsButton");
        BaseTest.executionStatus = "Success";
    }

    @Step("Validate PortFoliosActionsMenu")
    public void validatePortFoliosActionsMenu() {
        ReportManager = new ReportManager(driver);
        validateElement(menuItemReportingButton, "menuItemReportingButton");
        validateElement(menuItemDisablePortfolioButton, "menuItemDisablePortfolioButton");
        validateElement(menuItemRenamePortfolioButton, "menuItemRenamePortfolioButton");
        validateElement(menuItemPortfolioPreferencesButton, "menuItemPortfolioPreferencesButton");
        validateElement(menuItemStockTransferButton, "menuItemStockTransferButton");
        validateElement(menuItemAddHoldingsToWatchlistButton, "menuItemAddHoldingsToWatchlistButton");
        validateElement(menuItemLiquidatePortfolioButton, "menuItemLiquidatePortfolioButton");
        validateElement(menuItemIPOServicesButton, "menuItemIPOServicesButton");
        validateElement(menuItemDownloadPortfolioDetailsButton, "menuItemDownloadPortfolioDetailsButton");
        validateElement(menuItemApplyFinanceButton, "menuItemApplyFinanceButton");
        validateElement(menuItemTradableRightsButton, "menuItemTradableRightsButton");

        validateElementClickable(menuItemReportingButton, "menuItemReportingButton");
        validateElementClickable(menuItemDisablePortfolioButton, "menuItemDisablePortfolioButton");
        validateElementClickable(menuItemRenamePortfolioButton, "menuItemRenamePortfolioButton");
        validateElementClickable(menuItemPortfolioPreferencesButton, "menuItemPortfolioPreferencesButton");
        validateElementClickable(menuItemStockTransferButton, "menuItemStockTransferButton");
        validateElementClickable(menuItemAddHoldingsToWatchlistButton, "menuItemAddHoldingsToWatchlistButton");
        validateElementClickable(menuItemLiquidatePortfolioButton, "menuItemLiquidatePortfolioButton");
        validateElementClickable(menuItemIPOServicesButton, "menuItemIPOServicesButton");
        validateElementClickable(menuItemDownloadPortfolioDetailsButton, "menuItemDownloadPortfolioDetailsButton");
        validateElementClickable(menuItemApplyFinanceButton, "menuItemApplyFinanceButton");
        validateElementClickable(menuItemTradableRightsButton, "menuItemTradableRightsButton");
        BaseTest.executionStatus = "Success";
    }

    @Step("Validate portfolios Page")
    public void validatePortFoliosPage() {
        ReportManager = new ReportManager(driver);
        validateElement(addCash, "addCash");
        validateElement(withDrawCash, "withDrawCash");
        validateElement(internalTransferButton, "internalTransferButton");
        validateElement(refreshButton, "refreshButton");
        validateElement(cashDetailsButton, "cashDetailsButton");
        validateElement(totalCashLabel, "totalCashLabel");
        validateElement(totalValueLabel, "totalValueLabel");

        validateElementClickable(addCash, "addCash");
        validateElementClickable(withDrawCash, "withDrawCash");
        validateElementClickable(internalTransferButton, "internalTransferButton");
        validateElementClickable(refreshButton, "refreshButton");
        validateElementClickable(cashDetailsButton, "cashDetailsButton");
        ReportManager.LogResult("micPass", "Portfolio page items Validates on webpage", "All elements Present and clickable on webpage");

        BaseTest.executionStatus = "Success";

    }

    @Step("Validate portfolio_1st_section_details")
    public void ASW_527_check_portfolio_1st_section_details() {


        {
            verifyElement(Portfolio_Tab);;
            webClick(Portfolio_Tab);
            if (driver.element().isElementDisplayed(totalValue)) {
                TotalValue = driver.element().getText(totalValue);
                ReportManager.LogResult("micPass", "Fetching the total Value", "Total Value is Fetched successfully " + TotalValue);
            } else {
                ReportManager.LogResult("micFail", "Fetching the total Value", "Error Fetching total value ");
            }

            if (driver.element().isElementDisplayed(refreshButton)) {
                webClick(refreshButton);
                ReportManager.LogResult("micPass", "Clicking on refresh button", "Portfolio is refreshed successfully ");
            } else {
                ReportManager.LogResult("micFail", "Fetching the total Value", "Error in refreshing the portfolio ");
            }
            if (driver.element().isElementDisplayed(totalCash)) {

                TotalCash = driver.element().getText(totalCash);
                ReportManager.LogResult("micPass", "Fetching the total Cash", "Total Cash is Fetched successfully " + TotalCash);
            } else {
                ReportManager.LogResult("micFail", "Fetching the total Cash", "Error Fetching total Cash ");
            }

            if (driver.element().isElementDisplayed(totalCash)) {

                TotalCash = driver.element().getText(totalCash);
                BaseTest.executionStatus ="Success";
                ReportManager.LogResult("micPass", "Fetching the total Cash", "Total Cash is Fetched successfully " + TotalCash);
            } else {
                ReportManager.LogResult("micFail", "Fetching the total Cash", "Error Fetching total Cash ");
            }
        }
    }


    public void ASW_533_verify_clickable_links_1st_section() {

        {
            verifyElement(Portfolio_Tab);;
            webClick(Portfolio_Tab);
            if (driver.element().isElementDisplayed(addCash)) {
                webClick(addCash);
                ReportManager.LogResult("micPass", "Clicking on AddCash_button", "AddCash_button is clicked successfully ");
            } else {
                ReportManager.LogResult("micFail", "Clicking on AddCash_button", "Error in clicking on AddCash_button ");
            }
            if (driver.element().isElementDisplayed(withDrawCash)) {

                webClick(withDrawCash);
                ReportManager.LogResult("micPass", "Clicking on AddCash Withdraw_button", "AddCash Withdraw_button is clicked successfully");
            } else {
                ReportManager.LogResult("micFail", "Clicking on AddCash Withdraw_button", "Error in clicking on AddCash Withdraw_button");
            }
            if (driver.element().isElementDisplayed(internalTransferButton)) {

                webClick(internalTransferButton);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Clicking on InternalTransfer_button", "InternalTransfer_button is clicked successfully");
            } else {
                ReportManager.LogResult("micFail", "Clicking on InternalTransfer_button", "Error in clicking on InternalTransfer_button ");
            }
        }
    }


    public void ASW_561_Check_details_asset_allocation_Bar() throws InterruptedException {

        {
            verifyElement(Portfolio_Tab);;
            webClick(Portfolio_Tab);
            webClick(withDrawCash);
            Thread.sleep(5000);
            driver.element().clickAndHold(Scrollbar).scrollToElement(investmentfund_value);
            driver.element().scrollToElement(saudimarket_value);
            if (driver.element().isElementDisplayed(saudimarket_opt_percentage)) {
                saudimarket_opt = driver.element().getText(saudimarket_opt_percentage);
                ReportManager.LogResult("micPass", "Fetching saudimarket_opt_percentage", "Total Cash is Fetched successfully " + saudimarket_opt);
                investmentfund_opt = driver.element().getText(investmentfund__opt_percentage);
                ReportManager.LogResult("micPass", "Fetching investmentfund__opt_percentage", "Total Cash is Fetched successfully " + investmentfund_opt);
                internationalmarket_opt = driver.element().getText(internationalmarket_opt_percentage);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Fetching internationalmarket_opt_percentage", "Total Cash is Fetched successfully " + internationalmarket_opt);
            } else {
                ReportManager.LogResult("micFail", "Fetching percentage", "Error Fetching percentage");
            }
        }
    }

    public void ASW_558_Check_info_below_asset_allocation_Bar_robo_Funds() throws InterruptedException {

        {
            verifyElement(Portfolio_Tab);;
            webClick(Portfolio_Tab);
            webClick(withDrawCash);
            Thread.sleep(5000);
            driver.element().clickAndHold(Scrollbar).scrollToElement(investmentfund_value);

            driver.element().scrollToElement(saudimarket_value);

            if (driver.element().isElementDisplayed(alrajhi_mashorah_value)) {

                alrajhi_mashorah_holdings = driver.element().getText(alrajhi_mashorah_value);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Fetching alrajhi_mashorah_value", "Total Cash is Fetched successfully " + alrajhi_mashorah_holdings);
            } else {
                ReportManager.LogResult("micFail", "Fetching alrajhi_mashorah_value", "Error Fetching total Cash ");
            }
        }
    }

    public void ASW_557_Check_info_below_asset_allocation_Bar_international_Funds() throws InterruptedException {

        {
            verifyElement(Portfolio_Tab);;
            webClick(Portfolio_Tab);
            webClick(withDrawCash);
            Thread.sleep(5000);
            driver.element().clickAndHold(Scrollbar).scrollToElement(investmentfund_value);

            driver.element().scrollToElement(saudimarket_value);

            if (driver.element().isElementDisplayed(internationalmarket_value)) {

                internationalmarket_holdings = driver.element().getText(internationalmarket_value);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Fetching internationalmarket_value", "Total Cash is Fetched successfully " + internationalmarket_holdings);
            } else {
                ReportManager.LogResult("micFail", "Fetching internationalmarket_value", "Error Fetching total Cash ");
            }
        }
    }

    public void ASW_358_Action_menu_stock_transfer_validation_transfer_stocks_from_source_to_destination() throws InterruptedException {

        {
            verifyElement(Fund_Tab);;
            webClick(Fund_Tab);

            verifyElement(Portfolio_Tab);;
            webClick(Portfolio_Tab);
            webClick(withDrawCash);
            Thread.sleep(5000);
            driver.element().clickAndHold(Scrollbar).scrollToElement(investmentfund_value);

            driver.element().scrollToElement(saudimarket_value);

            if (driver.element().isElementDisplayed(saudimarket_value)) {

               webClick(saudi_main_portfolio);
               webClick(pill_drop_down_button);
               webClick(stock_transfer_button);
               driver.element().type(quantity,"2");
               webClick(stock_transfer_next_button);
               webClick(stock_transfer_confirm_button);

                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Fetching internationalmarket_value", "Total Cash is Fetched successfully " + internationalmarket_holdings);
            } else {
                ReportManager.LogResult("micFail", "Fetching internationalmarket_value", "Error Fetching total Cash ");
            }
        }
    }

    public void ASW_554_Check_info_below_asset_allocation_Bar_investment_funds() throws InterruptedException {

        {
            verifyElement(Portfolio_Tab);;
            webClick(Portfolio_Tab);
            webClick(withDrawCash);
            Thread.sleep(5000);
            driver.element().clickAndHold(Scrollbar).scrollToElement(investmentfund_value);

            driver.element().scrollToElement(saudimarket_value);

            if (driver.element().isElementDisplayed(investmentfund_value)) {
                investmentfund_holdings = driver.element().getText(investmentfund_value);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Fetching investmentfund_value", "Total Value is Fetched successfully " + saudimarket_holdings);
            } else {
                ReportManager.LogResult("micFail", "Fetching investmentfund_value", "Error Fetching total value ");
            }
        }
    }

    public void ASW_550_Check_info_below_asset_allocation_Bar_saudi_market() throws InterruptedException {


        verifyElement(Portfolio_Tab);;
        webClick(Portfolio_Tab);
        webClick(withDrawCash);
        Thread.sleep(5000);
        driver.element().clickAndHold(Scrollbar).scrollToElement(investmentfund_value);

        driver.element().scrollToElement(saudimarket_value);

        if (driver.element().isElementDisplayed(saudimarket_value)) {
            saudimarket_holdings = driver.element().getText(saudimarket_value);
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Fetching saudimarket_value", "Total Value is Fetched successfully " + saudimarket_holdings);
        } else {
            ReportManager.LogResult("micFail", "Fetching saudimarket_value", "Error Fetching total value ");
        }
    }

    //    }
    public void ASW_546_check_details_at_2nd_section() throws InterruptedException {

        {
            {
                verifyElement(Portfolio_Tab);;
                webClick(Portfolio_Tab);
                webClick(withDrawCash);
                Thread.sleep(5000);
                driver.element().clickAndHold(Scrollbar).scrollToElement(investmentfund_value);

                driver.element().scrollToElement(saudimarket_value);

                if (driver.element().isElementDisplayed(totalPortfoliosvalue)) {
                    Total_portfolio_value_text = driver.element().getText(totalPortfoliosvalue);
                    ReportManager.LogResult("micPass", "Fetching totalPortfoliosvalue", "Total Value is Fetched successfully " + Total_portfolio_value_text);
                } else {
                    ReportManager.LogResult("micFail", "Fetching totalPortfoliosvalue", "Error Fetching total value ");
                }

                if (driver.element().isElementDisplayed(buyingpower_value)) {
                    buying_power_text = driver.element().getText(buyingpower_value);
                    ReportManager.LogResult("micPass", "Fetching buyingpower_value", "Total Value is Fetched successfully " + buying_power_text);
                } else {
                    ReportManager.LogResult("micFail", "Fetching buyingpower_value", "Error Fetching total value ");
                }
                if (driver.element().isElementDisplayed(totalCash)) {
                    TotalCash = driver.element().getText(totalCash);
                    ReportManager.LogResult("micPass", "Fetching totalCash", "totalCash is Fetched successfully " + TotalCash);
                } else {
                    ReportManager.LogResult("micFail", "Fetching totalCash", "Error Fetching totalCash ");
                }
                if (driver.element().isElementDisplayed(blockedamount)) {
                    blocked_amount_txt = driver.element().getText(blockedamount);
                    ReportManager.LogResult("micPass", "Fetching blockedamount", "blockedamount is Fetched successfully " + buying_power_text);
                } else {
                    ReportManager.LogResult("micFail", "Fetching blockedamount", "Error Fetching blockedamount ");
                }


            }


        }
    }

    @Step("Click on Add to Watchlist button")
    public void clickOnAddToWatchlistButton(){
        verifyElement(addToWatchlistButton);;
        webClick(addToWatchlistButton);
       /* if(driver.element().isElementDisplayed(successMsg)){
            BaseTest.executionStatus ="Success";
            ReportManager.LogResult("micPass", "Click on Add to Watchlist button", "added Sucessfully");

        }*/
    }

    @Step("Click on Watchlist Side Bar button")
    public void clickOnWatchlistSideBarButton(){
        verifyElement(watchListSideBarButton);;
        webClick(watchListSideBarButton);

    }

    @Step("Click on Edit Watchlist button")
    public void clickOnEditWatchlistButton(){
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(8));//        verifyElement(editWatchList);;
        webClick(editWatchList);
        ReportManager.LogResult("micPass", "Click on Edit Watchlist ", " Clicked Sucessfully");


    }

    @Step("Verify select unselect all stocks in watchlist")
    public void verifySelectAndUnselectAllStocksInWatchlist(){
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        verifyElement(selectAllWatchList);;
        webClick(selectAllWatchList);
        ReportManager.LogResult("micPass", "Click on Select All Watchlist ", " Clicked Sucessfully");

        List<WebElement> allCheckBoxes=driver.getDriver().findElements(stockCheckBoxes);
if(allCheckBoxes.size()>1){
    BaseTest.executionStatus ="Success";
    ReportManager.LogResult("micPass", "Verify select unselect all stocks in watchlist", "verify Sucessfully");

}else{
    ReportManager.LogResult("micFail", "Verify select unselect all stocks in watchlist", "not verify Sucessfully");

}


    }

    @Step("Click on Liquidate Portfolio menu")
    public void clickOnLiquidatePortfolioMenu(){

//        verifyElement(liquidatePortfolioTab);;
                webClick(liquidatePortfolioTab);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Verify Liquidate Profile Page", "verify Sucessfully");



    }

    @Step("Verify Liquidate Portfolio menu is grey in color")
    public void verifyLiquidatePortfolioMenuIsGreyInColor(){

        verifyElement(liquidatePortfolioTab);;
      String color=  driver.getDriver().findElement(liquidatePortfolioTab).getCssValue("background-color");
        System.out.println(color);
      BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Verify Liquidate Profile Page", "verify Sucessfully");



    }
    @Step("Verify Liquidate Profile Page")
    public void verifyLiquidateProfilePage(){
        try {
            if (driver.getDriver().findElement(liquidatePortfolio).isDisplayed()) {
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Verify Liquidate Profile Page", "verify Sucessfully");

            } else {
                ReportManager.LogResult("micFail", "Verify Liquidate Profile Page", "not verify Sucessfully");

            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Verify Liquidate Profile Page", "not verify Sucessfully");

        }

    }

    @Step("Verify Confirmation Messages Liquidate Profile Page")
    public void verifyConfirmationMessagesLiquidateProfilePage(){
        try {

            if (driver.getDriver().findElement(confirmationMessages).isDisplayed()) {
                if (driver.getDriver().findElement(confirmationMessagesNo).isDisplayed()) {
                    if (driver.getDriver().findElement(confirmationMessagesYes).isDisplayed()) {

                        BaseTest.executionStatus = "Success";
                        ReportManager.LogResult("micPass", "Verify Confirmation Messages Liquidate Profile Page", "verify Sucessfully");

                    }
                    else {
                        ReportManager.LogResult("micFail", "Verify Confirmation Messages Liquidate Profile Page", "not verify Sucessfully");

                    }
                }
                else {
                    ReportManager.LogResult("micFail", "Verify Confirmation Messages Liquidate Profile Page", "not verify Sucessfully");

                }
            }else {
                ReportManager.LogResult("micFail", "Verify Confirmation Messages Liquidate Profile Page", "not verify Sucessfully");

            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Verify Confirmation Messages Liquidate Profile Page", "not verify Sucessfully");

        }

    }

    @Step("Click on Yes Liquidate Portfolio menu")
    public void clickOnYesLiquidatePortfolio(){

        verifyElement(confirmationMessagesYes);;
        webClick(confirmationMessagesYes);
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Click on Yes Liquidate Portfolio menu", "verify Sucessfully");



    }


    @Step("Verify Success Messages Liquidate Profile Page")
    public void verifySuccessMessagesLiquidateProfilePage(){
        try {

            if (driver.getDriver().findElement(SuccessMessageLiquidity).isDisplayed()) {
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Verify Success Messages Liquidate Profile Page", "verify Sucessfully");

               /* if (driver.getDriver().findElement(secondSuccessMessageLiquidity).isDisplayed()) {
                        BaseTest.executionStatus = "Success";
                        ReportManager.LogResult("micPass", "Verify Success Messages Liquidate Profile Page", "verify Sucessfully");

                    }
                    else {
                        ReportManager.LogResult("micFail", "Verify Success Messages Liquidate Profile Page", "not verify Sucessfully");

                    }*/
                }
                else {
                    ReportManager.LogResult("micFail", "Verify Success Messages Liquidate Profile Page", "not verify Sucessfully");

                }

        }catch (Exception e){
            ReportManager.LogResult("micFail", "Verify Success Messages Liquidate Profile Page", "not verify Sucessfully");

        }

    }




    @Step("Click on No Liquidate Portfolio menu")
    public void clickOnNoLiquidatePortfolio(){
//        verifyElement(confirmationMessagesNo);;
        webClick(confirmationMessagesNo);
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Click on No Liquidate Portfolio menu", "click Sucessfully");
    }

    @Step("Click on first market price")
    public void clickOnFirstMarketPrice(){
        verifyElement(firstMarketPrice);;
        webClick(firstMarketPrice);
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Click on First Market price", "click Sucessfully");
    }

    private void sleep(long millis){
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Step("Select Limit price")
    public void selectLimitPrice(){
        sleep(5000);
        verifyElement(selectLimitPrice);;


        webClick(selectLimitPrice);
        if(driver.getDriver().findElement(selectedLimitPrice).isDisplayed()){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Select Limit price", "click Sucessfully");
        }

    }



    @Step("Verify Update Quantity")
    public void verifyUpdateQuantity(String quantity){
        verifyElement(inp_quantity);;
        driver.element().type(inp_quantity,quantity);
        if(driver.element().getText(inp_quantity).equalsIgnoreCase(quantity)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify Update Quantity", "click Sucessfully");
        }

    }


    @Step("verify Stocks Select Deselect")
    public void verifyStocksSelectDeselect() {
        sleep(5000);
        verifyElement(firstCheckbox);;
        if (driver.getDriver().findElement(firstCheckbox).getAttribute("data-state").equalsIgnoreCase("unchecked")) {
            webClick(firstCheckbox);
            if (driver.getDriver().findElement(firstCheckbox).getAttribute( "data-state").equalsIgnoreCase("checked")) {
                webClick(firstCheckbox);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "verify Stocks Select Deselect", "click Sucessfully");
            }
        } else {
            webClick(firstCheckbox);
            if (driver.getDriver().findElement(firstCheckbox).getAttribute( "data-state").equalsIgnoreCase("unchecked")) {
                webClick(firstCheckbox);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "verify Stocks Select Deselect", "click Sucessfully");
            }
        }
    }

    @Step("Click on first Stock")
    public void clickOnFirstStock(){
        sleep(5000);
        verifyElement(firstCheckbox);;
        webClick(firstCheckbox);
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Click on first Stock", "click Sucessfully");
    }



    @Step("Click on Yes after No")
    public void clickOnYesAfterNo(){
        verifyElement(yesButtonAfterNo);;
        webClick(yesButtonAfterNo);
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Click on First Market price", "click Sucessfully");
    }
    @Step("Click on Cancel and verify portfolio page")
    public void clickOnCancelAndVerifyPortfolioPage(){
        verifyElement(btn_cancelLiquidity);;
        webClick(btn_cancelLiquidity);
        if(driver.getDriver().findElement(liquidatePortfolio).isDisplayed()){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Click on Cancel and verify portfolio page", "click Sucessfully");
        }else{
            ReportManager.LogResult("micFail", "Click on Cancel and verify portfolio page Failed", "Error click Sucessfully");
        }

    }



    @Step("verify warning message on clicking yes after no")
    public void verifyWarningMessageOnClickingYesAfterNo(){
        verifyElement(firstMessageOnNo);;
        if(driver.getDriver().findElement(firstMessageOnNo).isDisplayed()){
            if(driver.getDriver().findElement(secondMessageOnNo).isDisplayed()){
                if(driver.getDriver().findElement(btn_yesLiquidity).isDisplayed()){
                if(driver.getDriver().findElement(btn_cancelLiquidity).isDisplayed()){
                    BaseTest.executionStatus = "Success";
                    ReportManager.LogResult("micPass", "verify error message on clicking yes after no", "verify Sucessfully");
                }else{
                    ReportManager.LogResult("micFail", "verify error message on clicking yes after no", "not verify Sucessfully");

                }

                }else{
                    ReportManager.LogResult("micFail", "verify error message on clicking yes after no", "not verify Sucessfully");

                }

            }else{
                ReportManager.LogResult("micFail", "verify error message on clicking yes after no", "not verify Sucessfully");

            }
        }else{
            ReportManager.LogResult("micFail", "verify error message on clicking yes after no", "not verify Sucessfully");

        }

    }

    @Step("Click on Yes on confirm")
    public void clickOnYesOnConfirm(){
        driver.getDriver().findElement(btn_yesLiquidity).click();
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Click on Yes on confirm", "click Sucessfully");
    }

    @Step("verify Success message on Yes after No")
    public void verifySuccessMessageOnYesAfterNo() {
        verifyElement(btn_Confirm);;
        webClick(btn_Confirm);
       sleep(5000);
        verifyElement(successMessageOnConfirmYesAfterNo);;
        if (driver.getDriver().findElement(successMessageOnConfirmYesAfterNo).isDisplayed()) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "verify Success message on Yes after No", "verify Sucessfully");

        } else {
            ReportManager.LogResult("micFail", "verify Success message on Yes after No", "not verify Sucessfully");

        }

    }

    @Step("Verify IPO Service")
    public void verifyIPOServicesDisplayed(){

        verifyElement(IPOServicesPortfolioTab);;
        if(driver.getDriver().findElement(IPOServicesPortfolioTab).isDisplayed()){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify IPO Service", "verify Sucessfully");
        }else{
            ReportManager.LogResult("micFail", "Verify IPO Service", "not verify Sucessfully");

        }
    }

    @Step("Click on IPO Service")
    public void clickOnIPOServices(){

        verifyElement(IPOServicesPortfolioTab);;
        if(driver.getDriver().findElement(IPOServicesPortfolioTab).isDisplayed()){
            webClick(IPOServicesPortfolioTab);
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Click IPO Service", "verify Sucessfully");
        }else{
            ReportManager.LogResult("micFail", "Click IPO Service", "not verify Sucessfully");

        }
    }

    public void navigateAndVerifyCardAndAccountsDetailsPage(){
        webClick(cashDetailsButton);
        webClick(btn_accountAndCards);
        webClick(btn_editAccounts);
validateElement(btn_editNickName,"Edit Nickname");
validateElement(btn_deleteAccount,"delete account");
    }

    public void verifyUpdateNickname(){

        webClick(btn_editNickName);

        ( (JavascriptExecutor)driver.getDriver()).executeScript("arguments[0].value = arguments[1];",inp_nickname
                ,"@UpdatedNickname");
        validateElement(specialCharInNicknameErrorMsz,"Error message on enter special char in nickname");

        ( (JavascriptExecutor)driver.getDriver()).executeScript("arguments[0].value = arguments[1];",inp_nickname
                ,"UpdatedNickname");
        webClick(btn_update);
    }

    public void verifyDeleteConfirmationMessage(){
        webClick(btn_editAccounts);

        webClick(btn_deleteAccount);

        validateElement(deleteAccountConfirmMsz,"Delete Account Confirm Message");
    }



}
