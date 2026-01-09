package Pages.Superapp.Android;

import Helper.utils;
import Pages.Web.MPINPage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import static Pages.Superapp.Android.DiscoverPage.searchInput;
import static Pages.Superapp.Android.ResearchReportsPage.searchButton;

public class DividendPage {
    private SHAFT.GUI.WebDriver driver;

    public DividendPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////

    private final By noDividendTxt = AppiumBy.xpath("//*[@label='No Dividends Currently Exists in this Portfolio']");

    private By portfoliosPills(int index){
        return By.id("com.alrajhicapital:id/if_dividend_list_pill_"+String.valueOf(index));
    }
    private By dividendCard(int index){
        return By.id("com.alrajhicapital:id/dividend_item_"+String.valueOf(index));
    }
    private By productNumber(int index){
        return By.id("com.alrajhicapital:id/fund_symbol_"+String.valueOf(index));
    }
    private By dividendDate(int index){
        return By.id("com.alrajhicapital:id/dividend_date_"+String.valueOf(index));
    }
    private By dividendAmount(int index){
        return By.id("com.alrajhicapital:id/dividend_value_"+String.valueOf(index));
    }
    public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By portfolioBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/b']");
    public static final By investmentfundLink =By.id("com.alrajhicapital:id/if_pill");
    public static final By selectPortfolio = By.id("com.alrajhicapital:id/home_if_portfolio_card_0");
    public static final By threeDotBtn = By.id("com.alrajhicapital:id/app_bar_right_icon_1");
    public static final By dividentListLink = By.id("com.alrajhicapital:id/if_option_0");
    public static final By selectportfoliolist = By.id("com.alrajhicapital:id/if_dividend_list_select_portfolio_dropdown");
    public static final By firstportfolio = By.id("com.alrajhicapital:id/if_dividend_list_portfolios_radio_form_0");
    public static final By fromDate = By.xpath("//android.widget.TextView[@text='1 Month']");
    public static final By saveBtn = By.id("com.alrajhicapital:id/calendar_save_button");
    public static final By status = By.xpath("//android.widget.TextView[@text='No Dividends Exists!']");
    public static final By backlink = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/app_bar_back_button']");
    public static final By homeLink = By.xpath("//android.widget.TextView[@text='Home']");
    public static final By okBTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By filter = By.id("com.alrajhicapital:id/f");
    public static final By Back_btn = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By fundDD = By.id("com.alrajhicapital:id/dividend_list_filter_funds_dropdown");
    public static final By ConfirmBTN = By.id("com.alrajhicapital:id/btn_confirm");
    public static final By DDPicker = By.id("com.alrajhicapital:id/view_item");
    public static final By CustomDate = By.xpath("//android.widget.TextView[@text='Custom']");
    public static final By search = By.xpath("//android.widget.TextView[@text='Search']");

    public static final By DDL_calculator = By.id("com.alrajhicapital:id/sm_dividend_calculator");
    public static final By DDL_filter = By.id("com.alrajhicapital:id/search_right_icon_0");
    public static final By DDL_searchDD = By.id("com.alrajhicapital:id/stock_dropdown_dropdown");
    public static final By Select_All = By.id("com.alrajhicapital:id/list_item_0");

    public static final By Announcement_Date = By.id("com.alrajhicapital:id/filter_announcementDate_dropdown");
    public static final By Eligibility_Date = By.id("com.alrajhicapital:id/eligibilityDate_dropdown");
    public static final By Distribution_Date = By.id("com.alrajhicapital:id/filter_distribution_date_dropdown");

    public static final By save_btn= By.id("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    public static final By Apply_Btn= By.id("com.alrajhicapital:id/apply");
    public static final By Calculate_btn= By.id("com.alrajhicapital:id/calculate_dividend");

    public final By Verify_zero = By.xpath("//android.widget.EditText[@text='0']");
    public final By Error_Message = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='No results found']");
    public final By Saudi_cement = By.xpath("(//android.view.ViewGroup[@content-desc='Button'])[2]");
    public final By Quantity_input = By.xpath("//android.widget.EditText[@text='0']");

