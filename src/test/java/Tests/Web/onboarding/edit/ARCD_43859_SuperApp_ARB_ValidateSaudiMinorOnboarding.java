package Tests.Web.onboarding.edit;

import Pages.Web.BankAndWorkInformationPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;

public class ARCD_43859_SuperApp_ARB_ValidateSaudiMinorOnboarding extends BaseTestWeb {
    ReportManager reportManager;
    String ID;
    @Test(priority = 1)
    public void ARCD_43859_SuperApp_ARB_ValidateSaudiMinorOnboarding() {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_43859_SuperApp_ARB_ValidateSaudiMinorOnboarding";
        try {
            ReportManager.CreateResultFile("ARCD_43859_SuperApp_ARB_ValidateSaudiMinorOnboarding", scriptname);
            loginPage.checkOpenInvestmentAcButton();
            String excelData =  readDataForonboarding(FullPathOnboardingDataSuperWeb,"Minor_Saudi");
            ID = getID(excelData);
            openAccountPage.validateOpenAccountPage().setClickLetsStartButton().enterNationalIdAndMobileNo(ID, getFatherPhNo(excelData));
            loginPage.enterOTP("1234");
///////////////////////////

            /*financialInformationPage.validateMinorUser().clickOnConfirmButton();
            openAccountPage.validateTncPage().acceptTncAndProceed();
            personalAccountPage.clickViewMoreBtnMinor().clickEditMinorAndSelectValue("Country of Birth", "Saudi Arabia").clickProceedBtn();
            personalAccountPage.clickProceedBtn().clickProceedBtn();
            personalAccountPage.clickEditMinorAndSelectValue("City of Birth", "Riyadh")
                    .clickEditMinorAndSelectValue("Education Level", "Diploma");
            personalAccountPage.clickProceedBtn();*/

            /////////////////////////
            /*openAccountPage.validateTncPage().acceptTncAndProceed();
            personalAccountPage.enterEmailId("abc@abc.com").addDependent(1).selectMarriedStatus()
                    .clickViewMoreBtn()
                    .setBirthCountrySelectionAsARB()
                    .setEducationLevel()
                    .clickProceedBtn()
                    .mailingDetailsView();
            personalAccountPage
                    .mailingDetailsView()
                    .editMailingDetailsView()
                    .enterCityCode("RIY")
                    .clickProceedBtn()
                    .sleepWait(5)
                    .clickProceedBtn()
                    .sleepWait(5)
                    .verifyBankingAccountDetails();

            bankAndWorkInformationPage.clickProceedBtn();

            BankAndWorkInformationPage BankAndWorkInfoPage = new BankAndWorkInformationPage(driver);
            BankAndWorkInfoPage.selectOccupationDetails().selectJobTitle().selectDurationOfEmplyment().setEntityName("abcd")
                    .clickProceedBtn();


            financialInformationPage.setAnnualIncome().setNetWealth().setSourceOfIncome();
            financialInformationPage.clickProceedBtn();
            financialInformationPage.clickProceedBtn();
            investmentInformationPage.validateInvestmentInformationPage();
            financialInformationPage.clickProceedBtn().clickProceedBtn().clickProceedBtn();
            financialInformationPage.clickConfirm();*/
            StoreValue(FullPathOnboardingDataSuperWeb, "Minor_Saudi", "Status", ID);
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_43859_SuperApp_ARB_ValidateSaudiMinorOnboarding",
                    "Error on ARCD_43859_SuperApp_ARB_ValidateSaudiMinorOnboarding: /n" + e.getMessage());
            e.printStackTrace();
        }
    }



}