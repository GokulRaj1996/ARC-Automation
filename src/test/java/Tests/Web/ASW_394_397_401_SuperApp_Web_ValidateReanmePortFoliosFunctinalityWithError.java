package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

public class ASW_394_397_401_SuperApp_Web_ValidateReanmePortFoliosFunctinalityWithError extends BaseTestWeb {
    @Test(priority = 1)
    public void aSW_394_397_401_SuperApp_Web_ValidateReanmePortFoliosFunctinalityWithError() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_394_397_401_SuperApp_Web_ValidateReanmePortFoliosFunctinalityWithError",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.clickSaudiPortFolios();
            portFoliosPage.clickSaudiPortFoliosThreeDot();
            portFoliosPage.clickRenamePortFolioButton();
            portFoliosPage.enterPortFolioName("RIBL");
            portFoliosPage.clickRenamePortFolioSaveButtonAndValidatePortfolioNameAlreadyExistsError();
//            portFoliosPage.clickRenamePortFolioCancelButton();
            portFoliosPage.clickSaudiPortFoliosThreeDot();
            portFoliosPage.clickRenamePortFolioButton();
            portFoliosPage.enterPortFolioName("-----");
            portFoliosPage.clickRenamePortFolioSaveButtonAndValidateAlphanumericError();
            portFoliosPage.clickRenamePortFolioCancelButton();
            portFoliosPage.clickSaudiPortFoliosThreeDot();
            portFoliosPage.clickRenamePortFolioButton();
            portFoliosPage.enterPortFolioName(RandomStringUtils.randomAlphanumeric(5).toUpperCase());
            portFoliosPage.clickRenamePortFolioSaveButton();
////            portFoliosPage.enterPortFolioName("");
//            portFoliosPage.clickRenamePortFolioSaveButtonAndValidateFieldIsRequiredError();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_394_397_401_SuperApp_Web_ValidateReanmePortFoliosFunctinalityWithError",
                    "Error on ASW_394_397_401_SuperApp_Web_ValidateReanmePortFoliosFunctinalityWithError: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
