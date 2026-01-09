package Tests.IOS.UPM.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.FamilyMembersPage;
import Pages.Superapp.IOS.Footer;
import Pages.UPM.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static Helper.ExcelReader.*;

public class IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding extends BaseTest {
//    String scriptname = this.getClass().getMethod();

    @Test(description = "IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding", priority = 1)
    public void UPM_ARCD_19916_ARB_CheckMinorOnBoarding() {
        upmProduct_flag = true;
        String scriptname = "IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding";
        try {
            ReportManager.CreateResultFile("IOS_UPM_ARCD_19916_ARB_CheckMinorOnBoarding", scriptname);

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

            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnExtrasTab()
                    .clickOnFamilyMembers();
            new FamilyMembersPage(driver)
//                    .enterFMID(FamilyMemberID)
//                    .clickOnAddFamilyMembers()
//                    .validateFamilyMemberAdded();
                    .clickOnOnboardingMinorARB();
            new TermsAndConditionPage(driver).AcceptTheTermsAndConditionsThenProceed();
            new KYCPage(driver).onBoardFamilyMemberMinor();
//            StoreValue(FullPathUPMDataIOS, "Family-Onboarding", "Status", ID);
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