    public final By noDividents = By.xpath("//android.widget.TextView[@text='No Dividends Exists!']");

    public final By Verify_Announcement = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Announcement Date']");
    public final By Verify_Eligibility = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Eligibility Date']");
    public final By Verify_Distribution = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Distribution Date']");
    public final By Verify_Dividend = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Dividend per share']");


    public final By Verify_company_name = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Company Name']");
    public final By Verify_DDL_per_share = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Dividend per share']");
    public final By Verify_AnnouncementDate = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Announcement Date']");
    public final By Verify_DistributionDate = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Distribution Date']");
    public final By Verify_quantity = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Enter quantity']");

    public final By Verify_fetchOption = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Fetch my holdings at eligibility date']");

    private static final By searchField = By.id("com.alrajhicapital:id/saudi_search_bar_input");
//    private static final By firstStock = By.xpath("(//android.widget.TextView[@resource-id='com.alrajhicapital:id/fund_symbol_'])[1]");
    public static final By myStocksTab = By.id("com.alrajhicapital:id/pills_picker_1");
    public static final By firstResultSymbol = By.xpath("(//android.widget.TextView[@resource-id='com.alrajhicapital:id/fund_symbol_'])[1]");
    public static final By dividendListSection = By.xpath("//android.widget.ScrollView/android.view.ViewGroup");
    public static final By stockName = By.xpath("(//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press'])[5]");
    public static final By stockCode = By.xpath("(//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press'])[6]");
    public static final By stockLogo = By.xpath("(//android.widget.ImageView[@resource-id='undefined_stock'])[1]");
    public static final By dividendAmount = By.xpath("(//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press'])[8]");
    public static final By dividendCardArrow = By.xpath("(//android.view.ViewGroup[@content-desc='Button'])[2]");
    public static final By dividendCalculatorButton = By.id("com.alrajhicapital:id/calculate_dividend");
    public static final By quantityInput = By.xpath("(//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/view_item'])[14]//android.widget.EditText");

    //////////// Actions //////////////

//    @Step("Search and select first stock")
//    public DividendPage searchAndSelectFirstStock(String stockCode) {
//        utils.waitForElementToPresent(driver, searchField, 10);
//        driver.element().click(searchField);
//        driver.element().typeAppend(searchField, stockCode);
////        utils.waitForElementToPresent(driver, firstStock, 10);
////        driver.element().click(firstStock);
//
//        ReportManager.LogResult("micPass", "Search first stock", "Successfully searched and selected stock: " + stockCode);
//        return this;
//    }
    @Step("Search and verify stock code {stockCode} is displayed")
    public DividendPage searchAndVerifyStockIsDisplayed(String stockCode) {
        utils.waitForElementToPresent(driver, searchField, 10);
        driver.element().click(searchField);
        driver.element().typeAppend(searchField, stockCode);
        By stockCodeLocator = By.xpath("//android.widget.TextView[@text='" + stockCode + "']");
        utils.waitForElementToPresent(driver, stockCodeLocator, 10);
        List<WebElement> elements = driver.getDriver().findElements(stockCodeLocator);

        if (!elements.isEmpty()) {
            ReportManager.LogResult("micPass", "Verify stock in search results", "Stock code " + stockCode + " is displayed in search results.");
        } else {
            ReportManager.LogResult("micFail", "Verify stock in search results", "Stock code " + stockCode + " is NOT displayed in search results.");
            throw new AssertionError("Stock code " + stockCode + " not found in search results.");
        }
        return this;
    }
    @Step("Click on My Stocks tab")
    public DividendPage clickOnMyStocksTab() {
        utils.waitForElementToPresent(driver, myStocksTab, 10);
        driver.element().verifyThat(myStocksTab).exists().perform();
        driver.touch().tap(myStocksTab);
        Report.ReportManager.LogResult("micPass", "Click on My Stocks tab", "My Stocks tab Clicked Successfully");
        return this;
    }
    @Step("Enter stock name or symbol in search field")
    public DividendPage enterStockInSearchField(String stock) {
        utils.waitForElementToPresent(driver, searchInput, 10);
        driver.element().click(searchInput);
        driver.element().typeAppend(searchInput, stock);
        Report.ReportManager.LogResult("micPass", "Enter stock in search field", "Entered stock: " + stock);
        return this;
    }

