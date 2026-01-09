package Pages.UPM.Android;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.grpc.xds.shaded.io.envoyproxy.envoy.config.overload.v3.ScaledTrigger;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

import static Helper.RandomStrings.GeneratingRandomStringBounded;

public class KYCPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public KYCPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By Renew_KYC_TXT = By.id("com.alrajhicapital:id/upm_header_title");
    private final By currentKycInfo = By.id("com.alrajhicapital:id/upm_step_title");
    private final By detailsAndUpdate_BTN = By.id("com.alrajhicapital:id/final_conformation_step_confirm_button");
    private final By createAccount_Txt = By.id("com.alrajhicapital:id/upm_header_title");

    // Personal Information Screen
    private final By Email_IN = By.id("com.alrajhicapital:id/personal_profile_email_address_input");
    private final By NoOfDependents_IN = By.id("com.alrajhicapital:id/personal_profile_number_dependents_input");
    private final By MaritalStatus_DM = By.id("com.alrajhicapital:id/marital_status");
    private final By singleOption = AppiumBy.id("com.alrajhicapital:id/list_item_0");
    private final By viewMore_Btn = By.id("com.alrajhicapital:id/view_more");

    private final By countryOfBirth_DM = By.id("com.alrajhicapital:id/personal_profile_country_of_birth_selection");
    private final By countryOfBirthOption = By.id("com.alrajhicapital:id/list_item_0");

    private final By educationLevel_DM = By.id("com.alrajhicapital:id/personal_profile_education_level_selection");
    private final By BachelorDegreeOption = AppiumBy.id("com.alrajhicapital:id/list_item_4");
    private final By ProceedPersonalInfo_Btn = By.id("com.alrajhicapital:id/personal_profile_confirm_button1");

    //Mailing Details Screen
    //ArbSaudi
//    private final By MailingDetails_Txt = By.xpath("(//android.widget.TextView[@text='Mailing Details'");
    private final By ProceedMailingDetails_Btn = By.id("com.alrajhicapital:id/personal_profile_confirm_button2");
    //ARBNonSaudi
    private final By Edit_Btn = By.id("com.alrajhicapital:id/personal_profile_edit_mailing_details");
    private final By Street_IN = By.id("com.alrajhicapital:id/street");
    private final By Proceed_Btn = By.id("com.alrajhicapital:id/proceed");

    // Add Another Nationality Screen
    private final By anotherNationality_Txt = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press'])[3]");
    private final By yesOption_RB = By.id("com.alrajhicapital:id/personal_profile_add_another_nationality_radio_yes");
    private final By Nationality_DM = By.id("com.alrajhicapital:id/personal_profile_additional_nationality_select_nationality_dropdown_x_0_dropdown");
    private final By search_IN = By.id("com.alrajhicapital:id/search_input");
    private final By USAOption = By.id("com.alrajhicapital:id/list_item_0");
    private final By SSN_TXT = By.id("com.alrajhicapital:id/personal_profile_tax_number_radio_0");
    private final By ITIN_TXT = By.id("com.alrajhicapital:id/personal_profile_tax_number_radio_1");
    private final By ATTIN_TXT = By.id("com.alrajhicapital:id/personal_profile_tax_number_radio_2");

    private final By ProceedAnoNationality_Btn = By.id("com.alrajhicapital:id/personal_profile_confirm_button3");
    //ARBNonSaudi
    private final By PassportNo_IN = By.id("com.alrajhicapital:id/other_nationalities_fatca_passport_number_input");
    private final By CityOfBirth_IN = By.id("com.alrajhicapital:id/other_nationalities_fatca_city_of_birth_input");
    private final By MainAddress_IN = By.id("com.alrajhicapital:id/other_nationalities_fatca_main_address_input");
    private final By MailingAddress_IN = By.id("com.alrajhicapital:id/other_nationalities_fatca_mailing_address_input");
    private final By TelephoneNumber_IN = By.id("com.alrajhicapital:id/other_nationalities_fatca_phone_number_input");
    private final By ProceedPInfoNS_Btn = By.id("com.alrajhicapital:id/personal_profile_confirm_button3");

    //ank Account Info For Non-ARB Non_Saudi
    private final By IBAN_IN = By.id("com.alrajhicapital:id/bank_account_info_iban_input");
    private final By BankInfoProceed_Btn = By.id("com.alrajhicapital:id/bank_account_info_confirm_button");


    // Bank Account Information Screen
    private final By bankInfo_Txt = By.xpath("//android.widget.TextView[@text='Bank Account Information']");
    private final By proceedBankInfo_Btn = AppiumBy.id("com.alrajhicapital:id/link_current_accounts_select_button");

    // Work information Screen
    private final By WorkInfo_Txt = By.xpath("//android.widget.TextView[@text='Work information']");
    private final By currentOccupation_DM = By.id("com.alrajhicapital:id/work_information_current_occupation_dropdown");
    private final By EmployeeOption = AppiumBy.id("com.alrajhicapital:id/list_item_0");

    private By occupation(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }

    private final By jobTitle_IN = By.id("com.alrajhicapital:id/work_information_other_current_occupation_input");
    private final By RetiredOption = AppiumBy.id("com.alrajhicapital:id/list_item_2");
    private final By proceedWorkInfo_Btn = By.id("com.alrajhicapital:id/work_information_confirm_button");

    // Financial information _ Income Details Screen
