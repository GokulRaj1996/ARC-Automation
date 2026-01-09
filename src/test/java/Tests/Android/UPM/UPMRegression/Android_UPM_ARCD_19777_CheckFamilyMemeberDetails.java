package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.DiscoverPage;
import Pages.UPM.Android.FamilyMembersPage;
import Pages.UPM.Android.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class Android_UPM_ARCD_19777_CheckFamilyMemeberDetails extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "Android_UPM_ARCD_19777_CheckFamilyMemeberDetails", priority = 1)
    public void UPM_ARCD_19777_CheckFamilyMemeberDetails() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_ARCD_19777_CheckFamilyMemeberDetails";
        try {
            ReportManager.CreateResultFile("Android_UPM_ARCD_19777_CheckFamilyMemeberDetails", scriptname);


//////////////////////////////////////////////////////////////////////////////////////////
//            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
//            new Pages.Superapp.IOS.LoginPage(driver).enterUsername("auto094")
//                    .enterPassword("Target@123").clickLogin().enterOTPUPM();
            new HomePage(driver).clickOnDiscoverTab();
            new DiscoverPage(driver).clickOnExtrasTab().clickOnFamilyMembers();
            new FamilyMembersPage(driver)
//                    .clickOnAddFamilyMembers()
//                    .enterFMID("1202795678")
//                    .enterFMID(FamilyMemberID)
//                    .clickToGetFamilyMembers()
//                    .validateFamilyMemberAdded("The dependents have been added successfully")
                    .validateFamilyMembersDetails();


            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
            //afterMethod();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_ARCD_19777_CheckFamilyMemeberDetails",
                    "Error on Android_UPM_ARCD_19777_CheckFamilyMemeberDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }




}