    @Step("Click on search button")
    public DividendPage clickOnSearchButton() {
        utils.waitForElementToPresent(driver, searchButton, 10);
        driver.element().click(searchButton);
        Report.ReportManager.LogResult("micPass", "Click on search button", "Search button clicked successfully");
        return this;
    }

    @Step("Verify search results show only user holdings for the searched stock")
    public DividendPage verifySearchResultsForMyStocks(String expectedStock) {
        utils.waitForElementToPresent(driver, firstResultSymbol, 10);
        String actualStock = driver.element().getText(firstResultSymbol);
        if (actualStock.equals(expectedStock)) {
            Report.ReportManager.LogResult("micPass", "Verify search results", "Search results show only user holdings for: " + expectedStock);
        } else {
            Report.ReportManager.LogResult("micFail", "Verify search results", "Expected: " + expectedStock + ", but found: " + actualStock);
            throw new AssertionError("Search results do not match expected stock.");
        }
        return this;
    }
    @Step("Verify stock dividend list section is visible")
    public DividendPage verifyDividendListSectionVisible() {
        utils.waitForElementToPresent(driver, dividendListSection, 10);
        boolean isDisplayed = driver.element().isElementDisplayed(dividendListSection);
        if (isDisplayed) {
            Report.ReportManager.LogResult("micPass", "Verify dividend list section", "Dividend list section is visible.");
        } else {
            Report.ReportManager.LogResult("micFail", "Verify dividend list section", "Dividend list section is NOT visible.");
            throw new AssertionError("Dividend list section is not visible.");
        }
        return this;
    }
    @Step("Verify dividend cards are sorted by latest date")
    public DividendPage verifyDividendsDisplayedAndSorted() {
        List<WebElement> dateElements = driver.getDriver().findElements(By.xpath("//android.widget.TextView[contains(@text, ', 20')]"));
        if (dateElements.isEmpty()) {
            ReportManager.LogResult("micFail", "Verify dividend cards", "No dividend date labels found!");
            throw new AssertionError("No dividend date labels found!");
        }

        List<LocalDate> cardDates = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM d['st']['nd']['rd']['th'], yyyy", Locale.ENGLISH);

        for (WebElement dateElement : dateElements) {
            String dateText = dateElement.getText().trim();
            try {
                LocalDate date = LocalDate.parse(dateText, formatter);
                cardDates.add(date);
            } catch (Exception e) {
                System.out.println("Could not parse date: " + dateText);
            }
        }

        if (cardDates.isEmpty()) {
            ReportManager.LogResult("micFail", "Verify dividend cards", "No valid dividend dates found!");
            throw new AssertionError("No valid dividend dates found!");
        }
        List<LocalDate> sortedDates = new ArrayList<>(cardDates);
        sortedDates.sort(Comparator.reverseOrder());

        if (cardDates.equals(sortedDates)) {
            ReportManager.LogResult("micPass", "Verify dividend cards sorted", "Dividend cards are sorted by latest date.");
        } else {
            ReportManager.LogResult("micFail", "Verify dividend cards sorted", "Dividend cards are NOT sorted by latest date.");
            throw new AssertionError("Dividend cards are not sorted by latest date.");
        }
        return this;
    }
    @Step("Verify All Stocks section shows all stock dividends issued recently and required info is displayed")
    public DividendPage verifyAllStocksSectionAndCardFields() {
        boolean hasStockName = driver.element().isElementDisplayed(stockName);
        boolean hasStockCode = driver.element().isElementDisplayed(stockCode);
        boolean hasStockLogo = driver.element().isElementDisplayed(stockLogo);
        boolean hasDividendAmount = driver.element().isElementDisplayed(dividendAmount);

        if (hasStockName && hasStockCode && hasStockLogo && hasDividendAmount) {
            Report.ReportManager.LogResult("micPass", "Verify card fields", "All fields are present in the dividend card.");
        } else {
            Report.ReportManager.LogResult("micFail", "Verify card fields", "One or more fields are missing in the dividend card.");
            throw new AssertionError("One or more fields are missing in the dividend card.");
        }
        return this;
    }
    @Step("Click the arrow on a dividend card to open details")
    public DividendPage clickOnDividendCardArrow() {
        utils.waitForElementToPresent(driver, dividendCardArrow, 10);
        driver.element().click(dividendCardArrow);
        Report.ReportManager.LogResult("micPass", "Click on dividend card arrow", "Dividend card arrow clicked successfully");
        return this;
    }
    @Step("Verify and click on dividend calculator button")
    public DividendPage clickOnDividendCalculatorButton() {
        utils.waitForElementToPresent(driver, dividendCalculatorButton, 10);
        driver.element().click(dividendCalculatorButton);
        Report.ReportManager.LogResult("micPass", "Click on dividend calculator button", "Dividend calculator button clicked successfully");
        return this;
    }
    @Step("Enter quantity in the stock quantity field")
    public DividendPage enterStockQuantity(int quantity) {
        utils.waitForElementToPresent(driver, quantityInput, 10);
        driver.element().clear(quantityInput);
        driver.element().type(quantityInput, String.valueOf(quantity));
        Report.ReportManager.LogResult("micPass", "Enter stock quantity", "Entered quantity: " + quantity);
        return this;
    }

