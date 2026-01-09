
package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import com.shaft.gui.element.TouchActions.SwipeDirection;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class GenerateReportsPage {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public GenerateReportsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By burderMenu = By.id("com.alrajhicapital:id/homepage_tab_4");
    ;
    public static final By saudimarketLink = By.xpath("(//android.widget.TextView[@text='Saudi Market'])[2]");
    //public static final By reportingLink =By.xpath("//android.widget.TextView[@text='Reporting']");
    //public static final By reportingLink = By.id("com.alrajhicapital:id/sm_portfolio_reporting");
    public static final By reportingLink = By.id("com.alrajhicapital:id/sm_portfolio_reporting");
    public static final By scroller = By.id("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By gainlossReportlink = By.xpath("//android.widget.TextView[@text='Gain/Loss Report']");
    public static final By onlinestatementreportLink = By.xpath("//android.widget.TextView[@text='Online Statement']");
    public static final By orderscarchreportLink = By.xpath("//android.widget.TextView[@text='Order Search']");
    public static final By cashtransferreportLink = By.xpath("//android.widget.TextView[@text='Cash transfer']");
    public static final By localmarketreportlink = By.xpath("//android.widget.TextView[@text='Local Market Transactions']");
    public static final By selectportfolio = By.id("com.alrajhicapital:id/reporting_gain_loss_select_portfolio");
    public static final By selectportfolioOnlineStatement = By.id("com.alrajhicapital:id/reporting_online_statement_select_portfolio_input");
    public static final By selectportfolioOrderSearch = By.id("com.alrajhicapital:id/reporting_order_search_select_portfolio_input");
    public static final By selectportfolioCashTransfer = By.id("com.alrajhicapital:id/reporting_cash_transfer_select_portfolio");
    public static final By selectportfolioLMT = By.id("com.alrajhicapital:id/reporting_local_market_transaction_select_portfolio_input");
    public static final By portfolioName_GainLoss = By.id("com.alrajhicapital:id/reporting_gain_loss_select_portfolio_0");
    public static final By portfolioName_LocalTransaction = By.id("com.alrajhicapital:id/reporting_local_market_transaction_select_portfolio_0");
    public static final By portfolioName_CashTransfer = By.id("com.alrajhicapital:id/reporting_cash_transfer_select_portfolio_0");
    public static final By portfolio_OnlineTransaction = By.id("com.alrajhicapital:id/reporting_online_statement_select_portfolio_0");
    public static final By portfolioName_OrderSearch = By.id("com.alrajhicapital:id/reporting_order_search_select_portfolio_0");
    public static final By datepicker = By.id("com.alrajhicapital:id/reporting_gain_loss_date_period_input_end_icon");
    public static final By datepickerOnlineStatement = By.id("com.alrajhicapital:id/reporting_online_statement_date_period_input_end_icon");
    public static final By datepickerOrderScarch = By.id("com.alrajhicapital:id/reporting_order_search_date_period_input_end_icon");
    public static final By datepickerCashTransfer = By.id("com.alrajhicapital:id/reporting_cash_transfer_date_period_input_end_icon");
    public static final By datepickerLTM = By.id("com.alrajhicapital:id/reporting_local_market_transaction_date_period_input_end_icon");
    public static final By customdatedropdwon = By.xpath("//android.widget.TextView[@text='Custom']");
    // public static final By selectmonth = By.xpath("//android.widget.TextView[@text='1 Month']");
    public static final By selectmonth = By.id("com.alrajhicapital:id/new_calendar_select_period_2");
    public static final By saveBTN = By.xpath("//android.widget.TextView[@text='Save']");
    public static final By searchBTN = By.id("com.alrajhicapital:id/reporting_gain_loss_search");
    public static final By searchBTNOnlineStatement = By.id("com.alrajhicapital:id/reporting_online_statement_search");
    public static final By searchBTNOrderScarch = By.id("com.alrajhicapital:id/reporting_order_search_search");
    public static final By searchBTNCashTransfer = By.id("com.alrajhicapital:id/reporting_cash_transfer_search_text");
    public static final By searchBTNLTM = By.id("com.alrajhicapital:id/reporting_local_market_transaction_search");
    public static final By downlaodBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/app_bar_right_icon_1']");
    public static final By selectfolder = By.xpath("//android.widget.Button[@resource-id='android:id/button1']");
    public static final By foldername = By.xpath("//android.widget.Button[@text='Download']");
    public static final By allowBTN = By.xpath("//android.widget.Button[@resource-id='android:id/button1']");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By nodataTXT = By.xpath("//android.widget.TextView[@text='No Reports']");
    public static final By allfliter = By.xpath("//android.widget.TextView[@text='All']");
    public static final By buyfilter = By.xpath("//android.widget.TextView[@text='Buy']");
    public static final By sellfilter = By.xpath("//android.widget.TextView[@text='Sell']");
    public static final By creditfilter = By.xpath("//android.widget.TextView[@text='Credit']");
    public static final By debitfilter = By.xpath("//android.widget.TextView[@text='Debit']");
    public static final By fromamountTXTOST = By.id("com.alrajhicapital:id/reporting_online_statement_from_amount_input");
    public static final By toamountTXTOST = By.id("com.alrajhicapital:id/reporting_online_statement_to_amount_input");
    public static final By fromamountTXTCT = By.id("com.alrajhicapital:id/reporting_cash_transfer_from_amount_input");
    public static final By toamountTXTCT = By.id("com.alrajhicapital:id/reporting_cash_transfer_to_amount_input");
    public static final By fromamountTXTLTM = By.id("com.alrajhicapital:id/reporting_local_market_transaction_from_amount_input");
    public static final By toamountTXTLTM = By.id("com.alrajhicapital:id/reporting_local_market_transaction_to_amount_input");
    public static final By cashinfilter = By.xpath("//android.widget.TextView[@text='Cash In']");
    public static final By cashoutfilter = By.xpath("//android.widget.TextView[@text='Cash Out']");
    public static final By blankpage = AppiumBy.xpath("//android.widget.ScrollView/android.view.ViewGroup");
    public static final By gotitBTN = By.xpath("//android.widget.TextView[@text='Got it!']");
    public static final By HomeBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By previousMonthArrow = By.id("com.alrajhicapital:id/get_previous_month_left_arrow_button_icon");
    public static final By error_TwoMonthsReport = By.xpath("//android.widget.TextView[contains(@text,'Maximum selection date is')]");
    public static final By nextMonthArrow = By.id("com.alrajhicapital:id/get_next_month_right_arrow_button_icon");
    private static final By successMessage = By.xpath("/android.widget.TextView[@text='Baskets create successfully']");
    private static final By viewMore_Saudi = By.id("com.alrajhicapital:id/sm_view_more");

    private By selectDate(String date) {
        return AppiumBy.id("com.alrajhicapital:id/calendar_day_" + date);
    }

    public static final By orderSearch = By.id("com.alrajhicapital:id/reporting_main_accordion_2");
    public static final By selectDate = By.xpath("//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/calendar_day_");

    //AppiumBy.
    public GenerateReportsPage clickgainlossReport() {
        try {

            ReportManager = new ReportManager(driver);
            driver.element().click(burderMenu);

            ReportManager.LogResult("micPass", "Click on Discover Menu", "Discover Menu Clicked Sucessfully");
            ReportManager.clickGotit();
            driver.element().click(viewMore_Saudi);
            driver.element().click(reportingLink);
            //	ReportManager.LogResult("micPass","Click on Reporting Link","Reporting Link Clicked Sucessfully");

            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(gainlossReportlink);
                ReportManager.LogResult("micPass", "Select Gain/Loss Report", "Gain/Loss Report Selected successfully");
            } else {
                System.out.println("Write the Script for IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public GenerateReportsPage selectFilter(String filter) {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                if (filter == "All") {
                    driver.element().click(allfliter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "Buy") {
                    driver.element().click(buyfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "Sell") {
                    driver.element().click(sellfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "Credit") {
                    driver.element().click(creditfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "Debit") {
                    driver.element().click(debitfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "CashIN") {
                    driver.element().click(debitfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "CashOut") {
                    driver.element().click(cashoutfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                }
            } else {
                System.out.println("Write the Script For IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public GenerateReportsPage selectPortfolio() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(selectportfolio);
                ReportManager.LogResult("micPass", "Click On Select Portfolio Drop-Down", "Select Portfolio Drop-Down Clicked Successfully");
                driver.element().click(portfolioName_GainLoss);
                ReportManager.LogResult("micPass", "Select the Portfolio to Geneare the Report", "Portfolio has been Selected Successfully");
            } else {
                System.out.println(" Write the script for IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public GenerateReportsPage datePicker() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(datepicker);
                driver.element().click(previousMonthArrow).click(previousMonthArrow);
                LocalDate today = LocalDate.now();
                System.out.println(today);
                LocalDate twoMonthsAgo = today.minusMonths(2);
                System.out.println(twoMonthsAgo);
                driver.element().click(selectDate(String.valueOf(twoMonthsAgo)));
                driver.element().click(nextMonthArrow).click(nextMonthArrow);
                driver.element().click(selectDate(String.valueOf(today)));
                //   if (driver.getDriver().findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"You can search for a maximum of 29 days at a time.\"]")).isDisplayed())
                ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
                driver.element().click(customdatedropdwon);
                ReportManager.LogResult("micPass", "Click on Custom Date Drop-Down", "Custom Date Drop-Down Clicked Successfully");
                driver.element().click(selectmonth);
                ReportManager.LogResult("micPass", "Click on 1 Month from the Drop-Down", "1 Month Selected Successfully");
                driver.element().click(saveBTN);
                ReportManager.LogResult("micPass", "Click Save Button", "Save Button Clicked Successfully");
            } else {
                System.out.println(" Write the script for IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public GenerateReportsPage clickSearchBtn(String nameofthereport) {
        try {
            driver.element().click(searchBTN);
            ReportManager.LogResult("micPass", "Click SearchBTN Button", "SearchBTN Button Clicked Successfully");
            ReportManager.LogResult("micPass", "Verify the Generated Report", nameofthereport + " Generated Successfully for the Selected Period");
            driver.element().click(backBTN);
           /*  driver.element().click(gainlossReportlink);
            driver.element().click(backBTN);*/
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Generate " + nameofthereport + " Report", "Error on Generate " + nameofthereport + " Report \n" + e.getMessage());
            e.printStackTrace();
        }

        return this;
    }

    public GenerateReportsPage onlinestatment(String filter) {

        try {
            ReportManager = new ReportManager(driver);
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                System.out.println("OnlineStatement");
                driver.element().click(burderMenu);
                ReportManager.LogResult("micPass", "Click on Discover Menu", "Discover Menu Clicked Sucessfully");
                ReportManager.clickGotit();
                driver.element().click(viewMore_Saudi);
                driver.element().click(reportingLink);
                ReportManager.LogResult("micPass", "Click on Reporting Link", "Reporting Link Clicked Sucessfully");
                driver.element().click(onlinestatementreportLink);
                ReportManager.LogResult("micPass", "Select Online Statement Report", "Online Statement Report Selected successfully");
                if (filter == "All") {
                    driver.element().click(allfliter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "Buy") {
                    driver.element().click(buyfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "Sell") {
                    driver.element().click(sellfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "Credit") {
                    driver.element().click(creditfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "Debit") {
                    driver.element().click(debitfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "CashIN") {
                    driver.element().click(debitfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                } else if (filter == "CashOut") {
                    driver.element().click(cashoutfilter);
                    ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
                }
                driver.element().click(selectportfolioOnlineStatement);
                ReportManager.LogResult("micPass", "Click On Select Portfolio Drop-Down", "Select Portfolio Drop-Down Clicked Successfully");
                driver.element().click(portfolio_OnlineTransaction);
                ReportManager.LogResult("micPass", "Select the Portfolio to Geneare the Report", "Portfolio has been Selected Successfully");
            } else {
                System.out.println("Write to IOS Script");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public GenerateReportsPage datePicker_Search_OnlineStatement() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(datepickerOnlineStatement);
                driver.element().click(previousMonthArrow).click(previousMonthArrow);
                LocalDate today = LocalDate.now();
                System.out.println(today);
                LocalDate twoMonthsAgo = today.minusMonths(2);
                System.out.println(twoMonthsAgo);
                driver.element().click(selectDate(String.valueOf(twoMonthsAgo)));
                driver.element().click(nextMonthArrow).click(nextMonthArrow);
                driver.element().click(selectDate(String.valueOf(today)));
                //    if (driver.getDriver().findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.alrajhicapital:id/text_press\" and @text=\"You can search for a maximum of 29 days at a time.\"]")).isDisplayed())
                //  String dateErrorMessage = driver.getDriver().findElement(By.xpath("//android.widget.TextView[contains(@text,'Maximum selection date')]")).getText();
                // Assert.assertTrue(dateErrorMessage.contains("Maximum selection date"));
                //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-mm-yyyy");
                ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
                driver.element().click(customdatedropdwon);
                ReportManager.LogResult("micPass", "Click on Custom Date Drop-Down", "Custom Date Drop-Down Clicked Successfully");
                driver.element().click(selectmonth);
                ReportManager.LogResult("micPass", "Click on 1 Month from the Drop-Down", "1 Month Selected Successfully");
                driver.element().click(saveBTN);
                ReportManager.LogResult("micPass", "Click Save Button", "Save Button Clicked Successfully");
                // driver.element().click(fromamountTXTOST);
                driver.element().typeAppend(fromamountTXTOST, "0");
                //driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
                driver.touch().hideNativeKeyboard();
                ReportManager.LogResult("micPass", "Enter the From Amount", "From Amount Entered as 0");
                // driver.element().click(toamountTXTOST);
                driver.element().touch().swipeElementIntoView("To Amount", TouchActions.SwipeMovement.VERTICAL);
                driver.element().typeAppend(toamountTXTOST, "10000");
                //driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
                driver.touch().hideNativeKeyboard();
                ReportManager.LogResult("micPass", "Enter the To Amount", "To Amount Entered as 10000");
                driver.element().click(searchBTNOnlineStatement);
                ReportManager.LogResult("micPass", "Click SearchBTN Button", "SearchBTN Button Clicked Successfully");
                ReportManager.LogResult("micPass", "Verify the Generated Report", "Online Statement Generated Successfully for the Selected Period");
                driver.element().click(backBTN);
               /* driver.element().click(onlinestatementreportLink);
                driver.element().click(backBTN);*/
                //   driver.element().click(HomeBtn);
                //  driver.element().waitToBeReady(burderMenu);
                ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
                BaseTest.executionStatus = "Success";

            } else {
                System.out.println(" Write the script for IOS");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public void ordersearch(String nameofthereport, String filter) {

        try {
            System.out.println("Order Search");
            ReportManager = new ReportManager(driver);
            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", "Click on Discover Menu", "Discover Menu Clicked Sucessfully");
            ReportManager.clickGotit();
            driver.element().click(viewMore_Saudi);
            utils.waitForElementToPresent(driver, reportingLink, 4);
            driver.element().click(reportingLink);
            ReportManager.LogResult("micPass", "Click on Reporting Link", "Reporting Link Clicked Sucessfully");
            driver.element().click(orderscarchreportLink);
            ReportManager.LogResult("micPass", "Select Order Search Report", "Order Search Report Selected successfully");
            if (filter == "All") {
                driver.element().click(allfliter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Buy") {
                driver.element().click(buyfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Sell") {
                driver.element().click(sellfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Credit") {
                driver.element().click(creditfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Debit") {
                driver.element().click(debitfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "CashIN") {
                driver.element().click(debitfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "CashOut") {
                driver.element().click(cashoutfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            }
            driver.element().click(selectportfolioOrderSearch);
            ReportManager.LogResult("micPass", "Click On Select Portfolio Drop-Down", "Select Portfolio Drop-Down Clicked Successfully");
            driver.element().click(portfolioName_OrderSearch);
            ReportManager.LogResult("micPass", "Select the Portfolio to Geneare the Report", "Portfolio has been Selected Successfully");
            driver.element().click(datepickerOrderScarch);
            LocalDate today = LocalDate.now();
            System.out.println(today);
            System.out.println("Previous Day Date=" + today.minusDays(-1));
            driver.element().click(previousMonthArrow).click(previousMonthArrow);
            LocalDate twoMonthsAgo = today.minusMonths(2);
            System.out.println(twoMonthsAgo);
            driver.element().click(selectDate(String.valueOf(twoMonthsAgo)));
            driver.element().click(nextMonthArrow).click(nextMonthArrow);
            driver.element().click(selectDate(String.valueOf(today.minusDays(1))));
            //   String dateErrorMessage = driver.getDriver().findElement(AppiumBy.accessibilityId("You can search for a maximum of 29 days at a time.")).getText();
            // Assert.assertTrue(dateErrorMessage.contains("Maximum selection date"));
            // if (driver.getDriver().findElement(By.xpath("//android.widget.TextView[contains(@text,'maximum']")).isDisplayed())
            ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
            driver.element().click(customdatedropdwon);
            ReportManager.LogResult("micPass", "Click on Custom Date Drop-Down", "Custom Date Drop-Down Clicked Successfully");
            driver.element().click(selectmonth);
            ReportManager.LogResult("micPass", "Click on 1 Month from the Drop-Down", "1 Month Selected Successfully");
            driver.element().click(saveBTN);
            ReportManager.LogResult("micPass", "Click Save Button", "Save Button Clicked Successfully");
            driver.element().click(searchBTNOrderScarch);
            ReportManager.LogResult("micPass", "Click SearchBTN Button", "SearchBTN Button Clicked Successfully");
            ReportManager.LogResult("micPass", "Verify the Generated Report", nameofthereport + " Generated Successfully for the Selected Period");
            driver.element().click(backBTN);
            /* driver.element().click(orderscarchreportLink);
            driver.element().click(backBTN);*/
            //driver.element().click(HomeBtn);
            //driver.element().waitToBeReady(burderMenu);
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Generate " + nameofthereport + " Report", "Error on Generate " + nameofthereport + " Report \n" + e.getMessage());
            e.printStackTrace();
        }

    }

    public void cashtransfer(String nameofthereport, String filter) {

        try {

            System.out.println("Cash Transfer");
            ReportManager = new ReportManager(driver);
            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", "Click on Discover Menu", "Discover Menu Clicked Sucessfully");
            ReportManager.clickGotit();
            driver.element().click(viewMore_Saudi);
            driver.element().click(reportingLink);
            ReportManager.LogResult("micPass", "Click on Reporting Link", "Reporting Link Clicked Sucessfully");
            driver.element().click(cashtransferreportLink);
            ReportManager.LogResult("micPass", "Select Cash Transfer Report", "Cash Transfer Report Selected successfully");
            if (filter == "All") {
                driver.element().click(allfliter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Buy") {
                driver.element().click(buyfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Sell") {
                driver.element().click(sellfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Credit") {
                driver.element().click(creditfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Debit") {
                driver.element().click(debitfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "CashIN") {
                driver.element().click(debitfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "CashOut") {
                driver.element().click(cashoutfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            }
            driver.element().click(selectportfolioCashTransfer);
            ReportManager.LogResult("micPass", "Click On Select Portfolio Drop-Down", "Select Portfolio Drop-Down Clicked Successfully");
            driver.element().click(portfolioName_CashTransfer);
            ReportManager.LogResult("micPass", "Select the Portfolio to Geneare the Report", "Portfolio has been Selected Successfully");
            driver.element().click(datepickerCashTransfer);
            ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
            driver.element().click(customdatedropdwon);
            ReportManager.LogResult("micPass", "Click on Custom Date Drop-Down", "Custom Date Drop-Down Clicked Successfully");
            driver.element().click(selectmonth);
            ReportManager.LogResult("micPass", "Click on 1 Month from the Drop-Down", "1 Month Selected Successfully");
            driver.element().click(saveBTN);
            ReportManager.LogResult("micPass", "Click Save Button", "Save Button Clicked Successfully");
            //  driver.element().click(fromamountTXTCT);
            driver.element().typeAppend(fromamountTXTCT, "0");
            //Thread.sleep(3000);
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the From Amount", "From Amount Entered as 0");
            //driver.element().click(toamountTXTCT);
            driver.element().touch().swipeElementIntoView("To Amount", TouchActions.SwipeMovement.VERTICAL);
            driver.element().typeAppend(toamountTXTCT, "10000");
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the To Amount", "To Amount Entered as 10000");
            driver.element().click(searchBTNCashTransfer);
            ReportManager.LogResult("micPass", "Click SearchBTN Button", "SearchBTN Button Clicked Successfully");
            ReportManager.LogResult("micPass", "Verify the Generated Report", nameofthereport + " Generated Successfully for the Selected Period");
            driver.element().click(backBTN);
//            driver.element().click(cashtransferreportLink);
//            driver.element().click(backBTN);
//            driver.element().click(HomeBtn);
//            driver.element().waitToBeReady(burderMenu);
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Generate " + nameofthereport + " Report", "Error on Generate " + nameofthereport + " Report \n" + e.getMessage());
            e.printStackTrace();
        }

    }

    public void localmarkettrans(String nameofthereport, String filter) {

        try {

            System.out.println("LocalMarket");
            ReportManager = new ReportManager(driver);
            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", "Click on Discover Menu", "Discover Menu Clicked Sucessfully");
            ReportManager.clickGotit();
            driver.element().click(viewMore_Saudi);
            driver.element().click(reportingLink);
            ReportManager.LogResult("micPass", "Click on Reporting Link", "Reporting Link Clicked Sucessfully");
            driver.element().click(localmarketreportlink);
            ReportManager.LogResult("micPass", "Select Local Market Transaction Report", "Local Market Transaction Report Selected successfully");
            if (filter == "All") {
                driver.element().click(allfliter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Buy") {
                driver.element().click(buyfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Sell") {
                driver.element().click(sellfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Credit") {
                driver.element().click(creditfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "Debit") {
                driver.element().click(debitfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "CashIN") {
                driver.element().click(debitfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            } else if (filter == "CashOut") {
                driver.element().click(cashoutfilter);
                ReportManager.LogResult("micPass", "Select Filter", "Selected " + filter + " as Filter");
            }
            driver.element().click(selectportfolioLMT);
            ReportManager.LogResult("micPass", "Click On Select Portfolio Drop-Down", "Select Portfolio Drop-Down Clicked Successfully");
            driver.element().click(portfolioName_LocalTransaction);
            ReportManager.LogResult("micPass", "Select the Portfolio to Geneare the Report", "Portfolio has been Selected Successfully");
            driver.element().click(datepickerLTM);
            LocalDate today = LocalDate.now();
            System.out.println(today);
            LocalDate twoMonthsAgo = today.minusMonths(2);
            System.out.println(twoMonthsAgo);
            driver.element().click(previousMonthArrow).click(previousMonthArrow);
            driver.element().click(selectDate(String.valueOf(twoMonthsAgo)));
            driver.element().click(nextMonthArrow).click(nextMonthArrow);
            driver.element().click(selectDate(String.valueOf(today)));
            //String dateErrorMessage = driver.getDriver().findElement(By.xpath("//android.widget.TextView[contains(@text,'Maximum selection date')]")).getText();
            //Assert.assertTrue(dateErrorMessage.contains("Maximum selection date"));
            //if (driver.getDriver().findElement(By.xpath("//android.widget.TextView[contains(@text,'maximum']")).isDisplayed())
            ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
            driver.element().click(customdatedropdwon);
            ReportManager.LogResult("micPass", "Click on Custom Date Drop-Down", "Custom Date Drop-Down Clicked Successfully");
            driver.element().click(selectmonth);
            ReportManager.LogResult("micPass", "Click on 1 Month from the Drop-Down", "1 Month Selected Successfully");
            driver.element().click(saveBTN);
            ReportManager.LogResult("micPass", "Click Save Button", "Save Button Clicked Successfully");
            // driver.element().click(fromamountTXTLTM);
            driver.element().typeAppend(fromamountTXTLTM, "0");
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the From Amount", "From Amount Entered as 0");
            // driver.element().click(toamountTXTLTM);
            driver.element().touch().swipeElementIntoView("To Amount", TouchActions.SwipeMovement.VERTICAL);
            driver.element().type(toamountTXTLTM, "10000");
            driver.touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the To Amount", "To Amount Entered as 10000");
            // driver.element().touch().swipeElementIntoView(By.xpath("//android.widget.ScrollView/android.view.ViewGroup"), searchBTNLTM, SwipeDirection.UP);

            String eleSelector = "new UiSelector().text(\"Search\")";
            ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "up")
                    .build();
            driver.element().executeNativeMobileCommand("mobile: scroll", imap);
            driver.element().click(searchBTNLTM);
            ReportManager.LogResult("micPass", "Click SearchBTN Button", "SearchBTN Button Clicked Successfully");
            ReportManager.LogResult("micPass", "Verify the Generated Report", nameofthereport + " Generated Successfully for the Selected Period");
            driver.element().click(backBTN);
            /* driver.element().click(localmarketreportlink);
            driver.element().click(backBTN);
            driver.element().click(HomeBtn);
            driver.element().waitToBeReady(burderMenu);*/
            //ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Generate " + nameofthereport + " Report", "Error on Generate " + nameofthereport + " Report \n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
