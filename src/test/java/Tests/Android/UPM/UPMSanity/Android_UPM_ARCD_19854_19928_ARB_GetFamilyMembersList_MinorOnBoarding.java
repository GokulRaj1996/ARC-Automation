package Tests.Android.UPM.UPMSanity;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class Android_UPM_ARCD_19854_19928_ARB_GetFamilyMembersList_MinorOnBoarding extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    //////////////////////////////////////////////////////////////////////////////////////////
    Object numbers = freaddata_diff(FullPathUPMData, "Family_Onboarding");
    String FullString = numbers.toString();
    String ID = GetID(FullString);
    String userName = GetUserName(FullString);
    String FamilyMemberID = GetFamilyMemberID(FullString);

    //////////////////////////////////////////////////////////////////////////////////////////
    @Test(description = "Android_UPM_ARCD_19854_ARB_GetFamilyMembersList", priority = 1)
    public void UPM_ARCD_19854_ARB_GetFamilyMembersList() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_ARCD_19854_ARB_GetFamilyMembersList";
        try {
            ReportManager.CreateResultFile("Android_UPM_ARCD_19854_ARB_GetFamilyMembersList", scriptname);
            System.out.println("The userName is  " + userName);
            System.out.println("The FamilyMemberID is  " + FamilyMemberID);
          new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();
            new Pages.Superapp.IOS.LoginPage(driver).enterUsername(userName)
                    .enterPassword("Target@123").clickLogin().enterOTPUPM();
            new HomePage(driver).clickOnDiscoverTab();
            new DiscoverPage(driver)
//                    .clickOnExtrasTab()
                    .clickOnFamilyMembers();
            new FamilyMembersPage(driver)
                    .clickOnAddFamilyMembers()
                    .enterFMID(FamilyMemberID)
                    .clickToGetFamilyMembers()
                    .validateFamilyMemberAdded("The dependents have been added successfully");
//                    .validateFamilyMembersDetails();
            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMData, "Family_Onboarding", "Status", ID);
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi").ClickGoToLogin();
//           new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //BackToHome
//            new TopBar(driver).clickOnBackBtn();
//            new Footer(driver).clickOnHome();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UPM_ARCD_19854_ARB_GetFamilyMembersList",
                    "Error on Android_UPM_ARCD_19854_ARB_GetFamilyMembersList: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding", priority = 1)
    public void UPM_ARCD_19928_ARB_CheckMinorOnBoarding() {
        upmProduct_flag = true;
        String scriptname = "Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding";
        try {
            ReportManager.CreateResultFile("Android_UPM_ARCD_19928_ARB_CheckMinorOnBoarding", scriptname);

//////////////////////////////////////////////////////////////////////////////////////////
            new FamilyMembersPage(driver)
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

