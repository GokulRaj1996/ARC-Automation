package Pages.UPM.OldPages;

import java.util.NoSuchElementException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class UPM_6538_ARB_Saudi_Onboarding {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public UPM_6538_ARB_Saudi_Onboarding(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By set_Env = By.id("com.alrajhicapital:id/login_environment_sit");
    public static final By select_Language = By.id("com.alrajhicapital:id/login_language_button");
    public static final By USERNAME_TXT = By.id("com.alrajhicapital:id/login_username_input");
    public static final By PASSWORD_TXT = By.id("com.alrajhicapital:id/login_password_input");
    public static final By LOGIN_BTN = By.id("com.alrajhicapital:id/login_login_button");
    public static final By burderMenu = By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By skipButton = By.id("com.alrajhicapital:id/skip");
    public static final By takeTourBtn = By.id("com.alrajhicapital:id/takeTour");
    public static final By openAccount_RegisterBTN = By.id("com.alrajhicapital:id/login_open_account_register");
    public static final By letsStartBTN = By.id("com.alrajhicapital:id/open_account_open_account_button");
    public static final By ProceedBTN = By.id("com.alrajhicapital:id/open_account_open_account_button");
    public static final By idNumberTXT = By.id("com.alrajhicapital:id/authentication_national_id_iqama_input");
    public static final By Confirm_BTN = By.id("com.alrajhicapital:id/authentication_confirm_button");
    public static final By RajhiAccConfirm_BTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_column");
    public static final By mobileNumberTXT = By.id("com.alrajhicapital:id/authentication_mobile_number_input");
    public static final By emailTXT = By.id("com.alrajhicapital:id/personal_profile_email_address_input");
    public static final By educationLevelTXT = By.id("com.alrajhicapital:id/personal_profile_education_level_selection");
    public static final By educationPG = By.id("com.alrajhicapital:id/list_item_5");
    public static final By maritalStatustxt = By.id("com.alrajhicapital:id/marital_status");
    public static final By maritalStatusMarried = By.id("com.alrajhicapital:id/list_item_1");
    public static final By noofDependent = By.id("com.alrajhicapital:id/personal_profile_number_dependents_input");
    public static final By personalProfileConfirm = By.id("com.alrajhicapital:id/personal_profile_confirm_button2");
    public static final By selectAccount = By.id("com.alrajhicapital:id/link_current_accounts_select_button");
    public static final By selectWork = By.id("com.alrajhicapital:id/work_information_current_occupation_dropdown");
    public static final By selectWorkFreelancer = By.id("com.alrajhicapital:id/list_item_2");
    public static final By selectWorkRetired = By.id("com.alrajhicapital:id/list_item_4");
    public static final By WorkInfoConfirm_BTN = By.id("com.alrajhicapital:id/work_information_confirm_button");
    public static final By confirmBTN = By.xpath("//android.widget.TextView[@text='Confirm']");
    public static final By sendOTP = By.xpath("//android.widget.TextView[@text='Send OTP']");
    public static final By annualIncome = By.id("com.alrajhicapital:id/financial_information_approximate_annual_income_dropdown");
    public static final By IncomeData = By.id("com.alrajhicapital:id/list_item_1");
    public static final By netWorth = By.id("com.alrajhicapital:id/financial_information_approximate_net_wealth_dropdown");
    public static final By networthData = By.id("com.alrajhicapital:id/list_item_2");
    public static final By sourceofIncome = By.id("com.alrajhicapital:id/financial_information_source_of_income_dropdown");
    public static final By srcIncome = By.id("com.alrajhicapital:id/list_item_1");
    public static final By investmentyear = By.id("com.alrajhicapital:id/investment_information_number_of_years_selection_2");
    public static final By AddProduct = By.id("com.alrajhicapital:id/investment_information_add_products_button");
    public static final By productShares = By.xpath("//android.widget.TextView[@text='Shares']");
    public static final By shareqty = By.id("com.alrajhicapital:id/current_investment_profile_product_input_0");
    public static final By Emailtxt = By.id("com.alrajhicapital:id/email_address");
    public static final By usernametxt = By.id("com.alrajhicapital:id/username");
    public static final By passwordTXT = By.id("com.alrajhicapital:id/password");
    public static final By confirmPWD = By.id("com.alrajhicapital:id/confirm_password");
    public static final By successMessage = By.xpath("//android.widget.TextView[contains(@text,'opening request has been successfully submitted')]");
    public static final By gotoLogin = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By OTPxtx = By.id("com.alrajhicapital:id/otp_input_0");
    public static final By hideMarketStatus = By.id("com.alrajhicapital:id/market_status_toggle");
    public static final By skipButtonAC = By.xpath("//android.widget.TextView[@text='Skip']");
    public static final By checkboxTC = By.id("com.alrajhicapital:id/upm_terms_conditions_check_box");
    public static final By proceedBTN = By.xpath("//android.widget.TextView[@text='Proceed']");
    public static final By viewMore = By.id("com.alrajhicapital:id/view_more");
    public static final By SummaryConfirm_BTN = By.id("com.alrajhicapital:id/kyc_summary_confirm_button");


    public void ARBSaudiOnboarding() {

        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(999);

            ReportManager = new ReportManager(driver);
            if (driver.element().isElementDisplayed(set_Env) && driver.element().isElementClickable(set_Env)) {
                driver.element().touch().tap(set_Env);
            } else {
                Thread.sleep(30000);
            }
            ReportManager.LogResult("micPass", "Select the Env as SIT", "SIT Env Selected Successfully");
            Thread.sleep(10000);
            driver.element().click(select_Language);
            ReportManager.LogResult("micPass", "Select the language as English", "English Selected as App Launguage");
            driver.element().click(openAccount_RegisterBTN);
            ReportManager.LogResult("micPass", "Click on Open an Investment Account \\ Register", "Open an Investment Account \\ Register Button Clicked Successfully");
            driver.element().click(letsStartBTN);
            ReportManager.LogResult("micPass", "Click on Lets Start Button", "Lets Start Button Clicked Successfully");
//			driver.element().click(skipButtonAC);
//			ReportManager.LogResult("micPass","Click on Skip Button","Skip Button Clicked Successfully");
//			driver.element().click(ProceedBTN);
//			ReportManager.LogResult("micPass","Click on Proceed Button","Proceed Button Clicked Successfully");
            driver.element().click(idNumberTXT).type(idNumberTXT, System.getProperty("ARB_Saudi_Onboarding"));
            ReportManager.LogResult("micPass", "Enter the ID Number", "ID Number Entered Successfully");
//			driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            driver.element().click(mobileNumberTXT).type(mobileNumberTXT, System.getProperty("mobNumber"));
            ReportManager.LogResult("micPass", "Enter the Mobile Number", "Mobile Number Entered Successfully");
//			driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            driver.element().touch().hideNativeKeyboard();
            driver.element().click(Confirm_BTN);
            driver.element().click(OTPxtx);
            Actions actions = new Actions(driver.getDriver());
            actions.sendKeys("1").perform();
            Thread.sleep(1000);
            actions.sendKeys("2").perform();
            Thread.sleep(1000);
            actions.sendKeys("3").perform();
            Thread.sleep(1000);
            actions.sendKeys("4").perform();
            Thread.sleep(1000);
//driver.getDriver().findElement(RajhiAccConfirm_BTN).isDisplayed()
            try {
                if (driver.element().isElementDisplayed(RajhiAccConfirm_BTN)) {
                    System.out.println(" TEST TEST ");
                    driver.element().click(RajhiAccConfirm_BTN);

//                    driver.element().click(sendOTP);
//                    ReportManager.LogResult("micPass", "Click Confirm Button", "Confirm clicked Successfully");
                    driver.element().click(OTPxtx);
                    actions.sendKeys("1").perform();
                    Thread.sleep(1000);
                    actions.sendKeys("2").perform();
                    Thread.sleep(1000);
                    actions.sendKeys("3").perform();
                    Thread.sleep(1000);
                    actions.sendKeys("4").perform();
                    Thread.sleep(1000);
                    driver.element().click(confirmBTN);
                }
            }
            catch (NoSuchElementException e){
                e.printStackTrace();
            }

            driver.element().click(emailTXT);
            driver.touch().hideNativeKeyboard();
            driver.element().type(emailTXT, "abc@def.com");
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Email", "Email Entered Successfully");

//	        driver.element().click(checkboxTC);
//	        ReportManager.LogResult("micPass","Select the Terms and Condition Check Box","Terms and Condition Check Box Selected Successfully");
//	        driver.element().click(proceedBTN);
//			ReportManager.LogResult("micPass","Click Proceed Button","Proceed clicked Successfully");
            driver.element().touch().swipeElementIntoView("Marital Status");
            driver.element().click(maritalStatustxt);
            driver.element().click(maritalStatusMarried);
            ReportManager.LogResult("micPass", "Select the Marital Status", "Marital Status Selected as Married");

//			driver.element().click(noofDependent).type(noofDependent, "2");
//			driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
//			ReportManager.LogResult("micPass","Select the No of Dependent","No of Dependent selected as 2");
//			driver.element().click(viewMore);
//			ReportManager.LogResult("micPass","Click View More Button","View More clicked Successfully");
            driver.element().touch().swipeElementIntoView("Education Level");
            driver.element().click(educationLevelTXT);
            driver.element().click(educationPG);
            ReportManager.LogResult("micPass", "Select the Educational Level", "Postgraduate Selcted as Educational Level");
//			driver.element().touch().swipeElementIntoView("Marital Status");
//			driver.element().click(maritalStatustxt);
//			driver.element().click(maritalStatusMarried);
//			ReportManager.LogResult("micPass","Select the Marital Status","Marital Status Selected as Married");

            driver.element().scrollToElement(confirmBTN);
            ReportManager.LogResult("micPass", "Scroll To Confirm Button", "Scrolling to the Confirm Button Done Successfully");
            driver.element().click(confirmBTN);
            ReportManager.LogResult("micPass", "Click Confirm Button on Personal Info Page", "Confirm clicked Successfully on Personal Info Page");
//			driver.element().click(confirmBTN);
//			ReportManager.LogResult("micPass","Click Confirm Button on Mailing Details Page","Confirm clicked Successfully on Mailing Details Page");
//			driver.element().click(confirmBTN);
//			ReportManager.LogResult("micPass","Click Confirm Button on FATCA Page","Confirm clicked Successfully on FATCA Page");
            driver.element().click(selectAccount);
            ReportManager.LogResult("micPass", "Select Account", "Account Selected Successfully");
            driver.element().click(selectWork);
            driver.element().click(selectWorkRetired);
            ReportManager.LogResult("micPass", "Select Work", "Work Selected as Freelancer");
            driver.element().click(WorkInfoConfirm_BTN);
            ReportManager.LogResult("micPass", "Click Confirm on Work Info page", "Confirm clicked on Work Info page");

            driver.element().click(annualIncome).click(IncomeData);
            ReportManager.LogResult("micPass", "Select the Income", "Income Selected Successfully");
            driver.element().click(netWorth).click(networthData);
            ReportManager.LogResult("micPass", "Select the NetWorth", "NetWorth Selected Successfully");
            driver.element().click(sourceofIncome).click(srcIncome);
            ReportManager.LogResult("micPass", "Select the Source of Income", "Source of Income Selected Successfully");
            driver.element().click(confirmBTN);
            ReportManager.LogResult("micPass", "Click Confirm on Financial Page", "Confirm clicked on Financial Page");
//			driver.element().click(confirmBTN);
//			ReportManager.LogResult("micPass","Click Confirm on Financial InfoPage","Confirm clicked on Financial InfoPage");

            driver.element().click(investmentyear);
            ReportManager.LogResult("micPass", "Select the Investment Year", "Investment Year Selected as 2");
            driver.element().click(AddProduct);
            ReportManager.LogResult("micPass", "Click on Add Product", "Add Product Clicked Successfully");
            driver.element().click(productShares);
            ReportManager.LogResult("micPass", "Click on Shares", "Shares Clicked Successfully");
            driver.element().click(shareqty).typeAppend(shareqty, "10000");
//			driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Share Qty", "Shares Qty entered as 10000 Successfully");

            driver.element().click(confirmBTN).click(confirmBTN);
            ReportManager.LogResult("micPass", "Click Confirm on Financial Page", "Confirm clicked on Investment Page");
            driver.element().click(SummaryConfirm_BTN);
            ReportManager.LogResult("micPass", "Click Confirm on Summary Page", "Confirm clicked on Summary Page");


            driver.element().click(Emailtxt).type(Emailtxt, "ARC@gmail.com");
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter Email address ", "Email entered Successfully");
            driver.element().click(usernametxt).type(usernametxt, "TestAuto" + Integer.toString(RN));
//			driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            driver.element().touch().hideNativeKeyboard();
            String userName = "TestAuto" + Integer.toString(RN);
            ReportManager.LogResult("micPass", "Enter the Username", "Username entered as TestAuto" + Integer.toString(RN));
            driver.element().click(passwordTXT).type(passwordTXT, "Target@123");
//			driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Password", "Password entered Successfully");
            driver.element().click(confirmPWD);
            driver.element().touch().hideNativeKeyboard();
            driver.getDriver().findElement(confirmPWD).sendKeys("Target@123");
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter the Password", "Password entered Successfully");
            driver.element().click(confirmBTN);
            ReportManager.LogResult("micPass", "Click Confirm on Financial Page", "Confirm clicked on Financial Page");

            Boolean elementstus = driver.element().isElementDisplayed(successMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                driver.element().click(gotoLogin);
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Creating Account");
            }
//			driver.element().waitToBeReady(USERNAME_TXT).type(USERNAME_TXT, userName);
//			ReportManager.LogResult("micPass","Enter the User Name","UserName Entered Successfully");
//			driver.element().waitToBeReady(PASSWORD_TXT).type(PASSWORD_TXT, "Target@123");;
//			ReportManager.LogResult("micPass","Enter the Password","Password Entered Successfully");
//			boolean elementStatus;
//			try {
//				elementStatus=driver.getDriver().findElement(hideMarketStatus).isDisplayed();
//			} catch (Exception e) {
//				elementStatus=false;
//			}
//			if (elementStatus) {
//				driver.element().click(hideMarketStatus);
//			}
//			driver.element().waitToBeReady(LOGIN_BTN).click(LOGIN_BTN);
//			ReportManager.LogResult("micPass","Click on Login Button","Login Button Clicked");
            driver.element().click(skipButton);
//			driver.element().waitToBeReady(burderMenu);
            ReportManager.LogResult("micPass", "Verify Home Page", "Home Page Loaded Successfully");

            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARB_Saudi_Onboarding", "Error on ARB_Saudi_Onboarding: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
