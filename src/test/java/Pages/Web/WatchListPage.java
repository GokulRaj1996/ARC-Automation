package Pages.Web;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class WatchListPage extends BasePage {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public WatchListPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }




    private final By watchListLabel = By.xpath("//p[contains(text(),'Add holdings to watchlist')]");
    private final By watchListItems = By.xpath("//div[@role='radiogroup']");


    private final By portfolioAddWatchlistCloseButton = By.id("portfolio-add-watchlist-close-button");
    private final By addWatchListHoldingsButton = By.id("portfolio-add-watchlist-holdings-button");
    private final By newWatchListButton = By.id("portfolio-new-watchlist-button");
    private final By addToWatchlistButton = By.xpath("//button[text()='Add to Watchlist']");
    private final By watchListSideBarButton = By.xpath("//*[@id='watch-list-sidebar-button']");
    private final By editWatchList = By.xpath("//*[@id='watch-list-display-select-button']");
    private final By selectAllWatchList = By.xpath("//*[@id='watch-list-select-all-checkBox']");
    private final By stockCheckBoxes = By.xpath("//*[@type='button' and @role='checkbox']");
    private final By createWatchlistButton = By.xpath("(//*[text()='Create Watchlist'])[1]");
    private final By createWatchlistButtonPopup = By.xpath("(//*[text()='Create Watchlist'])[2]");
    private final By inp_watchlist = By.xpath("//*[@id='watchlistName']");

    private final By watchListSuccessMsz = By.xpath("//div[text()='The new Watchlist has been successfully created.']");
    private final By watchListLimitMsz = By.xpath("//div[text()='Exceed max number of watchlists, to proceed you need to delete one of the existing watchlists']");
    private final By watchlistErrorMsz = By.xpath("//*[text()='Invalid name. Please specify only alphanumeric characters']");
    private final By dropDown = By.xpath("//*[@class='cursor-pointer icon-chevron-down']");
    private final By inp_renameWatchlist = By.xpath("//*[@id='watch-list-rename-input']");
    private final By watchListAlreadyExistError = By.xpath("//*[text()='A watchlist already exists with this name']");
    private final By cancelButton = By.xpath("//*[text()='Cancel']");
    private final By saveButton = By.xpath("//*[text()='Save']");
    private final By renameSuccessMsz = By.xpath("//*[text()='You have successfully changed the watchlist name']");
    private final By deleteWatchlistButton = By.xpath("//button[text()='Delete Watchlist']");
    private final By deleteWatchlistSuccessMsz = By.xpath("//*[text()='You have successfully deleted the watchlist']");
    private final By addStocksLink = By.xpath("//*[text()='Add Stocks']");
    private final By addStocksPlusIcon = By.xpath("//button[starts-with(@id,'watch-list-add-stocks')]");
    private final By addStockSuccessMsg = By.xpath("//*[text()='The stocks have been successfully added to the selected watchlist.']");
    private final By addStockErrorMsg = By.xpath("//*[text()='Exceed max number of items (30) for the selected Watchlist']");
