package Tests.Web.onboarding.edit;

import Pages.Web.BankAndWorkInformationPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ARCD_43744_43818_43967_SuperApp_ARB_ValidateFinancialStepsAndEditPersonalInfo extends BaseTestWeb {
    ReportManager reportManager;
    String ID;
    @Test
    public void ARCD_43744_SuperApp_ARB_ValidateFinancialSteps() {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_43744_SuperApp_ARB_ValidateFinancialSteps";
        try {
            ReportManager.CreateResultFile("ARCD_43744_SuperApp_ARB_ValidateFinancialSteps", scriptname);
            loginPage.checkOpenInvestmentAcButton();
            String excelData =  readDataForonboarding(FullPathOnboardingDataSuperWeb,"ARBSaudi");
            ID = getID(excelData);
            openAccountPage.validateOpenAccountPage().setClickLetsStartButton().enterNationalIdAndMobileNo(ID, getAdultPhNo(excelData));
            loginPage.enterOTP("1234");
            openAccountPage.validateTncPage().acceptTncAndProceed();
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

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_43744_SuperApp_ARB_ValidateFinancialSteps",
                    "Error on ARCD_43744_SuperApp_ARB_ValidateFinancialSteps: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(dependsOnMethods = "ARCD_43744_SuperApp_ARB_ValidateFinancialSteps")
    public void ARCD_43818_43967_SuperApp_ARB_ValidateEditPersonalInfo () {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_43818_43967_SuperApp_ARB_ValidateEditPersonalInfo";
        try {
            ReportManager.CreateResultFile("ARCD_43818_43967_SuperApp_ARB_ValidateEditPersonalInfo", scriptname);

            investmentInformationPage.clickOnEditForSection("Personal Information");
            personalAccountPage.clickViewMoreBtn().setBirthCountrySelectionAsARB("Algeria")
                    .setEducationLevel("Intermediate");
            personalAccountPage.clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn();
            investmentInformationPage.validateUpdatedData("Country of Birth", "Algeria")
                    .validateUpdatedData("Education Level", "Intermediate");


            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_43818_43967_SuperApp_ARB_ValidateEditPersonalInfo",
                    "Error on ARCD_43818_43967_SuperApp_ARB_ValidateEditPersonalInfo: /n" + e.getMessage());
            e.printStackTrace();
        }
    }


}