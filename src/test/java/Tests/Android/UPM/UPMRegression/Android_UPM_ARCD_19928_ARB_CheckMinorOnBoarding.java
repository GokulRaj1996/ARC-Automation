package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding", priority = 1)
    public void UPM_ARCD_19928_ARB_CheckMinorOnBoarding() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding";
        try {
            ReportManager.CreateResultFile("Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            Object numbers = freaddata_diff(FullPathUPMData, "Family_Onboarding");
            String FullString = numbers.toString();
            String ID = GetID(FullString);
            String userName = GetUserName(FullString);
            String FamilyMemberID = GetFamilyMemberID(FullString);
            System.out.println("The userName is  " + userName);
            System.out.println("The FamilyMemberID is  " + FamilyMemberID);
//////////////////////////////////////////////////////////////////////////////////////////
            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new Pages.Superapp.IOS.LoginPage(driver).enterUsername(userName)
                    .enterPassword("Target@123").clickLogin().enterOTPUPM();
            new HomePage(driver).clickOnDiscoverTab();
            new DiscoverPage(driver) .clickOnExtrasTab()
                    .clickOnFamilyMembers();
            new FamilyMembersPage(driver)
//                    .enterFMID(FamilyMemberID)
//                    .clickOnAddFamilyMembers()
//                    .validateFamilyMemberAdded();
                    .clickOnOnboardingMinorARB();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).onBoardFamilyMemberMinor();
            StoreValue(FullPathUPMData, "Family-Onboarding", "Status", ID);
//            new KYCPage(driver).ConfirmKYCSummaryMinor()
//                    .ConfirmKYCMinorPendingApproval();
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding",
                    "Error on Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