//    private final By incomeDetails_Txt = By.xpath("(//android.widget.TextView[@text='Income Details']");
    private final By annualIncome_DM = By.id("com.alrajhicapital:id/financial_information_approximate_annual_income_dropdown");
    private final By IncomeOption = By.id("com.alrajhicapital:id/list_item_0");
    private final By netWealth_DM = By.id("com.alrajhicapital:id/financial_information_approximate_net_wealth_dropdown");
    private final By NetOption = By.id("com.alrajhicapital:id/list_item_0");
    private final By sourceIncome_DM = By.id("com.alrajhicapital:id/financial_information_source_of_income_dropdown");
    private final By SourceIncomeOption = AppiumBy.id("com.alrajhicapital:id/list_item_1");
    private final By ProceedIncomeDetails_Btn = By.id("com.alrajhicapital:id/financial_information_confirm_button_income");

    // Financial information _ Financial Information Screen
//    private final By FinancialRelation_Txt = By.xpath("(//android.widget.TextView[@text='Other Financial Relationships']");
    private final By ProceedFinancialRelation_Btn = By.id("com.alrajhicapital:id/financial_information_confirm_button_other");

    // Investment information _ Number of years of investment Screen
//    private final By NoInvYears_Txt = By.xpath("(//android.widget.TextView[@text='Number of years of investment in securities']");
    private final By ProceedInvstInfo_Btn = By.id("com.alrajhicapital:id/investment_information_confirm_button1");

    // Investment information _ Ideal Investment Profile
//    private final By InvsProfile_Txt = By.xpath("(//android.widget.TextView[@text='Ideal Investment Profile']");
    private final By ProceedIdealInvst_Btn = By.id("com.alrajhicapital:id/proceed");

    // Investment information _ Investment knowledge and experience
    private final By InvstKnowledge_Txt = By.xpath("//android.widget.TextView[@text='Investment Knowledge and Experience']");
    private final By ProceedInvstKnoeldge_Btn = By.id("com.alrajhicapital:id/investment_information_confirm_button2");
    private final By investGoals_DM = By.id("com.alrajhicapital:id/investment_information_general_investment_goals_dropdown");
    private final By protectCapital_opt = By.id("com.alrajhicapital:id/list_item_6");
    private final By periodDuring_DM = By.id("com.alrajhicapital:id/investment_information_period_during_cash_out_dropdown");
    private final By shortTerm_opt = By.id("com.alrajhicapital:id/list_item_0");
    // Final Confirmation
    private final By PersonalInfoSec_Btn = By.id("com.alrajhicapital:id/mainSection_Buttonpersonal_profile");
    private final By confirmFinalConfirmation_Btn = By.id("com.alrajhicapital:id/final_conformation_step_confirm_button");
    // Summary Screen
    private final By Summary_Txt = By.xpath("//android.widget.TextView[@text='Summary']");
    private final By KYCSummaryConfirm_Btn = By.id("com.alrajhicapital:id/kyc_summary_confirm_button");


    // Guardian Personal Information