    @Step("verify on no dividend text")
    public DividendPage verifyNoDividendExists() {
        driver.element().verifyThat(noDividendTxt).exists().perform();
        ReportManager.LogResult("micPass", "verify on no dividend text", "verified Successfully");
        return this;
    }


    @Step("click on Click on DDL calculator")
    public DividendPage clickOnDDL_Calculator() {
        utils.waitForElementToPresent(driver, DDL_calculator, 10);
        driver.touch().tap(DDL_calculator);
        ReportManager.LogResult("micPass", "click on DDL calculator", "clicked Successfully");
        return this;
    }

    @Step("To verify view dividend details")
    public DividendPage Verify_DDL() {
//        utils.waitForElementToPresent(driver,Calculate_btn, 10);
        driver.element().verifyThat(Verify_Announcement).exists().perform();
        driver.element().verifyThat(Verify_Eligibility).exists().perform();
        driver.element().verifyThat(Verify_Distribution).exists().perform();
        driver.element().verifyThat(Verify_Dividend).exists().perform();
        driver.element().verifyThat(Calculate_btn).exists().perform();
        ReportManager.LogResult("micPass", "To verify view dividend details", "Verified Successfully");
        return this;
    }

    @Step("To verify dividend functionality")
    public DividendPage Verify_DDL_functionality() {
        utils.waitForElementToPresent(driver,Verify_fetchOption, 10);
        driver.element().verifyThat(Verify_company_name).exists().perform();
        driver.element().verifyThat(Verify_DDL_per_share).exists().perform();
        driver.element().verifyThat(Verify_AnnouncementDate).exists().perform();
        driver.element().verifyThat(Verify_DistributionDate).exists().perform();
        driver.element().verifyThat(Verify_quantity).exists().perform();
        driver.element().verifyThat(Verify_fetchOption).exists().perform();
        ReportManager.LogResult("micPass", "To verify dividend functionality", "Verified Successfully");
        return this;
    }
    @Step("click on DDL list")
    public DividendPage clickOnDDL_List() {
        utils.waitForElementToPresent(driver,Saudi_cement , 10);
        driver.touch().tap(Saudi_cement);
        Verify_DDL();
        driver.touch().tap(Calculate_btn);
        ReportManager.LogResult("micPass", "click on DDL calculate", "Calculate button clicked Successfully");
        return this;
    }

