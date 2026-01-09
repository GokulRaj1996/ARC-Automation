package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.FamilyMembersPage;

import Pages.UPM.IOS.KYCPage;
import Pages.UPM.IOS.TermsAndConditionPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class IOS_UPM_ARCD_19957_19916_ARB_GetFamilyMembersList extends BaseTest {

    //////////////////////////////////////////////////////////////////////////////////////
    Object numbers = freaddata_diff(FullPathUPMDataIOS, "Family_Onboarding");
    String FullString = numbers.toString();
    String ID = GetID(FullString);
    String userName = GetUserName(FullString);
    String FamilyMemberID = GetFamilyMemberID(FullString);

    @Test(description = "IOS_UPM_ARCD_19757_ARB_GetFamilyMembersList", priority = 1)
    public void UPM_ARCD_19757_ARB_GetFamilyMembersList() {
        upmProduct_flag = true;
        String scriptName = "IOS_UPM_ARCD_19757_ARB_GetFamilyMembersList";
        try {
            ReportManager.CreateResultFile("IOS_UPM_ARCD_19757_ARB_GetFamilyMembersList", scriptName);
            System.out.println("The userName is  " + userName);
            System.out.println("The FamilyMemberID is  " + FamilyMemberID);
            new Pages.Superapp.IOS.LoginPage(driver).enterUsername(userName)
                    .enterPassword("Target@123").clickLogin()
                    .enterOtp();
            ReportManager.clickSkip();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    //.clickOnExtrasTab().clickOnFamilyMembers();
                    .clickOnFamilyMembers();
            new FamilyMembersPage(driver)
                    .clickOnAddFamilyMembers()
                    .enterFMID(FamilyMemberID)
                    .clickToGetFamilyMembers()
                    .validateFamilyMemberAdded("The dependents have been added successfully")
                    .validateFamilyMembersDetails();

            BaseTest.executionStatus = "Success";
            StoreValue(FullPathUPMDataIOS, "Family_Onboarding", "Status", ID);
//            new CreateAccountPage(driver).EnterUserNameAndPasswordThenConfirm(ID_UPM, Mobile_UPM, "ARB_Saudi").ClickGoToLogin();
//           new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
            //BackToHome
//            new TopBar(driver).clickOnBackBtn();
//            new Footer(driver).clickOnHome();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_ARCD_19757_ARB_GetFamilyMembersList",
                    "Error on IOS_UPM_ARCD_19757_ARB_GetFamilyMembersList: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    @Test(description = "IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding", priority = 1,dependsOnMethods ="UPM_ARCD_19757_ARB_GetFamilyMembersList" )
    public void UPM_ARCD_19916_ARB_CheckMinorOnBoarding() {
        upmProduct_flag = true;
        String scriptName = "IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding";
        try {
            ReportManager.CreateResultFile("IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding", scriptName);

//////////////////////////////////////////////////////////////////////////////////////////
//            Object numbers = freaddata_diff(FullPathUPMData, "Family_Onboarding");
//            String FullString = numbers.toString();
//            String ID = GetID(FullString);
//            String userName = GetUserName(FullString);
//            String FamilyMemberID = GetFamilyMemberID(FullString);
//            System.out.println("The userName is  " + userName);
//            System.out.println("The FamilyMemberID is  " + FamilyMemberID);
//////////////////////////////////////////////////////////////////////////////////////////
//            new Pages.Superapp.IOS.LoginPage(driver).switchToSITLoginCases().switchToEnglishLoginCases();

//            new Footer(driver).clickOnDiscover();
//            new DiscoverPage(driver)
//                    .clickOnFamilyMembers();
            new FamilyMembersPage(driver)
//                    .enterFMID(FamilyMemberID)
//                    .clickOnAddFamilyMembers()
//                    .validateFamilyMemberAdded();
                    .clickOnOnboardingMinorARB();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).onBoardFamilyMemberMinor();
            StoreValue(FullPathUPMDataIOS, "Family-Onboarding", "Status", ID);
//            new KYCPage(driver).ConfirmKYCSummaryMinor()
//                    .ConfirmKYCMinorPendingApproval();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding",
                    "Error on IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}