//    private final By GurdianPersonalInfo_TXT = By.xpath("(//android.widget.TextView[@text='Guardian Personal Information'");
    private final By GuardianEmail_IN = By.id("com.alrajhicapital:id/guardian_personal_info_email_address_input");
    private final By GuardianName_IN = By.id("com.alrajhicapital:id/guardian_personal_info_name_selection");
    private final By GuardianNameEditing_IN = By.id("com.alrajhicapital:id/guardian_personal_info_name_selection_input");
    private final By save_BTN = By.id("com.alrajhicapital:id/save");
    private final By GuardianCityOfBirth_DM = By.id("com.alrajhicapital:id/guardian_personal_info_city_of_birth_selection");
    private final By GuardianCityOfBirthOption = By.id("com.alrajhicapital:id/list_item_0");
    private final By GuardianEducationLevel_DM = By.id("com.alrajhicapital:id/guardian_personal_info_education_level_selection");
    private final By GuardianEducationLevelOption = By.id("com.alrajhicapital:id/list_item_4");
    private final By RealBeneficiaryProceed_Btn = By.id("com.alrajhicapital:id/guardian_personal_confirm_button1");
    // Guardian Occupation Details
//    private final By GurdianOccupationDetails_TXT = By.xpath("(//android.widget.TextView[@text='Guardian Occupation Details'");
    private final By CurrentOccupation_DM = By.id("com.alrajhicapital:id/guardian_work_information_current_occupation_dropdown");
    private final By StudentOption = By.id("com.alrajhicapital:id/list_item_3");
    private final By GurdianOccupationProceed_Btn = By.id("com.alrajhicapital:id/guardian_personal_confirm_button2");

    // Guardian Income Details
//    private final By GurdianIncomeDetails_TXT = By.xpath("(//android.widget.TextView[@text='Guardian Income Details'");
    private final By GAnnualIncome_DM = By.id("com.alrajhicapital:id/guardian_personal_info_annual_income_dropdown_dropdown");
    private final By GuardianOption = By.id("com.alrajhicapital:id/list_item_0");
    private final By GNetWealth_DM = By.id("com.alrajhicapital:id/guardian_personal_info_net_wealth_dropdown_dropdown");
    private final By GIncomeDetailsProceed_Btn = By.id("com.alrajhicapital:id/guardian_personal_confirm_button3");

    // Pending Approval
