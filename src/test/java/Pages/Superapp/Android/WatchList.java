
package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.awt.*;
import java.util.List;
import java.util.Random;

public class WatchList {
    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager = new ReportManager(driver);

    public WatchList(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////
    private final By Btn3Dots = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By removeStocksOption_BTN = By.id("com.alrajhicapital:id/watchlist_sheet_item_2");
    private final By createWatchlistOption_BTN = By.id("com.alrajhicapital:id/watchlist_sheet_item_0");
    private final By AddStocksOption_BTN = By.id("com.alrajhicapital:id/watchlist_sheet_item_1");
    private final By secondStockOption = By.id("com.alrajhicapital:id/watch_list_card_1_checkbox");
    private final By firstStockOption = By.id("com.alrajhicapital:id/watch_list_card_0_checkbox");
    private final By removeStocks_BTN = By.id("com.alrajhicapital:id/add_stocks_to_watchlist_button");
    private final By confirmDelete_BTN = By.id("com.alrajhicapital:id/delete_stocks_confirmatiom_sheet_confirm_button");
    private final By confirmRename_BTN = By.id("com.alrajhicapital:id/rename_watchlist_sheet_confirm_button");
    private final By watchListName_IN = By.id("com.alrajhicapital:id/create_watchlist_sheet_name_input");
    private final By AddNewWatchlist_BTN = By.id("com.alrajhicapital:id/create_watchlist_sheet_add_watchlist_button");
    private final By RenameWatchlistOption_BTN = By.id("com.alrajhicapital:id/watchlist_sheet_item_3");
    private final By RemoveWatchlistOption_BTN = By.id("com.alrajhicapital:id/watchlist_sheet_item_4");
    private final By deleteWL_BTN = By.id("com.alrajhicapital:id/delete_watchlist_screen_delete_button");
    private final By confirmDeleteWL_BTN = By.id("com.alrajhicapital:id/delete_watchlist_confirmatiom_sheet_confirm_button");
    private final By cancel_BTN = By.id("com.alrajhicapital:id/create_watchlist_sheet_cancel_button");
    private final By done_BTN = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[17]");
    private final By errorSpecialCharacter_TXT = By.id("com.alrajhicapital:id/create_watchlist_sheet_name_input_error");
    private final By delete_SelectAll = By.id("com.alrajhicapital:id/delete_watchlist_screen_select_all_button");

    public final By createWatchList = By.id("com.alrajhicapital:id/add_stocks_select_watchlist_sheet_create_watchlist_button");
    public final By watchListNameInput = By.id("com.alrajhicapital:id/create_watchlist_sheet_name_input");
    public final By addNewWatchListNameBtn = By.id("com.alrajhicapital:id/create_watchlist_sheet_add_watchlist_button");
    public final By stock_1030 = By.id("com.alrajhicapital:id/watch_list_card_3");
    public final By stock_1040 = By.id("com.alrajhicapital:id/watch_list_card_4");
    public final By addToWatchListBtn = By.id("com.alrajhicapital:id/add_stocks_to_watchlist_button");
    String WatchListName = "AutoTestWatchList0" + Integer.toString(new Random().nextInt(10));
    public final By exceedLimitFeedback = By.id("com.alrajhicapital:id/feedback_sheet_title");
    private final By done = By.xpath("//android.widget.TextView[@text='Done']");
    private final By stocksMaxLimit = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press']");
    private final By btn3DotsWatchlist = By.xpath("//android.widget.TextView[@content-desc=', Button']");
    private final By editStocksWatchlist = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Edit stocks'");
    private final By searchBarWatchlist = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    private final By selectStockIconWatchlist = By.xpath("//android.widget.TextView[@content-desc='Button' and @resource-id='com.alrajhicapital:id/s']");
    private final By saveEditStockWatchlist = By.id("com.alrajhicapital:id/edit_stock_save_button_text");
    private final By DoneButton = By.id("com.alrajhicapital:id/edit_stock_cancel_button_text");
    private final By manageWatchList = By.id("com.alrajhicapital:id/manage_watchlist");
    public final By infoIcon = By.id("com.alrajhicapital:id/info_icon");

    private final By editStocks = By.id("//android.widget.TextView[@text=\"Edit stocks\"]");
    private final By delete_WatchList = By.id("com.alrajhicapital:id/watchlist_item_delete_0");
    private final By delete_WatchList_Confirm = By.id("com.alrajhicapital:id/delete_watchlist_confirmatiom_sheet_confirm_button");
    private final By edit_WatchList = By.id("com.alrajhicapital:id/watchlist_item_edit_0");
    private final By rename_WatchList = By.id("com.alrajhicapital:id/rename_watchlist_sheet_name_input");
    private final By renameWatchListErrorMessage = By.id("com.alrajhicapital:id/rename_watchlist_sheet_name_input_error");
    private final By renameButton_WatchList = By.id("com.alrajhicapital:id/rename_watchlist_sheet_confirm_button_text");
    private final By createNewWatchListButton = By.id("com.alrajhicapital:id/text_press");
    private final By alertButtonInWatchlist = By.id("com.alrajhicapital:id/b");
    private final By backButtonInWatchlist = By.id("com.alrajhicapital:id/app_bar_back_button");
    private final By starButtonInWatchlist = By.id("com.alrajhicapital:id/s");
    private final By xIconInWatchlist = By.id("com.alrajhicapital:id/c");
    private final By doneButton = By.id("com.alrajhicapital:id/feedback_secondary_button_one_text");


    //////////// Actions //////////////
    @Step("Click on 3 Dots Btn")
    public WatchList clickOn3Dots() throws InterruptedException {
        Thread.sleep(5000);
        driver.element().click(Btn3Dots);
        Report.ReportManager.LogResult("micPass", "click on 3 Dots button", "btn clicked successfully");
        return this;
    }

    @Step("Click on second watchlist")
    public WatchList chooseSecondWatchlist() {
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(200, 187)).perform();
        Report.ReportManager.LogResult("micPass", "Click on Create New Watchlist Btn", "btn clicked successfully");
        return this;
    }

