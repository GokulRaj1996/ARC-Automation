package Tests.Web.onboarding;

import Pages.Web.BankAndWorkInformationPage;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

import static Helper.ExcelReader.StoreValue;

public class ARCD_39716_40213_SuperApp_ARB_UserOnboarding extends BaseTestWeb {
    ReportManager reportManager;
    String ID;
    @Test(priority = 1)
    public void ARCD_39716_SuperApp_UserRedirectToOTPScreen() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_39716_SuperApp_UserRedirectToOTPScreen";
        try {
            ReportManager.CreateResultFile("ARCD_39716_SuperApp_UserRedirectToOTPScreen", scriptname);
            loginPage.checkOpenInvestmentAcButton();
            String excelData =  readDataForonboarding(FullPathOnboardingDataSuperWeb,"ARBSaudi");
            ID = getID(excelData);
            openAccountPage.validateOpenAccountPage().setClickLetsStartButton().enterNationalIdAndMobileNo(ID, getAdultPhNo(excelData));
//            openAccountPage.validateOpenAccountPage().setClickLetsStartButton().enterNationalIdAndMobileNo("1202804124", "574639760");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_39716_SuperApp_UserRedirectToOTPScreen",
                    "Error on ARCD_39716_SuperApp_UserRedirectToOTPScreen: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(priority = 2, dependsOnMethods = "ARCD_39716_SuperApp_UserRedirectToOTPScreen")
    public void ARCD_40213_SuperApp_ARB_TncValidation() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_40213_SuperApp_ARB_TncValidation";
        try {
            ReportManager.CreateResultFile("ARCD_40213_SuperApp_ARB_TncValidation", scriptname);
            loginPage.enterOTP("1234");
            openAccountPage.validateTncPage().acceptTncAndProceed();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_40213_SuperApp_ARB_TncValidation",
                    "Error on ARCD_40213_SuperApp_ARB_TncValidation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(priority = 3, dependsOnMethods = "ARCD_40213_SuperApp_ARB_TncValidation")
    public void ARCD_40197_SuperApp_ARB_PersonalInformation() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_40197_SuperApp_ARB_PersonalInformation";
        try {
            ReportManager.CreateResultFile("ARCD_40197_SuperApp_ARB_PersonalInformation", scriptname);
            personalAccountPage.enterEmailId("abc@abc.com").addDependent(1).selectMarriedStatus()
                    .clickViewMoreBtn()
                    .setBirthCountrySelectionAsARB()
                    .setEducationLevel()
                    .clickProceedBtn()
                    .mailingDetailsView();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_40197_SuperApp_ARB_PersonalInformation",
                    "Error on ARCD_40197_SuperApp_ARB_PersonalInformation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    @Test(priority = 4, dependsOnMethods = "ARCD_40197_SuperApp_ARB_PersonalInformation")
    public void ARCD_40214_40266_SuperApp_ARB_mailingAndNationalityInformation () throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_40214_40266_SuperApp_ARB_mailingAndNationalityInformation";
        try {
            ReportManager.CreateResultFile("ARCD_40214_40266_SuperApp_ARB_mailingAndNationalityInformation", scriptname);
            personalAccountPage
                    .mailingDetailsView()
                    .editMailingDetailsView()
                    .enterCityCode("RIY")
                    .clickProceedBtn()
                    .sleepWait(5)
                    .clickProceedBtn()
//                    .editNationalityDetails()
                    .enterPassportNo("SA123456")

                    .enterBirthCity("Riyad")
                    .phoneNumberInput("574639760")
//                    .sleepWait(5)
                    .clickProceedBtn()
                    .sleepWait(20)
                    .clickProceedBtn()
                    .sleepWait(20)
                    .verifyBankingAccountDetails();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_40214_40266_SuperApp_ARB_mailingAndNationalityInformation",
                    "Error on ARCD_40214_40266_SuperApp_ARB_mailingAndNationalityInformation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(priority = 5, dependsOnMethods = "ARCD_40214_40266_SuperApp_ARB_mailingAndNationalityInformation")
    public void ARCD_40199_SuperApp_ARB_bankingInformation () throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_40199_SuperApp_ARB_bankingInformation";
        try {
            ReportManager.CreateResultFile("ARCD_40199_SuperApp_ARB_bankingInformation", scriptname);
            bankAndWorkInformationPage.clickProceedBtn();
//            .enterEntityValue("Entity").clickProceedBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_40199_SuperApp_ARB_bankingInformation",
                    "Error on ARCD_40199_SuperApp_ARB_bankingInformation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(priority = 6, dependsOnMethods = "ARCD_40199_SuperApp_ARB_bankingInformation")
    public void ARCD_40199_SuperApp_ARB_workingInformation () throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_40199_SuperApp_ARB_workingInformation";
        try {
            ReportManager.CreateResultFile("ARCD_40199_SuperApp_ARB_workingInformation", scriptname);
            BankAndWorkInformationPage BankAndWorkInfoPage = new BankAndWorkInformationPage(driver);
            BankAndWorkInfoPage.selectOccupationDetails().selectJobTitle().selectDurationOfEmplyment().setEntityName("abcd")
                    .clickProceedBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_40199_SuperApp_ARB_workingInformation",
                    "Error on ARCD_40199_SuperApp_ARB_workingInformation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
    @Test(priority = 7, dependsOnMethods = "ARCD_40199_SuperApp_ARB_workingInformation")
    public void ARCD_40199_SuperApp_ARB_financialInformation () throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_40199_SuperApp_ARB_financialInformation";
        try {
            ReportManager.CreateResultFile("ARCD_40199_SuperApp_ARB_financialInformation", scriptname);
            financialInformationPage.setAnnualIncome().setNetWealth().setSourceOfIncome().clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn().clickProceedBtn();
            financialInformationPage.clickConfirm();
            StoreValue(FullPathOnboardingDataSuperWeb, "ARBSaudi", "Status", ID);

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_40199_SuperApp_ARB_financialInformation",
                    "Error on ARCD_40199_SuperApp_ARB_financialInformation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}