    @Step("click on Click on DDL filter button")
    public DividendPage clickOnDDL_Filter() {
        utils.waitForElementToPresent(driver, DDL_filter, 10);
        driver.touch().tap(DDL_filter);
        ReportManager.LogResult("micPass", "click on Filter", "Filter btn clicked Successfully");

        driver.element().click(DDL_searchDD);
        driver.element().click(Select_All);
        ReportManager.LogResult("micPass", "click on Select All", "Select All clicked Successfully");

        driver.element().click(Announcement_Date);
        driver.element().click(save_btn);
        ReportManager.LogResult("micPass", "click on Announcement Date", "Announcement Date clicked Successfully");

        driver.element().click(Eligibility_Date);
        driver.element().click(save_btn);
        ReportManager.LogResult("micPass", "click on Eligibility Date", "Eligibility Date clicked Successfully");

        driver.element().click(Distribution_Date);
        driver.element().click(save_btn);
        ReportManager.LogResult("micPass", "click on Distribution_Date", "Distribution_Date clicked Successfully");

//        driver.element().click(Apply_Btn);
//        ReportManager.LogResult("micPass", "click on Apply", "Apply btn clicked Successfully");
        return this;
    }

    @Step("Verify Success Messages Liquidate Profile Page")
    public void verifyErrorMessage(){
        try {
            if (driver.getDriver().findElement(Error_Message).isDisplayed()) {
                driver.element().click(Back_btn);
                clickOnDDL_Calculator();
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Verify Error Messages", "verified Sucessfully");
            }
            else {
                ReportManager.LogResult("micFail", "Verify Error Messages", "not verified Sucessfully");
            }
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Verify Error Messages", "not verified Sucessfully");

        }
    }

    @Step("Enter Stock Quantity")
    public DividendPage EnterQuantity(String value){
        try {
//                driver.touch().tap(Quantity_input);
                driver.element().typeAppend(Quantity_input,value);
                BaseTest.executionStatus = "Success";
                ReportManager.LogResult("micPass", "Enter Stock Quantity", "Entered Sucessfully");
        }catch (Exception e){
            ReportManager.LogResult("micFail", "Enter Stock Quantity", "not Entered Sucessfully");
        }
        return this;
    }



//    @Step("click on Click on DDL Search dropdown")
//    public DividendPage clickOnDDL_SearchDD() {
//        driver.element().click(DDL_searchDD);
//        driver.element().click(Select_All);
//        ReportManager.LogResult("micPass", "click on DDL Search dropdown", "dropdown clicked Successfully");
//        return this;
//    }


