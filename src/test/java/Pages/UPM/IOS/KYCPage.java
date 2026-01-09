package Pages.UPM.IOS;

import Helper.utils;
import Pages.Superapp.IOS.PopUps;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static Helper.RandomStrings.GeneratingRandomStringBounded;

public class KYCPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public KYCPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By Renew_KYC_TXT = AppiumBy.accessibilityId("Renew KYC");
    //

    // Personal Information Screen
    private final By Email_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_email_address_input");
    private final By clearEmail_Input = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_email_address_input_close");
    private final By NoOfDependents_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_number_dependents_input");
    private final By MaritalStatus_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/marital_status");
    private final By singleOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By viewMore_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/view_more");

    private final By countryOfBirth_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_country_of_birth_selection");
    private final By countryOfBirthOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");

    private final By educationLevel_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_education_level_selection");
    //    private final By educationLevel_DM = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"view_item\" and @label=\"Education Level\"]");
    private final By BachelorDegreeOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_4");
    private final By ProceedPersonalInfo_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_confirm_button1");

    //Mailing Details Screen
    //ArbSaudi
//    private final By MailingDetails_Txt = By.xpath("(//android.widget.TextView[@text='Mailing Details'");
    private final By ProceedMailingDetails_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_confirm_button2");
    //ARBNonSaudi
    private final By Edit_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_edit_mailing_details");
    private final By Street_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/street");
    private final By Proceed_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/proceed");

    // Add Another Nationality Screen
    private final By anotherNationality_Txt = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press'])[3]");
    private final By yesOption_RB = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_add_another_nationality_radio_yes");
    private final By Nationality_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_additional_nationality_select_nationality_dropdown_x_0_dropdown");
    private final By search_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/search_input");
    private final By USAOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By SSN_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_tax_number_radio_0");
    private final By ITIN_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_tax_number_radio_1");
    private final By ATTIN_TXT = AppiumBy.accessibilityId("Taxpayer Identification Number for Pending US Adoptions (ATIN)");

    private final By ProceedAnoNationality_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_confirm_button3");
    //ARBNonSaudi
    private final By PassportNo_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/other_nationalities_fatca_passport_number_input");
    private final By passportNo_X = AppiumBy.accessibilityId("com.alrajhicapital:id/other_nationalities_fatca_name_as_in_passport_input_close");
    private final By CityOfBirth_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/other_nationalities_fatca_city_of_birth_input");
    private final By MainAddress_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/other_nationalities_fatca_main_address_input");
    private final By MailingAddress_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/other_nationalities_fatca_mailing_address_input");
    private final By TelephoneNumber_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/other_nationalities_fatca_phone_number_input");
    private final By telephoneNumber_X = AppiumBy.accessibilityId("com.alrajhicapital:id/other_nationalities_fatca_phone_number_input_close");
    private final By ProceedPInfoNS_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/personal_profile_confirm_button3");

    //ank Account Info For Non-ARB Non_Saudi
    private final By IBAN_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/bank_account_info_iban_input");
    private final By iban_x = AppiumBy.accessibilityId("com.alrajhicapital:id/bank_account_info_iban_input_close");
    private final By BankInfoProceed_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/bank_account_info_confirm_button");


    // Bank Account Information Screen
    private final By bankInfo_Txt = By.xpath("//android.widget.TextView[@text='Bank Account Information']");
    private final By proceedBankInfo_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/link_current_accounts_select_button");

    // Work information Screen
    private final By WorkInfo_Txt = By.xpath("//android.widget.TextView[@text='Work information']");
    private final By currentOccupation_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/work_information_current_occupation_dropdown");
    private final By EmployeeOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");

    private By occupation(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    private final By jobTitle_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/work_information_other_current_occupation_input");
    private final By RetiredOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_2");
    private final By proceedWorkInfo_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/work_information_confirm_button");

    // Financial information _ Income Details Screen
//    private final By incomeDetails_Txt = By.xpath("(//android.widget.TextView[@text='Income Details']");
    private final By annualIncome_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/financial_information_approximate_annual_income_dropdown");
    private final By IncomeOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By netWealth_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/financial_information_approximate_net_wealth_dropdown");
    private final By NetOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By sourceIncome_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/financial_information_source_of_income_dropdown");
    private final By SourceIncomeOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_1");
    private final By ProceedIncomeDetails_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/financial_information_confirm_button_income");

    // Financial information _ Financial Information Screen
//    private final By FinancialRelation_Txt = By.xpath("(//android.widget.TextView[@text='Other Financial Relationships']");
    private final By ProceedFinancialRelation_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/financial_information_confirm_button_other");

    // Investment information _ Number of years of investment Screen
//    private final By NoInvYears_Txt = By.xpath("(//android.widget.TextView[@text='Number of years of investment in securities']");
    private final By ProceedInvstInfo_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/investment_information_confirm_button1");

    // Investment information _ Ideal Investment Profile
//    private final By InvsProfile_Txt = By.xpath("(//android.widget.TextView[@text='Ideal Investment Profile']");
    private final By ProceedIdealInvst_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/proceed");

    // Investment information _ Investment knowledge and experience
    private final By investKnowledge_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/investment_information_investment_knowledge_experience_dropdown");
    private final By limited_option = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_2");
    private final By riskAppetite_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/investment_information_customer_appetite_dropdown");
    private final By low_option = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_2");
    private final By invest_goals = AppiumBy.accessibilityId("com.alrajhicapital:id/investment_information_general_investment_goals_dropdown");
    private final By balanced_option = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_2");
    private final By period_DrpDwb = AppiumBy.accessibilityId("com.alrajhicapital:id/investment_information_period_during_cash_out_dropdown");
    private final By long_option = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_2");
    private final By ProceedInvstKnoeldge_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/investment_information_confirm_button2");
    // Final Confirmation
    private final By PersonalInfoSec_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/mainSection_Buttonpersonal_profile");
    private final By confirmFinalConfirmation_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/final_conformation_step_confirm_button");
    // Summary Screen
    private final By Summary_Txt = By.xpath("//android.widget.TextView[@text='Summary']");
    private final By KYCSummaryConfirm_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/kyc_summary_confirm_button");
    private final By checkDetailsAndUpdateBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/final_conformation_step_confirm_button");


    // Guardian Personal Information
    private final By GuardianEmail_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_info_email_address_input");
    private final By GuardianEmail_clear_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_info_email_address_input_close");
    private final By GuardianName_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_info_name_selection");
    private final By GuardianNameEditing_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_info_name_selection_input");
    private final By save_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/save");
    private final By GuardianCityOfBirth_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_info_city_of_birth_selection");
    private final By GuardianCityOfBirthOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By GuardianEducationLevel_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_info_education_level_selection");
    private final By GuardianEducationLevelOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_4");
    private final By RealBeneficiaryProceed_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_confirm_button1");
    // Guardian Occupation Details
    private final By CurrentOccupation_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_work_information_current_occupation_dropdown");
    private final By StudentOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_3");
    private final By GurdianOccupationProceed_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_confirm_button2");

    // Guardian Income Details
    private final By GAnnualIncome_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_info_annual_income_dropdown_dropdown");
    private final By GuardianOption = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_0");
    private final By GNetWealth_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_info_net_wealth_dropdown_dropdown");
    private final By GIncomeDetailsProceed_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/guardian_personal_confirm_button3");

    // Pending Approval
    private final By PendingApprovalConfirm_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By feedbackSheetTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");

    // Update KYC
    private final By KYCSuccessMssg = AppiumBy.accessibilityId("Your KYC has been updated successfully");
    private final By OK_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By UserName_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/username");


    /// Actions Personal Information Screen For ARB Users ///
    @Step("Enter KYC Personal Profile [Personal Information]")
    public KYCPage EnterKYC_PersonalProfile_PersonalInformation() throws InterruptedException {
        new PopUps(driver).waitForLoaderToDisappear();
        driver.element().verifyThat(ProceedPersonalInfo_Btn).exists().perform();
        driver.element().click(ProceedPersonalInfo_Btn);
        utils.tapByLocation(driver, ProceedPersonalInfo_Btn);
        if (driver.getDriver().findElement(ProceedPersonalInfo_Btn).isDisplayed()) {
            String RandomEmail = GeneratingRandomStringBounded(6);
            String Email = "Auto" + RandomEmail + "@gmail.com";
            utils.tapOnElement(driver, clearEmail_Input, 10);
            driver.element().typeAppend(Email_IN, Email);
            utils.clickOnReturnKey(driver);
            Report.ReportManager.LogResult("micPass", "Enter Email", "Email entered Successfully");
            driver.element().click(MaritalStatus_DM);
            utils.tapByLocation(driver, MaritalStatus_DM);
            driver.touch().tap(singleOption);
            Report.ReportManager.LogResult("micPass", "Choose MaritalStatus", "MaritalStatus Chosen Successfully");
//        driver.element().click(viewMore_Btn);
            Report.ReportManager.LogResult("micPass", "click view more", "View more clicked Successfully");
//          if()
            driver.element().click(educationLevel_DM);
            utils.tapByLocation(driver, educationLevel_DM);
            driver.touch().tap(BachelorDegreeOption);
            Report.ReportManager.LogResult("micPass", "Choose educationLevel", "educationLevel Chosen Successfully");
            driver.element().click(ProceedPersonalInfo_Btn);
            utils.tapByLocation(driver, ProceedPersonalInfo_Btn);

        }
        Report.ReportManager.LogResult("micPass", "click on proceed btn", "proceed btn clicked Successfully");
        Report.ReportManager.LogResult("micPass", "Enter KYC 1 Personal Profile", "Personal Profile filled Successfully");
        return this;
    }

    @Step("click on check details and update")
    public KYCPage clickOnCheckDetailsAndUpdate() throws InterruptedException {
        driver.element().click(checkDetailsAndUpdateBtn);
        utils.tapByLocation(driver, checkDetailsAndUpdateBtn);
        Report.ReportManager.LogResult("micPass", "click on check details and update", "Clicked Successfully");
        return this;
    }

    @Step("Click on Proceed on personal information Scr")
    public KYCPage clickOnProceed_PersonalProfileScr() throws InterruptedException {
        driver.element().verifyThat(ProceedPersonalInfo_Btn).exists().perform();
        driver.element().click(ProceedPersonalInfo_Btn);
        return this;
    }

    @Step("Validate User Forward to Update KYC Screen")
    public KYCPage ValidateUserForwardTo() throws InterruptedException {
        driver.element().verifyThat(Renew_KYC_TXT).exists().perform();
        driver.element().getText(Renew_KYC_TXT).equalsIgnoreCase("Renew KYC");
        Report.ReportManager.LogResult("micPass", "Validate User Forward to Update KYC Screen", "Validated Successfully");

        return this;
    }

    /// Actions Personal Information Screen for Non-ARB Non-Saudi ///
    @Step("Enter KYC Personal Profile [Personal Information] for Non-Arb Non-Saudi")
    public KYCPage EnterKYC_PersonalProfile_PersonalInformationNonARBNonSaudi() throws InterruptedException {
        driver.element().verifyThat(ProceedPersonalInfo_Btn).exists().perform();
        driver.element().click(ProceedPersonalInfo_Btn);
        if (driver.getDriver().findElement(ProceedPersonalInfo_Btn).isDisplayed()) {
            String RandomEmail = GeneratingRandomStringBounded(6);
            String Email = "Auto" + RandomEmail + "@gmail.com";
            utils.tapOnElement(driver, clearEmail_Input, 10);
            driver.element().typeAppend(Email_IN, Email);
            utils.clickOnReturnKey(driver);
            Report.ReportManager.LogResult("micPass", "Enter Email", "Email entered Successfully");
            driver.element().click(MaritalStatus_DM);
            utils.tapByLocation(driver, MaritalStatus_DM);
            driver.touch().tap(singleOption);
            Report.ReportManager.LogResult("micPass", "Choose MaritalStatus", "MaritalStatus Chosen Successfully");
//            driver.element().click(viewMore_Btn);
            Report.ReportManager.LogResult("micPass", "click view more", "View more clicked Successfully");
//            try {
            System.out.println("Choose the country of birth for Non-Arb Non-Saudi");
            driver.element().click(countryOfBirth_DM);
            utils.tapByLocation(driver, countryOfBirth_DM);
            driver.element().click(countryOfBirthOption);
//            } catch (Exception e) {
//                System.out.println("The country already chosen");
//            }
//            driver.element().touch().swipeElementIntoView("Education Level");
            driver.element().click(educationLevel_DM);
            utils.tapByLocation(driver, educationLevel_DM);
            driver.element().touch().tap(BachelorDegreeOption);
            Report.ReportManager.LogResult("micPass", "Choose educationLevel", "educationLevel Chosen Successfully");
            driver.element().click(ProceedPersonalInfo_Btn);
            Report.ReportManager.LogResult("micPass", "click on proceed btn", "proceed btn clicked Successfully");
            Report.ReportManager.LogResult("micPass", "Enter KYC 1 Personal Profile", "Personal Profile filled Successfully");
        }
        return this;
    }


    @Step("Enter KYC Personal Profile [Personal Information] for Non-Arb Non-Saudi")
    public KYCPage clickOnProceed_PersonalInformation() throws InterruptedException {
        driver.element().click(ProceedPersonalInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn", "proceed btn clicked Successfully");
        return this;
    }

    /// Actions Personal Information Screen  for minor Non-Saudi ///
    @Step("Enter KYC Personal Profile [Personal Information]")
    public KYCPage EnterKYC_PersonalProfile_PersonalInformationForMinor() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(ProceedPersonalInfo_Btn).exists().perform();
        driver.element().click(ProceedPersonalInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn", "proceed btn clicked Successfully");
        Report.ReportManager.LogResult("micPass", "Enter KYC 1 Personal Profile", "Personal Profile filled Successfully");
        return this;
    }

    /// Actions Mailing Details Screen///
    @Step("Enter KYC Personal Profile [Mailing Details]")
    public KYCPage EnterKYC_PersonalProfile_MailingDetails() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(ProceedMailingDetails_Btn).exists().perform();
        driver.element().click(ProceedMailingDetails_Btn);
        utils.tapByLocation(driver, ProceedMailingDetails_Btn);

        Report.ReportManager.LogResult("micPass", "click on proceed btn in Mailing Details Scr", "proceed btn in Mailing Details Scr clicked Successfully");

//            if (driver.getDriver().findElement(ProceedMailingDetails_Btn).isDisplayed()) {
//                driver.element().click(Edit_Btn);
//                driver.element().typeAppend(Street_IN, "CairoStreet");
//                driver.touch().hideNativeKeyboard();
//                driver.element().click(Proceed_Btn);
//                Report.ReportManager.LogResult("micPass", "Edit the street in the mailing details scr", "Street field edited Successfully");
//                driver.element().verifyThat(ProceedMailingDetails_Btn).exists().perform();
//                driver.element().click(ProceedMailingDetails_Btn);
//                Report.ReportManager.LogResult("micPass", "click on proceed btn in Mailing Details Scr", "proceed btn in Mailing Details Scr clicked Successfully");
//            }
        return this;
    }


    /// Actions Mailing Details Screen for non-ARB and Non-Saudo Users///
    @Step("Enter KYC Personal Profile [Mailing Details]")
    public KYCPage EnterKYC_PersonalProfile_MailingDetails_NonArb_NonSaudi() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(ProceedMailingDetails_Btn).exists().perform();
        driver.element().click(ProceedMailingDetails_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Mailing Details Scr", "proceed btn in Mailing Details Scr clicked Successfully");
        Boolean status;
        try {
            status = driver.getDriver().findElement(ProceedMailingDetails_Btn).isDisplayed();
        } catch (Exception e) {
            status = false;
        }
        if (status) {
            driver.element().click(Edit_Btn);
            driver.element().typeAppend(Street_IN, "CairoStreet");
            utils.clickOnReturnKey(driver);
            driver.element().click(Proceed_Btn);
            Report.ReportManager.LogResult("micPass", "Edit the street in the mailing details scr", "Street field edited Successfully");
            driver.element().verifyThat(ProceedMailingDetails_Btn).exists().perform();
            driver.element().click(ProceedMailingDetails_Btn);
            Report.ReportManager.LogResult("micPass", "click on proceed btn in Mailing Details Scr", "proceed btn in Mailing Details Scr clicked Successfully");
        }
        return this;
    }

    /// Actions Add Another Nationality Screen///
    @Step("Enter KYC Personal Profile [Add Another Nationality] For ARB-Saudi")
    public KYCPage EnterKYC_PersonalProfile_AnotherNationality() throws InterruptedException {
        new PopUps(driver).waitForLoaderToDisappear();
        driver.element().verifyThat(ProceedAnoNationality_Btn).exists().perform();
        driver.element().click(ProceedAnoNationality_Btn);
        utils.tapByLocation(driver,ProceedAnoNationality_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Add Another Nationality Scr", "proceed btn in add Another Nationality Scr clicked Successfully");
        return this;
    }

    @Step("Check if user select another nationality fields will be required")
    public KYCPage validateUSANationality() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(yesOption_RB).exists().perform();
        driver.element().click(yesOption_RB);
        Report.ReportManager.LogResult("micPass", "click on yes option", "clicked Successfully");
        driver.element().click(Nationality_DM);
        utils.tapByLocation(driver, Nationality_DM);
        driver.element().typeAppend(search_IN, "United States of America")
                .click(USAOption);
        Report.ReportManager.LogResult("micPass", "User select USA nationality", "selected Successfully");

//            driver.element().touch().swipeElementIntoView("Taxpayer Identification Number for Pending US Adoptions (ATIN)");
        driver.element().verifyThat(SSN_TXT).exists().perform();
        driver.element().verifyThat(ITIN_TXT).exists().perform();
//            driver.element().verifyThat(ATTIN_TXT).exists().perform();
        Report.ReportManager.LogResult("micPass", "Validate the text for usa nationality", "Validated Successfully");

        return this;
    }

    @Step("Check if user select another nationality fields will be required")
    public KYCPage validateUSANationalityNonARB() throws InterruptedException {
        Thread.sleep(2000);
//            driver.element().verifyThat(yesOption_RB).exists().perform();
//            driver.element().click(yesOption_RB);
//            Report.ReportManager.LogResult("micPass", "click on yes option", "clicked Successfully");
        driver.element().click(Nationality_DM);
        utils.tapByLocation(driver, Nationality_DM);
        driver.element().typeAppend(search_IN, "United States of America")
                .click(USAOption);
        Report.ReportManager.LogResult("micPass", "User select USA nationality", "selected Successfully");

//            driver.element().touch().swipeElementIntoView("Taxpayer Identification Number for Pending US Adoptions (ATIN)");
        driver.element().verifyThat(SSN_TXT).exists().perform();
        driver.element().verifyThat(ITIN_TXT).exists().perform();
//            driver.element().verifyThat(ATTIN_TXT).exists().perform();
        Report.ReportManager.LogResult("micPass", "Validate the text for usa nationality", "Validated Successfully");

        return this;
    }


    @Step("Enter KYC Personal Profile [Add Another Nationality] For ARB-NonSaudi")
    public KYCPage EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi(String telephoneNum) throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(PassportNo_IN).exists().perform();
//        utils.tapOnElement(driver, passportNo_X);
        driver.element().typeAppend(PassportNo_IN, "52352");
        Report.ReportManager.LogResult("micPass", "Enter Passport number", "Passport number entered Successfully");
        driver.element().typeAppend(CityOfBirth_IN, "Cairo");
        Report.ReportManager.LogResult("micPass", "Enter City of Birth", "City of Birth entered Successfully");
        driver.element().typeAppend(MainAddress_IN, "Cairo Alex Luxor");
        Report.ReportManager.LogResult("micPass", "Enter Main Address", "Main Address entered Successfully");
        driver.element().typeAppend(MailingAddress_IN, "Cairo Alex Luxor");
        Report.ReportManager.LogResult("micPass", "Enter Mailing Address", "Mailing Address entered Successfully");
        utils.tapOnElement(driver, telephoneNumber_X, 10);
        driver.element().typeAppend(TelephoneNumber_IN, telephoneNum);
        driver.touch().tap(MailingAddress_IN);
        utils.clickOnReturnKey(driver);
        Report.ReportManager.LogResult("micPass", "Enter Telephone Number", "Telephone Number entered Successfully");
        driver.element().click(ProceedPInfoNS_Btn);
        Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");
        return this;
    }

    /// Actions Enter IBAN in Bank Account Information///
    @Step("Enter KYC Bank Account Information For NonARB-NonSaudi")
    public KYCPage EnterKYC_BankAccountInfoNonArb() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(IBAN_IN).exists().perform();
        utils.tapOnElement(driver, iban_x, 10);
        driver.element().typeAppend(IBAN_IN, "SA2020000000012312312315");
        utils.clickOnReturnKey(driver);
        Report.ReportManager.LogResult("micPass", "Enter IBAN in Bank account information Scr", "IBAN entered Successfully");
        driver.element().verifyThat(BankInfoProceed_Btn).exists().perform();
        driver.element().click(BankInfoProceed_Btn);
        Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");
        return this;
    }


    // Real Beneficiary - Guardian Personal Information
    @Step("Enter KYC Real Beneficiary [Guardian Personal Information]")
    public KYCPage EnterKYC_RealBeneficiary_GuardianPersonalInfoNonSaudiMinor() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(GuardianEmail_IN).exists().perform();
        driver.element().typeAppend(GuardianEmail_IN, "automationejada@gmail.com");
        utils.clickOnReturnKey(driver);
        Report.ReportManager.LogResult("micPass", "Enter Guardian Email ", "Guardian Email entered Successfully");
        driver.element().click(GuardianCityOfBirth_DM);
        utils.tapByLocation(driver, GuardianCityOfBirth_DM);
        driver.element().click(GuardianCityOfBirthOption);
        Report.ReportManager.LogResult("micPass", "choose City of birth", " City of birth Chosen Successfully");
        driver.element().click(GuardianEducationLevel_DM);
        utils.tapByLocation(driver, GuardianEducationLevel_DM);
        driver.element().click(GuardianEducationLevelOption);
        Report.ReportManager.LogResult("micPass", "choose Education Level", "Education Level Chosen Successfully");
        driver.element().verifyThat(RealBeneficiaryProceed_Btn).exists().perform();
        driver.element().click(RealBeneficiaryProceed_Btn);
        Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");

        return this;
    }

    // Real Beneficiary - Guardian Personal Information
    @Step("Enter KYC Real Beneficiary [Guardian Personal Information]")
    public KYCPage EnterKYC_RealBeneficiary_GuardianPersonalInfoNonSaudiMinor(String FamilyOnboarding) throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(GuardianEmail_IN).exists().perform();
        utils.tapOnElement(driver, GuardianEmail_clear_IN, 5);
        driver.element().typeAppend(GuardianEmail_IN, "automationejada@gmail.com");
        utils.clickOnReturnKey(driver);
        Report.ReportManager.LogResult("micPass", "Enter Guardian Email ", "Guardian Email entered Successfully");
        if (FamilyOnboarding.equalsIgnoreCase("familyOnboarding")) {
            driver.element().click(GuardianName_IN);
            utils.tapByLocation(driver, GuardianName_IN);
            driver.element().typeAppend(GuardianNameEditing_IN, "Automation");
            driver.element().click(save_BTN);
        }
        driver.element().click(GuardianCityOfBirth_DM);
        utils.tapByLocation(driver, GuardianCityOfBirth_DM);
        driver.element().click(GuardianCityOfBirthOption);
        Report.ReportManager.LogResult("micPass", "choose City of birth", " City of birth Chosen Successfully");
        driver.element().click(GuardianEducationLevel_DM);
        utils.tapByLocation(driver, GuardianEducationLevel_DM);
        driver.element().click(GuardianEducationLevelOption);
        Report.ReportManager.LogResult("micPass", "choose Education Level", "Education Level Chosen Successfully");
        driver.element().verifyThat(RealBeneficiaryProceed_Btn).exists().perform();
        driver.element().click(RealBeneficiaryProceed_Btn);
        Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");

        return this;
    }

    // Real Beneficiary - Guardian Occupation Details
    @Step("Enter KYC Real Beneficiary [Guardian Personal Information]")
    public KYCPage EnterKYC_RealBeneficiary_GuardianOccupationDetailsMinor() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(CurrentOccupation_DM).exists().perform();
        driver.element().click(CurrentOccupation_DM);
        utils.tapByLocation(driver, CurrentOccupation_DM);
        driver.element().click(StudentOption);
        Report.ReportManager.LogResult("micPass", "choose Current Occupation", "Current Occupation Chosen Successfully");
        driver.element().verifyThat(GurdianOccupationProceed_Btn).exists().perform();
        driver.element().click(GurdianOccupationProceed_Btn);
        Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");

        return this;
    }


    // Real Beneficiary - Guardian Income Details

    @Step("Enter KYC Real Beneficiary [Guardian Income Details]")
    public KYCPage EnterKYC_RealBeneficiary_GuardianIncomeDetailsMinor() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(GAnnualIncome_DM).exists().perform();
        driver.element().click(GAnnualIncome_DM);
        utils.tapByLocation(driver, GAnnualIncome_DM);
        driver.element().click(GuardianOption);
        Report.ReportManager.LogResult("micPass", "choose Guardian Annual Income", "Guardian Annual Income Chosen Successfully");
        driver.element().click(GNetWealth_DM);
        utils.tapByLocation(driver, GNetWealth_DM);
        driver.element().click(GuardianOption);
        Report.ReportManager.LogResult("micPass", "choose Guardian Net Wealth", "Guardian Net Wealth chosen Successfully");
        driver.element().click(GIncomeDetailsProceed_Btn);
        return this;
    }


    /// Actions Bank Information Screen///
    @Step("Enter KYC Personal Profile [Bank Information]")
    public KYCPage EnterKYC_PersonalProfile_BankInfo() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(proceedBankInfo_Btn).exists().perform();
        driver.element().click(proceedBankInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Bank Information Scr", "proceed btn in Bank Information Scr clicked Successfully");
        return this;
    }

    /// Actions Work information Screen///
    @Step("Enter KYC Financial information [Income Details]")
    public KYCPage EnterKYC_PersonalProfile_WorkInfo(String Occupation) throws InterruptedException {
        new PopUps(driver).waitForLoaderToDisappear();
        driver.element().verifyThat(currentOccupation_DM).exists().perform();
//            driver.element().click(currentOccupation_DM);
        utils.tapByLocation(driver, currentOccupation_DM);
        if (Occupation.equalsIgnoreCase("Retired")) {
            driver.touch().tap(occupation(2));
            Report.ReportManager.LogResult("micPass", "Select Retired", "Selected Successfully");
        } else if (Occupation.equalsIgnoreCase("Other")) {
            driver.touch().tap(occupation(4));
            Report.ReportManager.LogResult("micPass", "Select Other", "Selected Successfully");
            driver.element().click(jobTitle_IN).typeAppend(jobTitle_IN, "Software Engineer");
            utils.clickOnReturnKey(driver);
            Report.ReportManager.LogResult("micPass", "Enter Job Title", "Entered Successfully");
        }
        driver.element().click(proceedWorkInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Work Information Scr", "proceed btn in Work Information Scr clicked Successfully");
        return this;
    }

    @Step("click on proceed work information")
    public KYCPage clickOnProceedWorkInfo() throws InterruptedException {
        driver.element().click(proceedWorkInfo_Btn);
        return this;
    }

    /// Actions Work information Screen///
    @Step("Enter KYC Personal Profile [Work Information]")
    public KYCPage EnterKYC_FinancialInfo_IncomeDetails() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(annualIncome_DM).exists().perform();
//            driver.element().click(annualIncome_DM);
        utils.tapByLocation(driver, annualIncome_DM);
        driver.element().touch().tap(IncomeOption);
        Report.ReportManager.LogResult("micPass", "Choose Annual income in Income Details Scr", "Annual Income chosen Successfully");
//        driver.element().click(netWealth_DM);
        utils.tapByLocation(driver, netWealth_DM);
        driver.element().touch().tap(NetOption);
        Report.ReportManager.LogResult("micPass", "Choose Net income in Income Details Scr", "Net Income chosen Successfully");
//        driver.element().click(sourceIncome_DM);
        utils.tapByLocation(driver, sourceIncome_DM);
        driver.element().touch().tap(SourceIncomeOption);
        Report.ReportManager.LogResult("micPass", "Choose Net income in Income Details Scr", "Net Income chosen Successfully");
        driver.element().click(ProceedIncomeDetails_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Work Information Scr", "proceed btn in Work Information Scr clicked Successfully");

        return this;
    }

    /// Actions Work information Screen///
    @Step("Enter KYC Personal Profile [Work Information] for Minor")
    public KYCPage EnterKYC_FinancialInfo_IncomeDetails_Minor() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(annualIncome_DM).exists().perform();
        Thread.sleep(1000);
        driver.element().click(annualIncome_DM);
        utils.tapByLocation(driver, annualIncome_DM);
        driver.element().touch().tap(IncomeOption);
        Report.ReportManager.LogResult("micPass", "Choose Annual income in Income Details Minor Scr", "Annual Income chosen Successfully");
        Thread.sleep(1000);
        driver.element().click(netWealth_DM);
        utils.tapByLocation(driver, netWealth_DM);
        driver.element().touch().tap(NetOption);
        Report.ReportManager.LogResult("micPass", "Choose Net income in Income Details Minor Scr", "Net Income chosen Successfully");
        Thread.sleep(1000);
        driver.element().click(ProceedIncomeDetails_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Work Information Scr", "proceed btn in Work Information Scr clicked Successfully");

        return this;
    }

    /// Actions Financial Relations Screen///
    @Step("Enter KYC Financial information [Financial Relations]")
    public KYCPage EnterKYC_FinancialInformation_FinancialRelations() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(ProceedFinancialRelation_Btn).exists().perform();
        driver.element().click(ProceedFinancialRelation_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Financial Relationships Scr", "proceed btn in Financial Relationships Scr clicked Successfully");
        return this;
    }

    //Actions Investment information _ Number of years of investment Screen
    @Step("Enter KYC Investment information [Number of years of investment]")
    public KYCPage EnterKYC_InvestmentInformation_NoInvstYears() throws InterruptedException {
        Thread.sleep(2000);
        driver.element().verifyThat(ProceedInvstInfo_Btn).exists().perform();
        driver.element().click(ProceedInvstInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in first Investment information Scr", "proceed btn in first Investment information Scr clicked Successfully");
        return this;
    }

    //Actions Investment information _ Ideal Investment Profile Screen
    @Step("Enter KYC Investment information [Ideal Investment Profile]")
    public KYCPage EnterKYC_InvestmentInformation_IdealInvst() throws InterruptedException {
        driver.element().verifyThat(ProceedIdealInvst_Btn).exists().perform();
        driver.element().click(ProceedIdealInvst_Btn);
        utils.tapByLocation(driver, ProceedIdealInvst_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Ideal Investment Profile Scr", "proceed btn in Ideal Investment Profile Scr clicked Successfully");
        return this;
    }

    //Actions Investment information _ Investment knowledge and experience
    @Step("Enter KYC Investment information [Ideal Investment Profile]")
    public KYCPage EnterKYC_InvestmentInformation_InvstKnowledge() throws InterruptedException {
        driver.element().verifyThat(ProceedInvstKnoeldge_Btn).exists().perform();
        driver.element().click(ProceedInvstKnoeldge_Btn);
//        if(!utils.waitForElementToPresentBoolean(driver,feedbackSheetTitle,5)){
//            driver.element().click(investKnowledge_DrpDwn);
//            utils.tapByLocation(driver,investKnowledge_DrpDwn);
//            driver.element().click(limited_option);
//            driver.element().click(riskAppetite_DrpDwn);
//            utils.tapByLocation(driver,riskAppetite_DrpDwn);
//            driver.element().click(low_option);
//            driver.element().click(invest_goals);
//            utils.tapByLocation(driver,invest_goals);
//            driver.element().click(balanced_option);
//            driver.element().click(period_DrpDwb);
//            utils.tapByLocation(driver,period_DrpDwb);
//            driver.element().click(long_option);
//            driver.element().click(ProceedInvstKnoeldge_Btn);
//
//        }
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Investment knowledge and experience Scr", "proceed btn in Investment knowledge and experience Scr clicked Successfully");
        return this;
    }

    //Actions Final Confirmation
    @Step("Confirm KYC Final Confirmation")
    public KYCPage ConfirmKYC() throws InterruptedException {

        driver.element().click(confirmFinalConfirmation_Btn);
        Report.ReportManager.LogResult("micPass", "click on Confirm btn in Final Confirmation Scr", "confirm btn in Final Confirmation Scr clicked Successfully");
        return this;
    }
    //Actions Summary Screen

    @Step("Confirm KYC Summary")
    public KYCPage ConfirmKYCSummary() throws InterruptedException {
        driver.element().verifyThat(KYCSummaryConfirm_Btn).exists().perform();
        driver.element().click(KYCSummaryConfirm_Btn);
        Report.ReportManager.LogResult("micPass", "click on Confirm btn in Summary Scr", "confirm btn in Summary Scr clicked Successfully");
        return this;
    }

    @Step("verify on pending approval")
    public KYCPage verifyOnPendingApproval() {
        driver.element().verifyThat(feedbackSheetTitle).text().contains("Pending Approval");
        driver.element().click(PendingApprovalConfirm_Btn);
        Report.ReportManager.LogResult("micPass", "verify on pending approval", "verified Successfully");
        return this;
    }

    @Step("Confirm KYC Summary")
    public KYCPage verifyOnCreateAccountScreen() throws InterruptedException {
        System.out.println("status: " + BaseTest.executionStatus);
        driver.element().assertThat(UserName_IN).exists().perform();
        Report.ReportManager.LogResult("micPass", "click on Confirm btn in Summary Scr", "confirm btn in Summary Scr clicked Successfully");
        return this;
    }

    @Step("Confirm Pending Approval for Minor")
    public KYCPage ConfirmKYCMinorPendingApproval() throws InterruptedException {
        driver.element().verifyThat(feedbackSheetTitle).text().isEqualTo("Pending Approval");
        driver.element().click(PendingApprovalConfirm_Btn);
        Report.ReportManager.LogResult("micPass", "click on Confirm btn in Pending Approval Scr", "confirm btn in Pending Approval Scr clicked Successfully");
        return this;
    }

    @Step("Verify update KYC success message")
    public KYCPage verifyKYCSuccessMssg() throws InterruptedException {

        driver.element().verifyThat(feedbackSheetTitle).text().isEqualTo("Your KYC has been updated successfully");
        Report.ReportManager.LogResult("micPass", "Verify update KYC success message", "Message appeared Successfully");
        driver.element().click(OK_Btn);
        Report.ReportManager.LogResult("micPass", "Click OK btn", "Clicked Successfully");

        return this;
    }

    @Step("OnBoard ARB Minor - Family OnBoarding")
    public KYCPage onBoardFamilyMemberMinor() throws InterruptedException {

        clickOnProceed_PersonalProfileScr();
        EnterKYC_PersonalProfile_MailingDetails();
        EnterKYC_PersonalProfile_AnotherNationality();
        EnterKYC_RealBeneficiary_GuardianPersonalInfoNonSaudiMinor("familyOnboarding");
        EnterKYC_RealBeneficiary_GuardianOccupationDetailsMinor();
        EnterKYC_RealBeneficiary_GuardianIncomeDetailsMinor();
        EnterKYC_PersonalProfile_BankInfo();
        EnterKYC_FinancialInfo_IncomeDetails_Minor();
        EnterKYC_FinancialInformation_FinancialRelations();
        EnterKYC_InvestmentInformation_NoInvstYears();
        EnterKYC_InvestmentInformation_IdealInvst();
        EnterKYC_InvestmentInformation_InvstKnowledge();
        ConfirmKYC();
        driver.element().verifyThat(feedbackSheetTitle).exists().perform();
        driver.element().verifyThat(feedbackSheetTitle).text().isEqualTo("Your KYC has been Submitted successfully");
        Report.ReportManager.LogResult("micPass", "Verify update KYC success message", "Message appeared Successfully");
        driver.element().click(OK_Btn);
        Report.ReportManager.LogResult("micPass", "Click OK btn", "Clicked Successfully");


        return this;
    }

}