//    private final By PendingApproval_Txt = By.xpath("//android.widget.TextView[@text='Pending Approval'");
    private final By PendingApprovalConfirm_Btn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By feedbackSheetTitle = AppiumBy.id("com.alrajhicapital:id/feedback_sheet_title");

    // Update KYC
    private final By KYCSuccessMssg = By.id("com.alrajhicapital:id/feedback_sheet_title");
    private final By OK_Btn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By UserName_IN = AppiumBy.id("com.alrajhicapital:id/username");
    /// Account Creation Page ///


    @Step("verify on pending approval")
    public KYCPage verifyOnPendingApproval() throws InterruptedException {
        if (!utils.waitForElementToPresentBoolean(driver,UserName_IN,20)){
        driver.element().verifyThat(feedbackSheetTitle).text().contains("Pending Approval");
        driver.element().click(PendingApprovalConfirm_Btn);
        utils.tapOnElement(driver,PendingApprovalConfirm_Btn,2);
        Report.ReportManager.LogResult("micPass", "verify on pending approval", "verified Successfully");
        }

        return this;
    }

    @Step("Update KYC Follow")
    public KYCPage updateKYCFollow(String UserType) {
        driver.element().verifyThat(currentKycInfo).text().isEqualTo("Current KYC Information");
        driver.element().verifyThat(detailsAndUpdate_BTN).exists().perform();
        driver.element().click(detailsAndUpdate_BTN);

        driver.element().verifyThat(ProceedPersonalInfo_Btn).exists().perform();
        driver.element().click(ProceedPersonalInfo_Btn);

        driver.element().verifyThat(ProceedMailingDetails_Btn).exists().perform();
        driver.element().click(ProceedMailingDetails_Btn);

        driver.element().verifyThat(ProceedAnoNationality_Btn).exists().perform();
        driver.element().click(ProceedAnoNationality_Btn);
        if (UserType.equalsIgnoreCase("NonARB")) {
            driver.element().verifyThat(ProceedAnoNationality_Btn).exists().perform();
            driver.element().click(ProceedAnoNationality_Btn);
            driver.element().verifyThat(BankInfoProceed_Btn).exists().perform();
            driver.element().click(BankInfoProceed_Btn);
        }
        if (UserType.equalsIgnoreCase("ARB")) {
            driver.element().verifyThat(proceedBankInfo_Btn).exists().perform();
            driver.element().click(proceedBankInfo_Btn);
        }

        driver.element().verifyThat(proceedWorkInfo_Btn).exists().perform();
        driver.element().click(proceedWorkInfo_Btn);

        driver.element().verifyThat(ProceedIncomeDetails_Btn).exists().perform();
        driver.element().click(ProceedIncomeDetails_Btn);

        driver.element().verifyThat(ProceedFinancialRelation_Btn).exists().perform();
        driver.element().click(ProceedFinancialRelation_Btn);

        driver.element().verifyThat(ProceedInvstInfo_Btn).exists().perform();
        driver.element().click(ProceedInvstInfo_Btn);

        driver.element().verifyThat(ProceedIdealInvst_Btn).exists().perform();
        driver.element().click(ProceedIdealInvst_Btn);

//        driver.element().verifyThat(ProceedIdealInvst_Btn).exists().perform();
//        driver.element().click(ProceedIdealInvst_Btn);

        driver.element().verifyThat(ProceedInvstKnoeldge_Btn).exists().perform();
        driver.element().click(ProceedInvstKnoeldge_Btn);

        driver.element().verifyThat(feedbackSheetTitle).text().isEqualTo("Your KYC has been updated successfully");
        driver.element().verifyThat(OK_Btn).exists().perform();
        driver.element().click(OK_Btn);


        Report.ReportManager.LogResult("micPass", "Update KYC Follow", "Updated Successfully");
        return this;
    }


    /// Actions Personal Information Screen For ARB Users ///
    @Step("Enter KYC Personal Profile [Personal Information]")
    public KYCPage EnterKYC_PersonalProfile_PersonalInformation() throws InterruptedException {
        String RandomEmail = GeneratingRandomStringBounded(6);
        String Email = "Auto" + RandomEmail + "@gmail.com";

        driver.element().verifyThat(Email_IN).exists().perform();
        driver.element().type(Email_IN, Email);
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter Email", "Email entered Successfully");
        driver.element().type(NoOfDependents_IN, "1");
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter NoOfDependencies", "NoOfDependencies entered Successfully");
        driver.element().click(MaritalStatus_DM);
        driver.touch().tap(singleOption);
        Report.ReportManager.LogResult("micPass", "Choose MaritalStatus", "MaritalStatus Chosen Successfully");
        driver.element().click(viewMore_Btn);
        Report.ReportManager.LogResult("micPass", "click view more", "View more clicked Successfully");
//            try {
//                System.out.println("Choose the country of birth for Non-Arb Non-Saudi");
//                driver.element().click(countryOfBirth_DM);
//                driver.element().click(countryOfBirthOption);
//            } catch (Exception e) {
//                System.out.println("The country already chosen");
//            }
        driver.element().touch().swipeElementIntoView("Education Level");
        driver.element().click(educationLevel_DM);
        driver.element().touch().tap(BachelorDegreeOption);
        Report.ReportManager.LogResult("micPass", "Choose educationLevel", "educationLevel Chosen Successfully");
        driver.element().click(ProceedPersonalInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn", "proceed btn clicked Successfully");
        Report.ReportManager.LogResult("micPass", "Enter KYC 1 Personal Profile", "Personal Profile filled Successfully");
        return this;
    }

    @Step("click on check details and update")
    public KYCPage clickOnCheckDetailsAndUpdate() throws InterruptedException {


        driver.element().verifyThat(detailsAndUpdate_BTN).exists().perform();
        driver.element().click(detailsAndUpdate_BTN);
        Report.ReportManager.LogResult("micPass", "click on check details and update", "Clicked Successfully");
        return this;
    }

    @Step("Validate User Forward to Update KYC Screen")
    public KYCPage ValidateUserForwardToUpdateKYC() throws InterruptedException {

        driver.element().verifyThat(Renew_KYC_TXT).exists().perform();
        driver.element().verifyThat(Renew_KYC_TXT).text().equalsIgnoringCaseSensitivity("Update KYC");
        Report.ReportManager.LogResult("micPass", "Validate User Forward to Update KYC Screen", "Validated Successfully");
        return this;
    }

    @Step("Click on Proceed on personal information Scr")
    public KYCPage clickOnProceed_PersonalProfileScr() throws InterruptedException {

        driver.element().verifyThat(ProceedPersonalInfo_Btn).exists().perform();
        driver.element().click(ProceedPersonalInfo_Btn);
        return this;
    }


    /// Actions Personal Information Screen for Non-ARB Non-Saudi ///
    @Step("Enter KYC Personal Profile [Personal Information] for Non-Arb Non-Saudi")
    public KYCPage EnterKYC_PersonalProfile_PersonalInformationNonSaudi() throws InterruptedException {
        String RandomEmail = GeneratingRandomStringBounded(6);
        String Email = "Autot" + RandomEmail + "@gmail.com";
        driver.element().verifyThat(Email_IN).exists().perform();
        driver.element().type(Email_IN, Email);
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter Email", "Email entered Successfully");
        driver.element().type(NoOfDependents_IN, "1");
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter NoOfDependencies", "NoOfDependencies entered Successfully");
        driver.element().click(MaritalStatus_DM);
        driver.touch().tap(singleOption);
        Report.ReportManager.LogResult("micPass", "Choose MaritalStatus", "MaritalStatus Chosen Successfully");
        driver.element().click(viewMore_Btn);
        Report.ReportManager.LogResult("micPass", "click view more", "View more clicked Successfully");
//            try {
        System.out.println("Choose the country of birth for Non-Arb Non-Saudi");
        driver.element().touch().swipeElementIntoView("Education Level");
        driver.element().click(countryOfBirth_DM);
        driver.element().click(countryOfBirthOption);
//            } catch (Exception e) {
//                System.out.println("The country already chosen");
//            }
//            driver.element().touch().swipeElementIntoView("Education Level");
        driver.element().click(educationLevel_DM);
        driver.element().touch().tap(BachelorDegreeOption);
        Report.ReportManager.LogResult("micPass", "Choose educationLevel", "educationLevel Chosen Successfully");
        driver.element().click(ProceedPersonalInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn", "proceed btn clicked Successfully");
        Report.ReportManager.LogResult("micPass", "Enter KYC 1 Personal Profile", "Personal Profile filled Successfully");
        return this;
    }


    @Step("Enter KYC Personal Profile [Personal Information] for Non-Arb Non-Saudi")
    public KYCPage clickOnProceed_PersonalInformation() {
        driver.element().click(ProceedPersonalInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn", "proceed btn clicked Successfully");
        return this;
    }

    /// Actions Personal Information Screen  for minor Non-Saudi ///
    @Step("Enter KYC Personal Profile [Personal Information]")
    public KYCPage EnterKYC_PersonalProfile_PersonalInformationForMinor() throws InterruptedException {
        driver.element().verifyThat(ProceedPersonalInfo_Btn).exists().perform();
        driver.touch().tap(ProceedPersonalInfo_Btn);
        Thread.sleep(3000);
        if (utils.waitForElementToPresentBoolean(driver, ProceedPersonalInfo_Btn, 3)) {
            String RandomEmail = GeneratingRandomStringBounded(6);
            String Email = "Auto" + RandomEmail + "@gmail.com";
//            driver.element().verifyThat(ProceedPersonalInfo_Btn).exists().perform();
//            driver.element().click(ProceedPersonalInfo_Btn);
            driver.element().type(Email_IN, Email);
            driver.element().click(MaritalStatus_DM)
                    .click(singleOption);
            driver.touch().swipeElementIntoView("Education Level  is Required");
            driver.touch().tap(educationLevel_DM).tap(BachelorDegreeOption);
            driver.touch().tap(ProceedPersonalInfo_Btn);
        }
        Report.ReportManager.LogResult("micPass", "click on proceed btn", "proceed btn clicked Successfully");
        Report.ReportManager.LogResult("micPass", "Enter KYC 1 Personal Profile", "Personal Profile filled Successfully");
        return this;
    }

    /// Actions Mailing Details Screen///
    @Step("Enter KYC Personal Profile [Mailing Details]")
    public KYCPage EnterKYC_PersonalProfile_MailingDetails() throws InterruptedException {
        driver.element().verifyThat(ProceedMailingDetails_Btn).exists().perform();
        driver.element().click(ProceedMailingDetails_Btn);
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
        driver.element().verifyThat(ProceedMailingDetails_Btn).exists().perform();
        driver.element().click(ProceedMailingDetails_Btn);
        Thread.sleep(3000);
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
            driver.touch().hideNativeKeyboard();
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
        driver.element().verifyThat(ProceedAnoNationality_Btn).exists().perform();
        driver.element().click(ProceedAnoNationality_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Add Another Nationality Scr", "proceed btn in add Another Nationality Scr clicked Successfully");
        return this;
    }

    @Step("Check if user select another nationality fields will be required")
    public KYCPage validateUSANationality() {
        driver.element().verifyThat(yesOption_RB).exists().perform();
        driver.element().click(yesOption_RB);
        Report.ReportManager.LogResult("micPass", "click on yes option", "clicked Successfully");
        driver.element().click(Nationality_DM).click(search_IN).typeAppend(search_IN, "United States of America")
                .click(USAOption);
        Report.ReportManager.LogResult("micPass", "User select USA nationality", "selected Successfully");
        driver.element().touch().swipeElementIntoView("Taxpayer Identification Number for Pending US Adoptions (ATIN)");
        driver.element().verifyThat(SSN_TXT).exists().perform();
        driver.element().verifyThat(ITIN_TXT).exists().perform();
        driver.element().verifyThat(ATTIN_TXT).exists().perform();
        Report.ReportManager.LogResult("micPass", "Validate the text for usa nationality", "Validated Successfully");
        return this;
    }


    @Step("Enter KYC Personal Profile [Add Another Nationality] For ARB-NonSaudi")
    public KYCPage EnterKYC_PersonalProfile_FATCA_AnotherNationality_NonSaudi(String telephoneNum) throws InterruptedException {

        boolean PassportNoStatus;

        try {
            Thread.sleep(4000);
            PassportNoStatus = driver.getDriver().findElement(PassportNo_IN).isDisplayed();
        } catch (Exception e) {
            PassportNoStatus = false;
        }
        if (PassportNoStatus) {
            driver.element().verifyThat(PassportNo_IN).exists().perform();
            driver.element().type(PassportNo_IN, "52352");
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Enter Passport number", "Passport number entered Successfully");
            driver.element().type(CityOfBirth_IN, "Cairo");
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Enter City of Birth", "City of Birth entered Successfully");
            driver.element().type(MainAddress_IN, "Cairo Alex Luxor");
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Enter Main Address", "Main Address entered Successfully");
            driver.element().type(MailingAddress_IN, "Cairo Alex Luxor");
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Enter Mailing Address", "Mailing Address entered Successfully");
            driver.element().type(TelephoneNumber_IN, telephoneNum);
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Enter Telephone Number", "Telephone Number entered Successfully");
            driver.element().click(ProceedPInfoNS_Btn);
            Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");
        } else
            System.out.println("FATCA not displayed");
        return this;
    }

    /// Actions Enter IBAN in Bank Account Information///
    @Step("Enter KYC Bank Account Information For NonARB-NonSaudi")
    public KYCPage EnterKYC_BankAccountInfoNonArb() {
        driver.element().verifyThat(IBAN_IN).exists().perform();
        driver.element().click(IBAN_IN).type(IBAN_IN, "SA2020000000012312312315");
        driver.touch().hideNativeKeyboard();
        Report.ReportManager.LogResult("micPass", "Enter IBAN in Bank account information Scr", "IBAN entered Successfully");
        driver.element().verifyThat(BankInfoProceed_Btn).exists().perform();
        driver.element().click(BankInfoProceed_Btn);
        Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");
        return this;
    }


    // Real Beneficiary - Guardian Personal Information
    @Step("Enter KYC Real Beneficiary [Guardian Personal Information]")
    public KYCPage EnterKYC_RealBeneficiary_GuardianPersonalInfoNonSaudiMinor(String FamilyOnboarding) {
        driver.element().verifyThat(GuardianEmail_IN).exists().perform();
        driver.element().type(GuardianEmail_IN, "automationejada@gmail.com");
        Report.ReportManager.LogResult("micPass", "Enter Guardian Email ", "Guardian Email entered Successfully");

        if (FamilyOnboarding.equalsIgnoreCase("familyOnboarding")) {
            driver.element().click(GuardianName_IN);
            driver.element().type(GuardianNameEditing_IN, "Automation");
            driver.element().click(save_BTN);
        }
        driver.element().verifyThat(GuardianCityOfBirth_DM).exists().perform();
        driver.element().click(GuardianCityOfBirth_DM);
        driver.element().verifyThat(GuardianCityOfBirthOption).exists().perform();
        driver.element().click(GuardianCityOfBirthOption);
        Report.ReportManager.LogResult("micPass", "choose City of birth", " City of birth Chosen Successfully");
        driver.element().touch().swipeElementIntoView("Education Level");
        driver.element().click(GuardianEducationLevel_DM);
        driver.element().click(GuardianEducationLevelOption);
        Report.ReportManager.LogResult("micPass", "choose Education Level", "Education Level Chosen Successfully");
        driver.element().verifyThat(RealBeneficiaryProceed_Btn).exists().perform();
        driver.element().click(RealBeneficiaryProceed_Btn);
        Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");
        return this;
    }

    // Real Beneficiary - Guardian Occupation Details
    @Step("Enter KYC Real Beneficiary [Guardian Personal Information]")
    public KYCPage EnterKYC_RealBeneficiary_GuardianOccupationDetailsMinor() {
        driver.element().verifyThat(CurrentOccupation_DM).exists().perform();
        driver.element().click(CurrentOccupation_DM);
        driver.element().click(StudentOption);
        Report.ReportManager.LogResult("micPass", "choose Current Occupation", "Current Occupation Chosen Successfully");
        driver.element().verifyThat(GurdianOccupationProceed_Btn).exists().perform();
        driver.element().click(GurdianOccupationProceed_Btn);
        Report.ReportManager.LogResult("micPass", "click proceed", "proceed btn clicked Successfully");
        return this;
    }


    // Real Beneficiary - Guardian Income Details

    @Step("Enter KYC Real Beneficiary [Guardian Income Details]")
    public KYCPage EnterKYC_RealBeneficiary_GuardianIncomeDetailsMinor() {
        driver.element().verifyThat(GAnnualIncome_DM).exists().perform();
        driver.element().click(GAnnualIncome_DM);
        driver.element().click(GuardianOption);
        Report.ReportManager.LogResult("micPass", "choose Guardian Annual Income", "Guardian Annual Income Chosen Successfully");
        driver.element().click(GNetWealth_DM);
        driver.element().click(GuardianOption);
        Report.ReportManager.LogResult("micPass", "choose Guardian Net Wealth", "Guardian Net Wealth chosen Successfully");
        driver.element().click(GIncomeDetailsProceed_Btn);
        return this;
    }


    /// Actions Bank Information Screen///
    @Step("Enter KYC Personal Profile [Bank Information]")
    public KYCPage EnterKYC_PersonalProfile_BankInfo() throws InterruptedException {
        driver.element().verifyThat(proceedBankInfo_Btn).exists().perform();
        driver.element().click(proceedBankInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Bank Information Scr", "proceed btn in Bank Information Scr clicked Successfully");
        return this;
    }

    /// Actions Work information Screen///
    @Step("Enter KYC Financial information [Income Details]")
    public KYCPage EnterKYC_PersonalProfile_WorkInfo(String Occupation) throws InterruptedException {
        driver.element().verifyThat(currentOccupation_DM).exists().perform();
        driver.element().click(currentOccupation_DM);
        if (Occupation.equalsIgnoreCase("Retired")) {
            driver.element().touch().tap(occupation(2));
            Report.ReportManager.LogResult("micPass", "Select Retired", "Selected Successfully");
        } else if (Occupation.equalsIgnoreCase("Other")) {
            driver.element().touch().tap(occupation(4));
            Report.ReportManager.LogResult("micPass", "Select Other", "Selected Successfully");
            driver.element().click(jobTitle_IN).type(jobTitle_IN, "Software Engineer");
            driver.touch().hideNativeKeyboard();
            Report.ReportManager.LogResult("micPass", "Enter Job Title", "Entered Successfully");
        } else if (Occupation.equalsIgnoreCase("KYC")) {
            driver.element().touch().tap(occupation(4));
            Report.ReportManager.LogResult("micPass", "Select Retired", "Selected Successfully");
        }
        driver.element().click(proceedWorkInfo_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Work Information Scr", "proceed btn in Work Information Scr clicked Successfully");
        return this;
    }


    /// Actions Work information Screen///
    @Step("Enter KYC Personal Profile [Work Information]")
    public KYCPage EnterKYC_FinancialInfo_IncomeDetails() throws InterruptedException {
        driver.element().verifyThat(annualIncome_DM).exists().perform();
        driver.element().click(annualIncome_DM);
        driver.element().touch().tap(IncomeOption);
        Report.ReportManager.LogResult("micPass", "Choose Annual income in Income Details Scr", "Annual Income chosen Successfully");
        driver.element().click(netWealth_DM);
        driver.element().touch().tap(NetOption);
        Report.ReportManager.LogResult("micPass", "Choose Net income in Income Details Scr", "Net Income chosen Successfully");
        driver.element().click(sourceIncome_DM);
        driver.element().touch().tap(SourceIncomeOption);
        Report.ReportManager.LogResult("micPass", "Choose Net income in Income Details Scr", "Net Income chosen Successfully");
        driver.element().click(ProceedIncomeDetails_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Work Information Scr", "proceed btn in Work Information Scr clicked Successfully");
        return this;
    }

    /// Actions Work information Screen///
    @Step("Enter KYC Personal Profile [Work Information] for Minor")
    public KYCPage EnterKYC_FinancialInfo_IncomeDetails_Minor() throws InterruptedException {
        driver.element().verifyThat(annualIncome_DM).exists().perform();
        Thread.sleep(1000);
        driver.element().click(annualIncome_DM);
        driver.element().touch().tap(IncomeOption);
        Report.ReportManager.LogResult("micPass", "Choose Annual income in Income Details Minor Scr", "Annual Income chosen Successfully");
        Thread.sleep(1000);
        driver.element().click(netWealth_DM);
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
        driver.element().verifyThat(ProceedFinancialRelation_Btn).exists().perform();
        driver.element().click(ProceedFinancialRelation_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Financial Relationships Scr", "proceed btn in Financial Relationships Scr clicked Successfully");
        return this;
    }

    //Actions Investment information _ Number of years of investment Screen
    @Step("Enter KYC Investment information [Number of years of investment]")
    public KYCPage EnterKYC_InvestmentInformation_NoInvstYears() throws InterruptedException {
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
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Ideal Investment Profile Scr", "proceed btn in Ideal Investment Profile Scr clicked Successfully");
        return this;
    }

    //Actions Investment information _ Investment knowledge and experience
    @Step("Enter KYC Investment information [Ideal Investment Profile]")
    public KYCPage EnterKYC_InvestmentInformation_InvstKnowledge() throws InterruptedException {
//        driver.element().verifyThat(periodDuring_DM).exists().perform();
//        driver.element().click(periodDuring_DM)
//                        .click(shortTerm_opt);
        driver.element().verifyThat(ProceedInvstKnoeldge_Btn).exists().perform();
        driver.element().click(ProceedInvstKnoeldge_Btn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn in Investment knowledge and experience Scr", "proceed btn in Investment knowledge and experience Scr clicked Successfully");
        return this;
    }

    //Actions Final Confirmation
    @Step("Confirm KYC Final Confirmation")
    public KYCPage ConfirmKYC() throws InterruptedException {
        driver.element().verifyThat(PersonalInfoSec_Btn).exists().perform();
        driver.element().click(confirmFinalConfirmation_Btn);
        Report.ReportManager.LogResult("micPass", "click on Confirm btn in Final Confirmation Scr", "confirm btn in Final Confirmation Scr clicked Successfully");
        return this;
    }

    //Actions Summary Screen
    @Step("Confirm KYC Summary")
    public KYCPage ConfirmKYCSummaryMinor() throws InterruptedException {
        driver.element().verifyThat(KYCSummaryConfirm_Btn).exists().perform();
        driver.element().click(KYCSummaryConfirm_Btn);
        return this;
    }

    @Step("Confirm KYC Summary")
    public KYCPage ConfirmKYCSummary() throws InterruptedException {
        driver.element().verifyThat(KYCSummaryConfirm_Btn).exists().perform();
        driver.element().click(KYCSummaryConfirm_Btn);
        Report.ReportManager.LogResult("micPass", "click on Confirm btn in Summary Scr", "confirm btn in Summary Scr clicked Successfully");
        return this;
    }

    @Step("Confirm Pending Approval for Minor")
    public KYCPage ConfirmKYCMinorPendingApproval() {
        driver.element().verifyThat(feedbackSheetTitle).text().isEqualTo("Pending Approval");
        driver.element().verifyThat(PendingApprovalConfirm_Btn).exists().perform();
        driver.element().click(PendingApprovalConfirm_Btn);
        Report.ReportManager.LogResult("micPass", "click on Confirm btn in Pending Approval Scr", "confirm btn in Pending Approval Scr clicked Successfully");
        return this;
    }

    @Step("Verify update KYC success message")
    public KYCPage verifyKYCSuccessMssg() throws InterruptedException {
        driver.element().verifyThat(KYCSuccessMssg).exists().perform();
        driver.element().verifyThat(KYCSuccessMssg).text().isEqualTo("Your KYC has been updated successfully");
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
        driver.element().verifyThat(KYCSuccessMssg).exists().perform();
        driver.element().verifyThat(KYCSuccessMssg).text().isEqualTo("Your KYC has been Submitted successfully");
        Report.ReportManager.LogResult("micPass", "Verify update KYC success message", "Message appeared Successfully");
        driver.element().click(OK_Btn);
        Report.ReportManager.LogResult("micPass", "Click OK btn", "Clicked Successfully");


        return this;
    }


}