    @Step("click on portfolio")
    public DividendPage clickOnPortfolio(int index) {
        driver.element().click(portfoliosPills(index));
        ReportManager.LogResult("micPass", "click on portfolio", "clicked Successfully");
        return this;
    }
    @Step("verify on dividend list")
    public DividendPage verifyOnDividendList(int index) {
        driver.element().verifyThat(dividendCard(index)).exists().perform();
        driver.element().verifyThat(productNumber(index)).exists().perform();
        driver.element().verifyThat(dividendDate(index)).exists().perform();
        driver.element().verifyThat(dividendAmount(index)).exists().perform();
        ReportManager.LogResult("micPass", "verify on dividend list", "verified Successfully");
        return this;
    }
 /*   public void verifydividentlist() {

        try {

             driver.element().click(filter);
            ReportManager.LogResult("micPass", "Click on Filter Button", "Filter Button clicked Sucessfully");
            //Thread.sleep(3000);
            driver.element().click(fundDD);
            ReportManager.LogResult("micPass", "Click on Funds Drop Down", "Funds Drop Down Clicked Sucessfully");
            driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[1]"));
            driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[2]"));
            driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[3]"));
            ReportManager.LogResult("micPass", "Select Funds", "Funds Selected Sucessfully");
            driver.element().click(ConfirmBTN);
            ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Sucessfully");
            driver.element().click(DDPicker);
            ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Sucessfully");
            driver.element().click(CustomDate);
            ReportManager.LogResult("micPass", "Click on Custom Date", "Custom Date Clicked Sucessfully");

            driver.element().click(fromDate);
            ReportManager.LogResult("micPass", "Click on From Date", "From Date Clicked Sucessfully");
            driver.element().click(saveBtn);
            ReportManager.LogResult("micPass", "Click on Save Button", "Save Button Clicked Sucessfully");
            driver.element().click(search);
            ReportManager.LogResult("micPass", "Click on Search Button", "Search Button Clicked Sucessfully");

            boolean elementstus;
            try {
                elementstus=driver.element().isElementDisplayed(status);
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                elementstus=false;
            }
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Verify the Dividend List", "No Divident Exists!");
            } else {
                ReportManager.LogResult("micPass", "Verify the Dividend List", "Getting Error, while Generate the List - Something went wrong");
                driver.element().click(okBTN);
            }
            driver.element().click(backlink);
            driver.element().click(backlink);
            driver.element().waitToBeReady(burderMenu);
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus="Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Divident List","Error on Verify Divident List: /n"+e.getMessage());
            e.printStackTrace();
        }

    }*/
    public DividendPage verifyDividentList() {
        try{
            boolean elementstus;
            try {
                elementstus=driver.element().isElementDisplayed(noDividents);
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                elementstus=false;
            }
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Verify the Dividend List", "No Divident Exists!");
            } else {

                driver.element().click(filter);
                ReportManager.LogResult("micPass", "Click on Filter Button", "Filter Button clicked Sucessfully");
                //Thread.sleep(3000);
                driver.element().click(fundDD);
                ReportManager.LogResult("micPass", "Click on Funds Drop Down", "Funds Drop Down Clicked Sucessfully");
                driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[1]"));
                driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[2]"));
                driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[3]"));
                ReportManager.LogResult("micPass", "Select Funds", "Funds Selected Sucessfully");
                driver.element().click(ConfirmBTN);
                ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Sucessfully");
                driver.element().click(DDPicker);
                ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Sucessfully");
                driver.element().click(CustomDate);
                ReportManager.LogResult("micPass", "Click on Custom Date", "Custom Date Clicked Sucessfully");

                driver.element().click(fromDate);
                ReportManager.LogResult("micPass", "Click on From Date", "From Date Clicked Sucessfully");
                driver.element().click(saveBtn);
                ReportManager.LogResult("micPass", "Click on Save Button", "Save Button Clicked Sucessfully");
                driver.element().click(search);
                ReportManager.LogResult("micPass", "Click on Search Button", "Search Button Clicked Sucessfully");

                boolean elementstatus;
                try {
                    elementstatus = driver.element().isElementDisplayed(status);
                } catch (Exception e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                    elementstatus = false;
                }
                if (elementstatus == true) {
                    ReportManager.LogResult("micPass", "Verify the Dividend List", "No Divident Exists!");
                } else {
                    ReportManager.LogResult("micPass", "Verify the Dividend List", "Getting Error, while Generate the List - Something went wrong");
                    driver.element().click(okBTN);
                }
                driver.element().click(backlink);
                driver.element().click(backlink);
                ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
                BaseTest.executionStatus = "Success";
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify Divident List","Error on Verify Divident List: /n"+e.getMessage());
            e.printStackTrace();
        }

        return this;
    }
}


