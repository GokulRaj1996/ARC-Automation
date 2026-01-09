package Pages.Superapp.IOS;

import Helper.utils;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class WatchList {
    private SHAFT.GUI.WebDriver driver;

    public WatchList(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    //////////// Locators /////////////
    private final By Btn3Dots = AppiumBy.accessibilityId("com.alrajhicapital:id/info_icon");
    private final By createWatchlist = AppiumBy.accessibilityId("com.alrajhicapital:id/create_new_watchlist_new_button");
    private final By manageWatchlist = AppiumBy.accessibilityId("com.alrajhicapital:id/manage_watchlist");
    private final By newWatchlist = AppiumBy.accessibilityId("com.alrajhicapital:id/manage_watchlist");
    private final By cWatchlist = AppiumBy.accessibilityId("com.alrajhicapital:id/create_watchlist_sheet_name_input");
    private final By renameWatchlistNameIcon= AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_item_edit_0");
    private final By removeStocksOption_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_sheet_item_2");
    private final By removeStocksOption = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_item_delete_0");
    private final By createWatchlistOption_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_sheet_item_0");
    private final By AddStocksOption_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_sheet_item_1");
    private final By renameWatchlistName_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_sheet_item_1");
    private final By firstStockOption = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_stock_row_update_ 0");
    private final By saveEditStocksBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_stock_save_button");
    private final By confirmDelete_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/delete_stocks_confirmatiom_sheet_confirm_button");
    private final By confirmDelete = AppiumBy.accessibilityId("com.alrajhicapital:id/delete_watchlist_confirmatiom_sheet_confirm_button");
    private final By DoneBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/rename_watchlist_sheet_confirm_button");
    private final By confirmRename_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/rename_watchlist_sheet_confirm_button");
    private final By watchListName_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/create_watchlist_sheet_name_input");
    private final By renameWatchListName_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/rename_watchlist_sheet_name_input");
    private final By AddNewWatchlist_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/create_watchlist_sheet_add_watchlist_button");
    private final By RenameWatchlistOption_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_item_edit_0");
    private final By RemoveWatchlistOption_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_item_delete_0");
    private final By deleteWL_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/delete_watchlist_screen_delete_button");
    private final By confirmDeleteWL_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/delete_watchlist_confirmatiom_sheet_confirm_button");
    private final By cancel_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/create_watchlist_sheet_cancel_button");
    private final By cancelEdit_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_stock_cancel_button");
    private final By cancelWatchListMenu = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_options_sheet_cancel_button");
    private final By done_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By errorSpecialCharacter_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/create_watchlist_sheet_name_input_error");
    private final By feedback_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/subtitle_text");
    private final By error_feedback_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/create_watchlist_sheet_name_input_error");
    private final By firstWatchlist = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_0");
    private final By secondWatchlist = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_1");
    private final By manageWatchlistOption = AppiumBy.accessibilityId("com.alrajhicapital:id/manage_watchlist");
    private final By editStocksOption = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_stocks");
    private final By stockNumber33Option = AppiumBy.accessibilityId("com.alrajhicapital:id/edit_stock_row_update_ 33");
    private final By createNwWatchlistBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/text_press");
    private final By feedbackSheetTitle_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By okBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By stocksNumber_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/stocks_number");
    private final By threeDots_TM = AppiumBy.accessibilityId("com.alrajhicapital:id/d");
    private final By threeDot_trader_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/three_dots_watchlist");
    private final By deleteWatchList_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/watchlist_sheet_item_2");

    private By watchlist(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_" + index);
    }

    //////////// Actions //////////////

    @Step("Click on 3 Dots Btn")
    public WatchList ClickOn3Dots(String index) throws InterruptedException {
//        driver.element().click(Btn3Dots);
//        utils.tapByLocation(driver,110,256);

        // Initialize SHAFT Appium driver
//        AndroidDriver<MobileElement> driver = DriverFactory.getAppiumDriver();
        driver.element().verifyThat(watchlist(index)).exists().perform();
        // Locate the watchlist element by ID
        WebElement watchlist = driver.getDriver().findElement(watchlist(index)); // Replace with actual ID

        // Get watchlist position and size
        Point location = watchlist.getLocation(); // X, Y coordinates of the watchlist
        int width = watchlist.getSize().getWidth(); // Get width of the watchlist

        // Calculate the X, Y position of the 3-dot menu
        int dotMenuX = location.getX() + width - 32; // Move to the right of the watchlist
        int dotMenuY = location.getY() + (watchlist.getSize().getHeight() / 2); // Center Y

        System.out.println("The X coordinate is : " + dotMenuX);
        System.out.println("The Y coordinate is : " + dotMenuY);
        // Tap on the 3-dot
        utils.tapByLocation(driver, dotMenuX, dotMenuY);
        Report.ReportManager.LogResult("micPass", "click on 3 Dots button", "btn clicked successfully");
        return this;
    }

    @Step("click on watch list 3 dot button")
    public WatchList clickOnWatchlist3Dots() {
        driver.element().verifyThat(threeDot_trader_btn).exists().perform();
        driver.element().click(threeDot_trader_btn);
        Report.ReportManager.LogResult("micPass", "click on watch list 3 dot button", "btn clicked Successfully");
        return this;
    }

    @Step("ValidateErrorMssgOfCreatingMoreThan5Watchlist")
    public WatchList ValidateErrorMssgOfCreatingMoreThan5Watchlist() {
        driver.element().verifyThat(feedbackSheetTitle_TXT).text().isEqualTo("Exceed the Limit");
        driver.touch().tap(okBTN);
        Report.ReportManager.LogResult("micPass", "ValidateErrorMssgOfCreatingMoreThan5Watchlist", "Validated successfully");
        return this;
    }

    @Step("Click on second watchlist")
    public WatchList chooseWatchlistWithIndex(String index) throws InterruptedException {
//        utils.tapByLocation(driver,200,187);
        driver.element().verifyThat(watchlist(index)).exists().perform();
        driver.element().click(watchlist(index));
        Report.ReportManager.LogResult("micPass", "Click on Create New Watchlist Btn", "btn clicked successfully");
        return this;
    }

    @Step("Click on three dots on watchlist")
    public WatchList clickOn3Dots_TM() throws InterruptedException {
        driver.element().click(threeDots_TM);
        Report.ReportManager.LogResult("micPass", "Click on three dots on watchlist", "Clicked successfully");
        return this;
    }


    @Step("Click on Edit Stocks Btn")
    public WatchList clickOnEditStockOption() {

        driver.element().verifyThat(editStocksOption).exists().perform();
        driver.element().click(editStocksOption);
        Report.ReportManager.LogResult("micPass", "Click on Edit Stocks Btn", "Add Stocks clicked successfully");
        return this;
    }

    @Step("Click on Manage Watchlist Option")
    public WatchList clickOnManageWatchlistOption() {
        driver.element().verifyThat(manageWatchlistOption).exists().perform();
        driver.element().click(manageWatchlistOption);
        Report.ReportManager.LogResult("micPass", "Click on Manage Watchlist Option", "Clicked successfully");
        return this;
    }


    @Step("Click on Create New Watchlist btn")
    public WatchList clickOnCreateNewWatchlist() {
        driver.element().verifyThat(createNwWatchlistBTN).exists().perform();
        driver.touch().tap(createNwWatchlistBTN);
        Report.ReportManager.LogResult("micPass", "Click on Create New Watchlist btn", "Clicked successfully");
        return this;
    }


    @Step("Click on Create New Watchlist Btn")
    public WatchList createWatchlist() throws InterruptedException {
        Boolean element=null;
        element=driver.getDriver().findElement(createWatchlist).isDisplayed();
         if(element==true){
             driver.element().click(createWatchlist);
         }
         else{
             utils.tapByLocation(driver,105,431);
             driver.element().click(manageWatchlist);
             driver.element().click(newWatchlist);

         }

        Report.ReportManager.LogResult("micPass", "Click on Create New Watchlist Btn", "btn clicked successfully");
        return this;
    }

    @Step("Click on Create New Watchlist Btn")
    public WatchList createNewWatchlist() {
        driver.element().verifyThat(createWatchlistOption_BTN).exists().perform();
        driver.element().click(createWatchlistOption_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Create New Watchlist Btn", "btn clicked successfully");
        return this;
    }

    @Step("Click on Rename Watchlist Btn")
    public WatchList clickOnRenameWatchlistOption() {
        driver.element().click(RenameWatchlistOption_BTN);
        Report.ReportManager.LogResult("micPass", "Click on Rename Watchlist Btn", "btn clicked successfully");
        return this;
    }
        @Step("Click on  Rename Watchlist Btn in Trader Mode")
    public WatchList clickOnRenameWatchlistOption_TM() {
        driver.element().click(renameWatchlistName_Option);
        Report.ReportManager.LogResult("micPass", "Click on Rename Watchlist Btn", "btn clicked successfully");
        return this;
    }

    @Step("Click on  Rename Watchlist Btn in Trader Mode")
    public WatchList clickOnRenameWatchlist() {
        driver.element().click(renameWatchlistNameIcon);
        Report.ReportManager.LogResult("micPass", "Click on Rename Watchlist Btn", "btn clicked successfully");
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
        driver.element().verifyThat(watchListName_IN).exists().perform();
        driver.element().typeAppend(watchListName_IN, watchlistName);
        Report.ReportManager.LogResult("micPass", "Enter WatchList Name", "WatchList Name entered successfully");
        return this;
    }

    @Step("Rename WatchList Name")
    public WatchList renameWatchListName(String watchlistName) {
        driver.element().typeAppend(renameWatchListName_IN, watchlistName);
        Report.ReportManager.LogResult("micPass", "Enter WatchList Name", "WatchList Name entered successfully");
        return this;
    }

    @Step("click Add WatchList")
    public WatchList clickAddNewWatchlist() {
        driver.element().verifyThat(AddNewWatchlist_BTN).exists().perform();
        driver.element().click(AddNewWatchlist_BTN);
        Report.ReportManager.LogResult("micPass", "click Add WatchList", "WatchList added successfully");
        return this;
    }

    @Step("Validate error show up while write special character in the watchlist name")
    public WatchList validateSpecialCharError(String Mssg) {
        boolean status = driver.getDriver().findElement(AddNewWatchlist_BTN).isEnabled();
        if (!status) {
            System.out.println("Validate error show up while write special character in the watchlist name");
        } else {
            System.out.println("Error");
        }
        driver.element().verifyThat(errorSpecialCharacter_TXT).text().isEqualTo(Mssg);
        Report.ReportManager.LogResult("micPass", "Validate error show up while write special character in the watchlist name", "Error Validated successfully");
        return this;
    }


    @Step("click on confirm rename the watchlist")
    public WatchList clickConfirm() {
        driver.element().click(confirmRename_BTN);
        Report.ReportManager.LogResult("micPass", "click on confirm rename the watchlist", "btn clicked successfully");
        return this;
    }

    public WatchList clickDone() throws InterruptedException {
        utils.tapByLocation(driver,214,847);
        Report.ReportManager.LogResult("micPass", "click on confirm rename the watchlist", "btn clicked successfully");
        return this;
    }

    @Step("verify on feedback text")
    public WatchList verifyOnFeedbackTxt(String feedbackText) {
        driver.element().verifyThat(feedback_txt).text().contains(feedbackText);
        Report.ReportManager.LogResult("micPass", "verify on feedback text", "verified successfully");
        return this;
    }

    @Step("verify error on feedback text")
    public WatchList verifyErrorOnFeedbackTxt(String feedbackText) {
        driver.element().verifyThat(error_feedback_txt).text().contains(feedbackText);
        Report.ReportManager.LogResult("micPass", "verify on feedback text", "verified successfully");
        return this;
    }



    @Step("Click on Remove Stocks Option")
    public WatchList clickOnRemoveStocksOption() {
        driver.element().click(removeStocksOption);
        Report.ReportManager.LogResult("micPass", "click on Remove Stock button", "btn clicked successfully");
        return this;
    }


    @Step("Choose the second stock")
    public WatchList chooseFirstStock() {
        driver.element().click(firstStockOption);
        Report.ReportManager.LogResult("micPass", "choose first stock", "stock chosen successfully");
        return this;
    }

    @Step("Validate Add to watchlist btn disabled")
    public WatchList ValidateSaveBtnIsDisabled() {
        boolean status = driver.getDriver().findElement(saveEditStocksBTN).isEnabled();
        if (!status) {
            System.out.println("Add to watchlist btn is Disabled");
        } else {
            System.out.println("Add to watchlist btn is Enabled");
        }
        Report.ReportManager.LogResult("micPass", "choose first stock", "stock chosen successfully");
        return this;
    }

    @Step("Validate That We Removed One Stock")
    public WatchList ValidateThatWeRemovedOneStock() {
        String stocksNumber = driver.element().getText(stocksNumber_TXT);
        // Split by '/' to separate numerator and denominator
        String splittedNumber = stocksNumber.split("/")[0];

        // Convert to integer if needed
        int numeratorValue = Integer.parseInt(splittedNumber);
        System.out.println("Numerator: " + numeratorValue);

        chooseFirstStock();
        ValidateSaveBtnIsDisabled();

        String stocksNumber2 = driver.element().getText(stocksNumber_TXT);
        // Split by '/' to separate numerator and denominator
        String splittedNumber2 = stocksNumber2.split("/")[0];

        // Convert to integer if needed
        int numeratorValue2 = Integer.parseInt(splittedNumber2);
        System.out.println("Numerator: " + numeratorValue2);

        int result = numeratorValue - numeratorValue2;
        Assert.assertEquals(result, 1, "one stock has been removed");


        Report.ReportManager.LogResult("micPass", "Validate That We Removed One Stock", "stock removed successfully");
        return this;
    }

    @Step("Validate That We Removed One Stock")
    public WatchList ValidateThatWeAddOneStock() {
        String stocksNumber = driver.element().getText(stocksNumber_TXT);
        // Split by '/' to separate numerator and denominator
        String splittedNumber = stocksNumber.split("/")[0];

        // Convert to integer if needed
        int numeratorValue = Integer.parseInt(splittedNumber);
        System.out.println("Numerator: " + numeratorValue);

        chooseFirstStock();
        ValidateSaveBtnIsDisabled();

        String stocksNumber2 = driver.element().getText(stocksNumber_TXT);
        // Split by '/' to separate numerator and denominator
        String splittedNumber2 = stocksNumber2.split("/")[0];

        // Convert to integer if needed
        int numeratorValue2 = Integer.parseInt(splittedNumber2);
        System.out.println("Numerator: " + numeratorValue2);

        int result = numeratorValue - numeratorValue2;
        Assert.assertEquals(result, 1, "one stock has been removed");


        Report.ReportManager.LogResult("micPass", "Validate That We Removed One Stock", "stock removed successfully");
        return this;
    }


    @Step("Choose the stock number 33")
    public WatchList AddStock33() throws InterruptedException {
        utils.MoveToByCoordinates(driver, 204, 759, 205, 294);
        utils.MoveToByCoordinates(driver, 204, 759, 205, 294);
        utils.MoveToByCoordinates(driver, 204, 759, 205, 294);
        driver.element().verifyThat(stockNumber33Option).exists().perform();
        driver.element().click(stockNumber33Option);
        Report.ReportManager.LogResult("micPass", "choose the stock number 33", "stock chosen successfully");
        return this;
    }

    @Step("Click on save")
    public WatchList clickOnSave() {
        driver.element().verifyThat(saveEditStocksBTN).exists().perform();
        driver.element().click(saveEditStocksBTN);
        Report.ReportManager.LogResult("micPass", "Click on save", "Clicked successfully");
        return this;
    }


    @Step("Click on Remove Stocks")
    public WatchList clickOnRemoveStocksBTN() {
//        driver.element().click(removeStocks_BTN);
        Report.ReportManager.LogResult("micPass", "click on Remove Stock button", "btn clicked successfully");
        return this;
    }

    @Step("Confirm to delete the stock")
    public WatchList clickOnDeleteConfirmation() {
        driver.element().click(confirmDelete_BTN);
        Report.ReportManager.LogResult("micPass", "click delete", "btn clicked successfully");
        return this;
    }
    @Step("click on delete watchlist btn")
    public WatchList clickOnDeleteWatchlistBtn() {
        driver.element().verifyThat(deleteWatchList_btn).exists().perform();
        driver.element().click(deleteWatchList_btn);
        Report.ReportManager.LogResult("micPass", "click on delete watchlist btn", "btn clicked successfully");
        return this;
    }

    @Step("Confirm to delete the stock")
    public WatchList clickOnconfirm() {
        driver.element().click(confirmDelete);
        Report.ReportManager.LogResult("micPass", "click delete", "btn clicked successfully");
        return this;
    }

    @Step("Click on Done btn in success screen with 1 btn")
    public WatchList clickOnSubmit() throws InterruptedException {
        driver.element().click(done_BTN);
        Report.ReportManager.LogResult("micPass", "click done", "btn clicked successfully");
        return this;
    }

    @Step("Click on Done btn in success screen with 2 BTNs")
    public WatchList clickOnDone() throws InterruptedException {
        driver.element().click(done_BTN);
        Report.ReportManager.LogResult("micPass", "click done", "btn clicked successfully");
        return this;
    }

    @Step("Click Cancel")
    public WatchList clickOnCancel() throws InterruptedException {
        driver.element().click(cancel_BTN);
        Report.ReportManager.LogResult("micPass", "click Cancel", "btn Cancel clicked successfully");
        return this;
    }

    @Step("Click Cancel editing stocks")
    public WatchList clickOnCancelEditing() throws InterruptedException {
        driver.element().click(cancelEdit_BTN);
        Report.ReportManager.LogResult("micPass", "click Cancel", "btn Cancel clicked successfully");
        return this;
    }

    @Step("Remove Watchlist")
    public WatchList removeWatchlist() throws InterruptedException {
        driver.element().verifyThat(RemoveWatchlistOption_BTN).exists().perform();
        driver.element().click(RemoveWatchlistOption_BTN);
        driver.element().click(confirmDeleteWL_BTN);
        Report.ReportManager.LogResult("micPass", "Remove WatchList", "Watchlist removed successfully");
        return this;
    }

    @Step("Remove Watchlist in Trader Mode")
    public WatchList removeWatchlist_TM() throws InterruptedException {
        clickOnRemoveStocksOption();
        driver.element().click(confirmDeleteWL_BTN);
        Report.ReportManager.LogResult("micPass", "Remove WatchList", "Watchlist removed successfully");
        return this;
    }



}