//    private final By addedStocksCount = By.xpath("//*[@id='watch-list-display-select-button']/preceding-sibling::span");
    private final By addedStocksCount = By.xpath("//*[text()='test1']/following-sibling::p");
    private final By addedStocksList = By.xpath("//*[@id='watch-list-display-select-button']/../following-sibling::div/div//p");
    private final By deleteStock = By.xpath("//*[@id='watch-list-delete-multi-stocks-button']");
    private final By deleteStockHover = By.xpath("//*[text()='Delete']");
    private final By deleteStockButton = By.xpath("//button[text()='Delete Stocks']");
    private final By deleteStockSuccessMessage = By.xpath("//*[text()='Stocks were successfully deleted from watchlist.']");
    private final By sortingButton = By.xpath("(//button[@id='watch-list-sorting-button'])[1]");
    private final By symbolChk = By.xpath("//*[@id='watch-list-sorting-select-Symbol-button']/button");
    private final By lastPriceChk = By.xpath("//*[@id='watch-list-sorting-select-last_price-button']/button");
    private final By performanceChk = By.xpath("//*[@id='watch-list-sorting-select-performance-button']/button");
    private final By customChk = By.xpath("//*[@id='watch-list-sorting-select-custom-button']/button");
    private final By customChkLabel = By.xpath("//*[@id='watch-list-sorting-select-custom-button']/button/preceding-sibling::label");
    private final By draggableFalse = By.xpath("(//div[@draggable='false'])[1]");
    private final By draggableTrue = By.xpath("(//div[@draggable='true'])[1]");
    private final By greenText = By.xpath("(//button[@id='watch-list-display-select-button']/../following-sibling::div[1]//span[@style='background-color: rgba(0, 198, 139, 0.1);'])[1]");
    private final By redText = By.xpath("(//button[@id='watch-list-display-select-button']/../following-sibling::div[1]//span[@style='background-color: rgba(239, 87, 39, 0.1);'])[1]");
    private final By AddToAStocks = By.xpath("//*[contains(text(),'Add Stocks to a Watchlist')]");








    @Step("Validate No Watchlist msg")
    public void validateAddWatchListEmptyPopup() {
        ReportManager = new ReportManager(driver);
        validateElement(getPElement("Watchlist Empty"), "No Watchlist");
        ReportManager.LogResult("micPass", "Watchlist Empty msg Displayed.", "Watchlist Empty msg Displayed Sucessfully");

        BaseTest.executionStatus = "Success";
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
        ReportManager.LogResult("micPass", "Click On Watchlist side Button", "click Successfully");
    }

    @Step("Click on Edit Watchlist button")
    public void clickOnEditWatchlistButton(){
        verifyElement(editWatchList);;
        webClick(editWatchList);

    }

    @Step("Verify select unselect all stocks in watchlist")
    public void verifySelectAndUnselectAllStocksInWatchlist(){
        verifyElement(selectAllWatchList);;
        webClick(selectAllWatchList);
        List<WebElement> allCheckBoxes=driver.getDriver().findElements(stockCheckBoxes);
if(allCheckBoxes.size()>1){
    BaseTest.executionStatus ="Success";
    ReportManager.LogResult("micPass", "Verify select unselect all stocks in watchlist", "verify Sucessfully");

}else{
    ReportManager.LogResult("micFail", "Verify select unselect all stocks in watchlist", "not verify Sucessfully");

}
    }
    @Step("Click on Create Watchlist button")
    public void clickOnCreateWatchlistButton(){
        verifyElement(createWatchlistButton);;
        webClick(createWatchlistButton);

    }

    @Step("Delete Watchlist")
    public void deleteWatchlistIfExists(String watchlistName){
        try {
            if(driver.getDriver().findElement(dropDown).isDisplayed()){
                webClick(dropDown);
            }

        By editWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");
        By deleteWatchlistIcon = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-delete')]");


            if (driver.getDriver().findElement(editWatchlistButton).isDisplayed()) {
                webClick(deleteWatchlistIcon);
                webClick(deleteWatchlistButton);
                if(driver.getDriver().findElement(deleteWatchlistSuccessMsz).isDisplayed()){
                    BaseTest.executionStatus = "Success";
                    ReportManager.LogResult("micPass", "Verify delete watchlist", "verify Sucessfully");

                }
            }
            webClick(dropDown);
        }catch (Exception e){

        }

    }



    @Step("Enter Watchlist Name and Click on Create Watchlist button")
    public void enterWatchlistNameAndClickOnCreateWatchlist(String watchlistName){

        verifyElement(inp_watchlist);;
        webClick(inp_watchlist);
        driver.element().type(inp_watchlist, watchlistName);
        sleep(2);
        verifyElement(createWatchlistButtonPopup);;
        sleep(2);
        webClick(createWatchlistButtonPopup);
        sleep(2);
    }

    @Step("Verify error message for invalid watchlist")
    public void verifyErrorMessageForInvalidWatchlist(){
        try {
            verifyElement(watchlistErrorMsz);;

            if (driver.getDriver().findElement(watchlistErrorMsz).isDisplayed()) {
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Verify error message for invalid watchlist", "verify Sucessfully");

            } else {
                ReportManager.LogResult("micFail", "Verify error message for invalid watchlist", "not verify Sucessfully");

            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Verify error message for invalid watchlist", "not verify Sucessfully");

        }
    }

    @Step("Verify success message for create watchlist")
    public void verifySuccessMessageForCreateWatchlist(){
        sleep(5);
        verifyElement(watchListSuccessMsz);;

        if(driver.getDriver().findElement(watchListSuccessMsz).isDisplayed()){
            BaseTest.executionStatus ="Success";
            ReportManager.LogResult("micPass", "Verify success message for create watchlist", "verify Sucessfully");

        }else{
            ReportManager.LogResult("micFail", "Verify success message for create watchlist", "not verify Sucessfully");

        }
    }
    @Step("Verify Error message for create watchlist")
    public void verifyErrorMessageForLimitWatchlist(){
        sleep(5);
        verifyElement(watchListLimitMsz);;

        if(driver.getDriver().findElement(watchListLimitMsz).isDisplayed()){
            BaseTest.executionStatus ="Success";
            ReportManager.LogResult("micPass", "Verify Error message for create watchlist", "verify Sucessfully");

        }else{
            ReportManager.LogResult("micFail", "Verify Error message for create watchlist", "not verify Sucessfully");

        }
    }


    @Step("Verify Rename watchlist")
    public void verifyRenameWatchlist(String watchlistName, String renameWatchlistName){
        verifyElement(dropDown);;


        webClick(dropDown);

        By deleteWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-delete')]");
        By editWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");
        webClick(editWatchlistButton);
        driver.element().type(inp_renameWatchlist, renameWatchlistName);
        if(driver.getDriver().findElement(cancelButton).isDisplayed() && driver.getDriver().findElement(saveButton).isDisplayed()){
            webClick(saveButton);
            if(driver.getDriver().findElement(renameSuccessMsz).isDisplayed()){
                By editRenamedWatchlistButton = By.xpath("//*[text()='"+renameWatchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");
                if(driver.getDriver().findElement(editRenamedWatchlistButton).isDisplayed()){
                BaseTest.executionStatus ="Success";
                ReportManager.LogResult("micPass", "Verify Rename watchlist", "verify Sucessfully");
                }else{
                    ReportManager.LogResult("micFail", "Verify Rename watchlist", "not verify Sucessfully");

                }

            }
            else{
                ReportManager.LogResult("micFail", "Verify Rename watchlist", "not verify Sucessfully");

            }
        }
        else{
            ReportManager.LogResult("micFail", "Verify Rename watchlist", "not verify Sucessfully");

        }


    }

//    @Step("Verify Rename watchlist with special symbol")
//    public void verifyRenameWatchlistWithError(String watchlistName, String renameWatchlistName){
//        verifyElement(dropDown);;
//
//
//        webClick(dropDown);
//        ReportManager.LogResult("micPass", "Click On Watchlist Dropdown", "click Successfully");
//        By deleteWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-delete')]");
//        By editWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");
//        webClick(editWatchlistButton);
//        ReportManager.LogResult("micPass", "Click On Watchlist Edit Icon.", "click Successfully");
//        driver.element().type(inp_renameWatchlist, watchlistName);
//        validateElement(watchListAlreadyExistError,"watchListAlreadyExistError error message");
//        driver.element().clear(inp_renameWatchlist);
//        driver.element().type(inp_renameWatchlist, renameWatchlistName);
//        ReportManager.LogResult("micPass", "Watchlist Name enter.", "Enter Successfully");
//
//        if(driver.getDriver().findElement(getPElement("Invalid name. Please specify only alphanumeric characters")).isDisplayed() ){
//            ReportManager.LogResult("micPass", "Verify Rename watchlist With Error msg", "verify Sucessfully");
//
//        }
//        else{
//            ReportManager.LogResult("micFail", "Verify Rename watchlist With Error msg", "not verify Sucessfully");
//
//        }
//
//
//    }
@Step("Verify Rename watchlist with special symbol")
public void verifyRenameWatchlistWithError(String watchlistName, String renameWatchlistName) throws InterruptedException {
    verifyElement(dropDown);
    webClick(dropDown);
    ReportManager.LogResult("micPass", "Click On Watchlist Dropdown", "click Successfully");
    try {
        Thread.sleep(2000);

        By deleteWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-delete')]");
        By editWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");

        if (driver.getDriver().findElement(By.xpath("//*[text()='"+watchlistName+"']")).isDisplayed()) {
            webClick(editWatchlistButton);
            ReportManager.LogResult("micPass", "Click On Watchlist Edit Icon.", "click Successfully");
        } else {
            ReportManager.LogResult("micFail", "Watchlist not found", "Watchlist '" + watchlistName + "' not found in dropdown");
            return;
        }

        driver.element().type(inp_renameWatchlist, watchlistName);
        validateElement(watchListAlreadyExistError,"watchListAlreadyExistError error message");
        driver.element().clear(inp_renameWatchlist);
        driver.element().type(inp_renameWatchlist, renameWatchlistName);
        ReportManager.LogResult("micPass", "Watchlist Name enter.", "Enter Successfully");

        if(driver.getDriver().findElement(getPElement("Invalid name. Please specify only alphanumeric characters")).isDisplayed() ){
            ReportManager.LogResult("micPass", "Verify Rename watchlist With Error msg", "verify Sucessfully");
        } else {
            ReportManager.LogResult("micFail", "Verify Rename watchlist With Error msg", "not verify Sucessfully");
        }

    } catch (Exception e) {
        ReportManager.LogResult("micFail", "Error in verifyRenameWatchlistWithError",
                "Failed to find or interact with watchlist '" + watchlistName + "': " + e.getMessage());
        throw e;
    }
}


    @Step("Verify Cancel option in watchlist")
    public void verifyCancelOptionInWatchlist(String watchlistName, String renameWatchlistName){
        verifyElement(dropDown);;


        webClick(dropDown);

        By deleteWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-delete')]");
        By editWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");
        webClick(editWatchlistButton);
        driver.element().type(inp_renameWatchlist, renameWatchlistName);
        if(driver.getDriver().findElement(cancelButton).isDisplayed() && driver.getDriver().findElement(saveButton).isDisplayed()){
            webClick(cancelButton);
                By editRenamedWatchlistButton = By.xpath("//*[text()='"+renameWatchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");

                try {
                    if (driver.getDriver().findElement(editRenamedWatchlistButton).isDisplayed()) {
                        ReportManager.LogResult("micFail", "Verify Cancel option in watchlist", "not verify Sucessfully");
                    } else {
                        BaseTest.executionStatus = "Success";
                        ReportManager.LogResult("micPass", "Verify Cancel option in watchlist", "verify Sucessfully");

                    }
                }catch (Exception e) {
                    BaseTest.executionStatus = "Success";
                    ReportManager.LogResult("micPass", "Verify Cancel option in watchlist", "verify Sucessfully");
                }

            }

        }

    @Step("Verify Cancel on Delete Watchlist")
    public void verifyCancelOnDeleteWatchlist(String watchlistName){
        By editWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");
        By deleteWatchlistIcon = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-delete')]");
        try {
            webClick(dropDown);
            if (driver.getDriver().findElement(editWatchlistButton).isDisplayed()) {
                webClick(deleteWatchlistIcon);
                if(driver.getDriver().findElement(cancelButton).isDisplayed()){
                    BaseTest.executionStatus = "Success";
                    ReportManager.LogResult("micPass", "Verify Cancel on Delete Watchlist", "verify Sucessfully");

                }else{
                    ReportManager.LogResult("micFail", "Verify Cancel on Delete Watchlist", "not verify Sucessfully");
                }

            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Verify Cancel on Delete Watchlist", "not verify Sucessfully");
        }

    }

    @Step("Verify Delete Watchlist")
    public void verifyDeleteWatchlist(String watchlistName){
        By editWatchlistButton = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-rename')]");
        By deleteWatchlistIcon = By.xpath("//*[text()='"+watchlistName+"']/../following-sibling::div/button[contains(@id,'watch-list-delete')]");
        try {
            webClick(dropDown);
            if (driver.getDriver().findElement(editWatchlistButton).isDisplayed()) {
                webClick(deleteWatchlistIcon);
                webClick(deleteWatchlistButton);
                if(driver.getDriver().findElement(deleteWatchlistSuccessMsz).isDisplayed()){
                    BaseTest.executionStatus = "Success";
                    ReportManager.LogResult("micPass", "Verify delete watchlist", "verify Sucessfully");

                }else{
                    ReportManager.LogResult("micFail", "Verify delete watchlist", "not verify Sucessfully");

                }
            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Verify delete watchlist", "not verify Sucessfully");

        }

    }



@Step("Verify error message to Add more stocks in watchlist")
public void verifyErrorMessageToAddMoreThanLimitOfStocks(String watchlistName) throws InterruptedException {
    verifyElement(dropDown);;
    webClick(dropDown);


   int actualAddedStocksCount= Integer.parseInt(driver.getDriver().findElement(addedStocksCount).getText().trim().replaceAll("/30 Stocks",""));
    By selectWatchlistFromDropDown=By.xpath("//p[text()='"+watchlistName+"']");
    webClick(selectWatchlistFromDropDown);
int requiredStocksToAdd=30-actualAddedStocksCount;
if(requiredStocksToAdd==0){
    webClick(addStocksLink);
    webClick(addStocksPlusIcon);
    Thread.sleep(2000);
    if(driver.getDriver().findElement(addStockErrorMsg).isDisplayed()){
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Verify delete watchlist", "verify Sucessfully");


    }else{
        ReportManager.LogResult("micFail", "Verify delete watchlist", "not verify Sucessfully");

    }
}else if(requiredStocksToAdd>0) {
    addStocks(requiredStocksToAdd);
    webClick(addStocksPlusIcon);
    if(driver.getDriver().findElement(addStockErrorMsg).isDisplayed()){
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Verify delete watchlist", "verify Sucessfully");


    }else{
        ReportManager.LogResult("micFail", "Verify delete watchlist", "not verify Sucessfully");

    }
}

}

private void addStocks(int count) throws InterruptedException {

    webClick(addStocksLink);
    int i=1;
    while (i <= 30) {
        webClick(addStocksPlusIcon);
        Thread.sleep(2000);
        if(driver.getDriver().findElement(addStockSuccessMsg).isDisplayed()){
            i++;
            Thread.sleep(2000);
        }
    }
}
    boolean flag=false;
    @Step("Verify add delete stocks and delete for added stocks in watchlist")
public void verifyStocksAddDeleteAndDeleteButtonForAddedStocks(String watchlistName) throws InterruptedException {


    verifyElement(dropDown);;
    webClick(dropDown);


    int actualAddedStocksCount= Integer.parseInt(driver.getDriver().findElement(addedStocksCount).getText().trim().replaceAll("/30 Stocks",""));
    By selectWatchlistFromDropDown=By.xpath("//p[text()='"+watchlistName+"']/parent::div");
    webClick(selectWatchlistFromDropDown);
    int requiredStocksToAdd=30-actualAddedStocksCount;
    List<WebElement> stocksElements=driver.getDriver().findElements(addedStocksList);
    List<String> listOfStocks=new ArrayList<>();
    for(WebElement stocks:stocksElements){
        listOfStocks.add(stocks.getText());
    }
    if(requiredStocksToAdd==0){
        webClick(addStocksLink);
        verifyDeleteButtonForAddedStocks(listOfStocks);


    }else if(requiredStocksToAdd>0) {
        webClick(addStocksLink);
        addStocks(1);
        verifyDeleteButtonForAddedStocks(listOfStocks);


    }
}

private void verifyDeleteButtonForAddedStocks(List<String> listOfStocks){
    for(String stock:listOfStocks){
        By deleteButton=By.xpath("//button[@id='watch-list-delete-stocks-"+stock+"-button']");
        if(driver.element().isElementDisplayed(deleteButton)){
            flag=true;

        }else{
            flag=false;
            break;
        }

    }
    if(flag){
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Verify delete button for watchlist", "verify Sucessfully");

    }else{
        ReportManager.LogResult("micFail", "Verify delete button for watchlist", "not verify Sucessfully");

    }
}

public void verifyDeleteOnHoverDeleteButton(){

    By deleteButtonStock = By.xpath("//*[text()='Riyad Bank']/../../following-sibling::div/div[2]/div[2]");

    driver.element().hover(deleteButtonStock);
    webClick(deleteButtonStock);
    webClick(deleteStockHover);

    try {
        if(driver.element().isElementDisplayed(deleteStockSuccessMessage)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify delete button on hover for watchlist", "verify Sucessfully");

        }else{
            ReportManager.LogResult("micFail", "Verify delete button on hover for watchlist", "not verify Sucessfully");

        }
    }catch (Exception e){

        ReportManager.LogResult("micFail", "Verify delete button on hover for watchlist", "not verify Sucessfully");

    }

}

public void verifyDeleteOnCheckBoxes(String stockName){
//    By checkbox=By.xpath("//p[text()='Riyad Bank']/../preceding-sibling::div/button");
    By checkbox=By.xpath("//p[text()='"+stockName+"']/../preceding-sibling::div/button");

    webClick(checkbox);
    webClick(deleteStock);
    webClick(deleteStockButton);

    try {
        if(driver.element().isElementDisplayed(deleteStockSuccessMessage)){
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "Verify delete button on checkbox for watchlist", "verify Sucessfully");

        }else{
            ReportManager.LogResult("micFail", "Verify delete button on checkbox for watchlist", "not verify Sucessfully");

        }
    }catch (Exception e){

        ReportManager.LogResult("micFail", "Verify delete button on checkbox for watchlist", "not verify Sucessfully");

    }
}

public void verifySortingOptions(){
        verifyElement(sortingButton);;
        webClick(sortingButton);
    validateElement(symbolChk,"Symbol checkbox");
    validateElement(lastPriceChk,"lastPrice checkbox");
    validateElement(performanceChk,"performance checkbox");
    validateElement(customChk,"custom checkbox");
    pressESC();

}

    public void verifyCustomOptionForDraggable(){
        verifyElement(draggableFalse);;
        verifyElement(sortingButton);;
        webClick(sortingButton);
        sleep(3);
        verifyElement(customChkLabel);;

        webClick(customChkLabel);
        sleep(2);
if(driver.element().isElementDisplayed(draggableTrue)){
    BaseTest.executionStatus = "Success";
    ReportManager.LogResult("micPass", "verifyCustomOptionForDraggable", "verify Sucessfully");

}else{
    ReportManager.LogResult("micFail", "verifyCustomOptionForDraggable", "not verify Sucessfully");

}


    }

    public void verifyGreenAndRedTexts(){
        verifyElement(greenText);;
        validateElement(greenText,"green text");
        validateElement(redText,"red text");
    }




}