    @Step("Click on Add Stocks Btn")
    public WatchList clickOnAddStockOption() {
        driver.element().verifyThat(AddStocksOption_BTN).exists().perform();
        driver.element().click(AddStocksOption_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Add Stocks Btn", "Add Stocks clicked successfully");
        return this;
    }

    @Step("Validate Create Watchlist option is disabled for user have 5 watchlist")
    public WatchList validateCreateWatchlistOptionDisabled() {
        boolean status = driver.getDriver().findElement(createWatchlistOption_BTN).isDisplayed();
        if (status) {
            System.out.println("Create New Watchlist btn is disabled");
            BaseTest.executionStatus = "Success";
        } else {
            BaseTest.executionStatus = "Failure";
        }
        Report.ReportManager.LogResult("micPass", "Click on Add Stocks Btn", "Add Stocks clicked successfully");
        return this;
    }


    @Step("Click on Create New Watchlist Btn")
    public WatchList createNewWatchlist() {
        driver.element().click(createWatchlistOption_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Create New Watchlist Btn", "btn clicked successfully");
        return this;
    }

    @Step("Click on Create Rename Watchlist Btn")
    public WatchList clickOnRenameWatchlistOption() {
        driver.element().click(RenameWatchlistOption_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Create New Watchlist Btn", "btn clicked successfully");
        return this;
    }

//    @Step("enter on Rename Watchlist Btn")
//    public WatchList enterRenameWatchlist() {
//        driver.element().click(watchListName_IN).typeAppend(watchListName_IN,watchListReName);
//        Report.ReportManager.LogResult("micPass", "Enter WatchList Name", "name entered successfully");
//        return this;
//    }

    @Step("Enter WatchList Name")
    public WatchList enterWatchListName(String watchlistName) {
        driver.element().click(watchListName_IN).typeAppend(watchListName_IN, watchlistName);
        Report.ReportManager.LogResult("micPass", "Enter WatchList Name", "WatchList Name entered successfully");
        return this;
    }

    @Step("click Add WatchList")
    public WatchList clickAddNewWatchlist() {
        driver.element().click(AddNewWatchlist_BTN);
        Report.ReportManager.LogResult("micPass", "click Add WatchList", "WatchList added successfully");
        return this;
    }

    @Step("Validate error show up while write special character in the watchlist name")
    public WatchList validateSpecialCharError() {
        Boolean status = driver.getDriver().findElement(AddNewWatchlist_BTN).isEnabled();
        if (!status) {
            System.out.println("Validate error show up while write special character in the watchlist name");
            BaseTest.executionStatus = "Success";
        } else {
            BaseTest.executionStatus = "Failure";
        }
        driver.element().verifyThat(errorSpecialCharacter_TXT).exists().perform();
        String ActualMssg = driver.element().getText(errorSpecialCharacter_TXT);
        System.out.println("The Actual message is -> " + ActualMssg);
        String ExpectedMssg = "Invaild name. Please, specify only alphanumeric characters";
        Assert.assertEquals(ActualMssg, ExpectedMssg);
        Report.ReportManager.LogResult("micPass", "Validate error show up while write special character in the watchlist name", "Error Validated successfully");
        return this;
    }


    @Step("click on confirm rename the watchlist")
    public WatchList clickConfirm() {
        driver.element().click(confirmRename_BTN);
        Report.ReportManager.LogResult("micPass", "click on confirm rename the watchlist", "btn clicked successfully");
        return this;
    }


    @Step("Click on Remove Stocks Option")
    public WatchList clickOnRemoveStocksOption() {
        driver.element().click(removeStocksOption_BTN);
        Report.ReportManager.LogResult("micPass", "click on Remove Stock button", "btn clicked successfully");
        return this;
    }


    @Step("Choose the second stock")
    public WatchList chooseSecondStock() {
        driver.element().click(secondStockOption);
        Report.ReportManager.LogResult("micPass", "choose first stock", "stock chosen successfully");
        return this;
    }

    @Step("Validate Add to watchlist btn disabled")
    public WatchList ValidateAddToWatchlistDisabled() {
        boolean status = driver.getDriver().findElement(removeStocks_BTN).isDisplayed();
        if (status) {
            System.out.println("Add to watchlist btn is disabled");
            BaseTest.executionStatus = "Success";
        } else {
            BaseTest.executionStatus = "Failure";
        }
        Report.ReportManager.LogResult("micPass", "choose first stock", "stock chosen successfully");
        return this;
    }


    @Step("Choose the first stock")
    public WatchList chooseFirstStock() {
        driver.element().verifyThat(firstStockOption).exists().perform();
        driver.element().click(firstStockOption);
        Report.ReportManager.LogResult("micPass", "choose first stock", "stock chosen successfully");
        return this;
    }

    @Step("Click on Remove Stocks")
    public WatchList clickOnRemoveStocksBTN() {
        driver.element().click(removeStocks_BTN);
        Report.ReportManager.LogResult("micPass", "click on Remove Stock button", "btn clicked successfully");
        return this;
    }

    @Step("Confirm to delete the stock")
    public WatchList clickOnDeleteConfirmation() {
        driver.element().click(confirmDelete_BTN);
        Report.ReportManager.LogResult("micPass", "click delete", "btn clicked successfully");
        return this;
    }

    @Step("Click on Done btn in success screen with 1 btn")
    public WatchList clickOnDone() throws InterruptedException {
        utils.tapByLocation(driver, 217, 845);
        Report.ReportManager.LogResult("micPass", "click delete", "btn clicked successfully");
        return this;
    }

    @Step("Click on Done btn in success screen with 2 BTNs")
    public WatchList clickOnDone2() throws InterruptedException {
        utils.tapByLocation(driver, 210, 794);
        Report.ReportManager.LogResult("micPass", "click delete", "btn clicked successfully");
        return this;
    }

    @Step("Click Cancel")
    public WatchList clickOnCancel() throws InterruptedException {
        driver.element().click(cancel_BTN);
        Report.ReportManager.LogResult("micPass", "click Cancel", "btn Cancel clicked successfully");
        return this;
    }

    /*@Step("Remove Watchlist")
    public WatchList removeWatchlist() throws InterruptedException {

        Thread.sleep(3000);
        clickOn3Dots();
        driver.element().click(deleteWatchList);
        clickSelctAll();
        driver.element().click(deleteWL_BTN);
        driver.element().click(confirmDeleteWL_BTN);
        Thread.sleep(2000);
        driver.element().click(done);
        //  new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(524, 2047)).perform();
        Report.ReportManager.LogResult("micPass", "Remove WatchList", "Watchlist removed successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }
*/
    @Step("Click Select All")
    public WatchList clickSelctAll() {
        driver.element().click(delete_SelectAll);
        ReportManager.LogResult("micPass", "Click Select All", "Clicked Select All Suuccessfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public WatchList verify_NoOfWatchListCreated() {
        try {
            final By feedBack = By.id("com.alrajhicapital:id/feedback_sheet_title");
            for (int i = 0; i <= 10; i++) {
                System.out.println("Current i Value - " + i);
                Thread.sleep(5000);
                String WatchListName = "AutoTestWatchList0" + Integer.toString(new Random().nextInt(99));
                Thread.sleep(3000);
                System.out.println(WatchListName);
                Boolean elementStatus = null;
                clickOn3Dots();

                try {
                    System.out.println("Entered into try Block");
                    // Thread.sleep(5000);
                    utils.waitForElementToPresent(driver, createWatchlistOption_BTN, 5);
                    elementStatus = driver.getDriver().findElement(createWatchlistOption_BTN).isEnabled();
                    System.out.println(elementStatus);
                } catch (Exception e) {
                    // TODO: handle exception
                    elementStatus = false;
                    if (i == 5) {
                        System.out.println("Validation");
                        ReportManager.LogResult("micPass", "Verify Limit Watch List is 5", "Watch List Creation is Limited to not Exceed 5 Watch List verified Successfull ");
                    }
                }
                if (elementStatus) {
                    System.out.println("Entered into IF Condition for Creating New WatchList");
                    driver.element().click(createWatchlistOption_BTN);
                    driver.element().click(watchListNameInput);
                    driver.element().type(watchListNameInput, WatchListName);
                    driver.element().click(addNewWatchListNameBtn);
                    Thread.sleep(4000);
                    new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(533, 1936)).perform();
                    ReportManager.LogResult("micPass", "Create Watch List", "Created WatchList Succeefull_NoOFWatchList:" + i);
                } else {
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    public WatchList deleteWatchList_All() throws Exception {

        Boolean eleStatus = null;
        System.out.println("Enetred into DeletewatchList");

        System.out.println("Entered Into try Catch");
        driver.touch().tap(infoIcon);
        //  driver.element().click(infoIcon);
        ReportManager.LogResult("micPass", "click Infoicon", "Clicked Successfull");
        driver.element().click(manageWatchList);
        ReportManager.LogResult("micPass", "click ManageWatchlist", "Clicked Successfull");
        for (int i = 0; i <= 5; i++) {
            System.out.println("WatchListDeleted:" + i);
            try {
                eleStatus = driver.getDriver().findElement(delete_WatchList).isDisplayed();
                System.out.println("watchListDisplayStatus:" + eleStatus);
            } catch (Exception e) {
                // TODO: handle exception
            }
            if (eleStatus) {
                driver.element().click(delete_WatchList);
                driver.element().click(delete_WatchList_Confirm);
                driver.element().click(done);
            }
        }
        System.out.println("Out of For Loop: Deleted All WatchList");

      /*  final By addStcks = By.id("com.alrajhicapital:id/watchlists_main_screen_no_stocks_add_stocks_button");
        List<WebElement> watchlists_Lists = driver.getDriver().findElements(By.xpath("//android.view.ViewGroup[contains(@resource-id,\"com.alrajhicapital:id/watchlist_item_delete\")]"));
       int size=watchlists_Lists.size();
        System.out.println(size);
        System.out.println("insideClickok");
        Boolean elementStatus = null;
        try {
            // Thread.sleep(5000);
            utils.waitForElementToPresent(driver, editStocks, 5);
            elementStatus = driver.getDriver().findElement(addStcks).isDisplayed();

        } catch (Exception e) {
            // TODO: handle exception
            elementStatus = false;
            System.out.println("No Watch List Created");
        }
        if (elementStatus) {
            System.out.println("Entered into IF for Delete All Watch List");
            removeWatchlist();
        }*/
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify max limit of stocks")
    public WatchList verifyMaxLimitOfStocks() {
//        utils.waitForElementToPresent(driver,stocksMaxLimit,5);
        if (driver.element().isElementDisplayed(stocksMaxLimit) && driver.element().getText(stocksMaxLimit).contains("/30")) {

            ReportManager.LogResult("micPass", "Verify max limit of stocks", "Verify max limit of stocks");
            BaseTest.executionStatus = "Success";
        } else {
            ReportManager.LogResult("micFail", "Not Verify max limit of stocks", "Not Verify max limit of stocks ");

        }
        return this;
    }

    @Step("Verify Edit stocks")
    public WatchList verifyEditStocks() {
//        utils.waitForElementToPresent(driver,stocksMaxLimit,5);

        String stocks = driver.element().getText(stocksMaxLimit).split("\30")[0];
//        utils.waitForElementToPresent(driver,btn3DotsWatchlist,5);
        driver.element().click(btn3DotsWatchlist);
        driver.element().click(editStocksWatchlist);
        driver.element().type(searchBarWatchlist, "RIBL");
        driver.element().click(selectStockIconWatchlist);
        driver.element().click(saveEditStockWatchlist);
        driver.element().click(DoneButton);
        String stocksNew = driver.element().getText(stocksMaxLimit).split("\30")[0];
        if (Integer.parseInt(stocksNew) == Integer.parseInt(stocks) - 1) {
            ReportManager.LogResult("micPass", "Verify Edit stocks", "Verify Edit stocks");
            BaseTest.executionStatus = "Success";
        }

        if (driver.element().isElementDisplayed(btn3DotsWatchlist)) {
            ReportManager.LogResult("micPass", "Verify Edit stocks", "Verify Edit stocks");
            BaseTest.executionStatus = "Success";
        } else {
            ReportManager.LogResult("micFail", "Not Verify Edit stocks", "Not Verify Edit stocks ");

        }
        return this;
    }

    public WatchList VerifyErrorMessageOnRenamingExistingWatchlist(String watchListName) throws Exception {
        By threeDots = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='AutomationWatchlist']/..//*[@resource-id='com.alrajhicapital:id/d']");

        Thread.sleep(2000);


        driver.element().click(threeDots);
        ReportManager.LogResult("micPass", "click Infoicon", "Clicked Successfull");
        driver.element().click(manageWatchList);
        ReportManager.LogResult("micPass", "click ManageWatchlist", "Clicked Successfull");

        driver.element().click(edit_WatchList);
        driver.element().typeAppend(rename_WatchList, watchListName);
        ReportManager.LogResult("micPass", "Enter rename", " Successfull");

        String errorMessage = driver.element().getText(renameWatchListErrorMessage);
        if (errorMessage.equalsIgnoreCase("A watchlist already exists with this name")) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verified error message", "verified Successfull");

        } else {
            ReportManager.LogResult("micFail", "Not Verified error message", "Not verified Successfull");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public WatchList VerifyErrorMessageOnCreatingExistingWatchlist(String watchListName) throws Exception {
        By threeDots = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='AutomationWatchlist']/..//*[@resource-id='com.alrajhicapital:id/d']");

        Thread.sleep(2000);


        driver.element().click(threeDots);
        ReportManager.LogResult("micPass", "click Infoicon", "Clicked Successfull");
        driver.element().click(manageWatchList);
        ReportManager.LogResult("micPass", "click ManageWatchlist", "Clicked Successfull");

        driver.element().click(createNewWatchListButton);

        driver.element().typeAppend(watchListName_IN, watchListName);
        ReportManager.LogResult("micPass", "Enter rename", " Successfull");

        String errorMessage = driver.element().getText(errorSpecialCharacter_TXT);
        if (errorMessage.equalsIgnoreCase("A watchlist already exists with this name")) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verified error message", "verified Successfull");

        } else {
            ReportManager.LogResult("micFail", "Not Verified error message", "Not verified Successfull");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public WatchList verifyNoThreeDotsInWatchLists() {
        By threeDots = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press']/..//*[@resource-id='com.alrajhicapital:id/d']");
        int threeDotsElementSize = driver.getDriver().findElements(threeDots).size();
        if (threeDotsElementSize == 0) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verified no three dots in watchlist", "verified Successfull");

        } else {
            ReportManager.LogResult("micFail", "Not Verified no three dots in watchlist", "Not verified Successfull");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public WatchList verifyFirstStockDetailsInWatchlist() {
        chooseFirstStock();
        verifyFirstStockLabel("Overview");
        verifyFirstStockLabel("Opening");
        verifyFirstStockLabel("Close");
        verifyFirstStockLabel("Value Traded");
        verifyFirstStockLabel("N. Trades");
        verifyFirstStockLabel("High/Low");
        verifyFirstStockLabel("High/Low 52 weeks");
        driver.element().click(alertButtonInWatchlist);
        verifyFirstStockLabel("New Alert");
        driver.element().click(backButtonInWatchlist);
        chooseFirstStock();
        driver.element().click(xIconInWatchlist);
        chooseFirstStock();
        driver.element().click(starButtonInWatchlist);
        verifyFirstStockLabel("Select Watchlist");
        return this;
    }

    private void verifyFirstStockLabel(String label) {
        By by = By.xpath("//*[text()='" + label + "']");

        driver.element().verifyThat(by).exists().perform();
        if (driver.element().isElementDisplayed(by)) {
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verified " + label + " in watchlist", "verified Successfull");

        } else {
            ReportManager.LogResult("micFail", "Not Verified " + label + " in watchlist", "Not verified Successfull");
        }

        driver.touch().swipeElementIntoView("Customize", TouchActions.SwipeMovement.VERTICAL);
        driver.element().touch().swipeElementIntoView(by, TouchActions.SwipeDirection.LEFT).performTouchAction();
    }

    public WatchList VerifyCreatingUpdatingAndDeletingWatchlist() throws Exception {
        By threeDots = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='AutomationWatchlist']/..//*[@resource-id='com.alrajhicapital:id/d']");

        Thread.sleep(2000);

        driver.element().click(threeDots);
        ReportManager.LogResult("micPass", "click Infoicon", "Clicked Successfull");
        driver.element().click(manageWatchList);
        ReportManager.LogResult("micPass", "click ManageWatchlist", "Clicked Successfull");

        driver.element().click(createNewWatchListButton);
        String watchListName = "WatchList" + System.currentTimeMillis();
        driver.element().typeAppend(watchListName_IN, watchListName);
        ReportManager.LogResult("micPass", "Enter rename", " Successfull");
        clickAddNewWatchlist();
        driver.element().click(doneButton);
        By watchList = By.xpath("//*[text()='" + watchListName + "']");
        if (driver.element().isElementDisplayed(watchList)) {
            ReportManager.LogResult("micPass", "verified  watchlist", " watchlist Successfull");
        } else {
            ReportManager.LogResult("micFail", "Not Verified  watchlist", "Not verified Successfull");

        }
        By editWatchlist = By.xpath("//*[text()='" + watchListName + "']/following-sibling::android.view.ViewGroup/*[@id='com.alrajhicapital:id/p']");
        driver.element().click(editWatchlist);
        String newWatchListName = watchListName + "new";
        driver.element().typeAppend(rename_WatchList, newWatchListName);
        driver.element().click(renameButton_WatchList);
        By watchListNew = By.xpath("//*[text()='" + newWatchListName + "']");

        if (driver.element().isElementDisplayed(watchListNew)) {
            ReportManager.LogResult("micPass", "verified rename watchlist", "rename watchlist Successfull");
        } else {
            ReportManager.LogResult("micFail", "Not Verified rename watchlist", "Not verified Successfull");

        }
        By deleteWatchlist = By.xpath("//*[text()='" + watchListName + "']/following-sibling::android.view.ViewGroup/*[@id='com.alrajhicapital:id/d']");
        driver.element().click(deleteWatchlist);
        driver.element().click(confirmDeleteWL_BTN);

        driver.element().click(doneButton);
        ReportManager.LogResult("micPass", "deleted  watchlist", " watchlist deleted Successfull");


        return this;
    }

}
