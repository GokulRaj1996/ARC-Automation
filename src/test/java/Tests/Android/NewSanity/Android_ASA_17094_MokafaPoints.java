package Tests.Android.NewSanity;

import Pages.Superapp.SanityPages.ASA_17094_MokafaPoints;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17094_MokafaPoints extends BaseTest {

    ASA_17094_MokafaPoints mokafaPoints;

    @Test(description = "ASA-17094|Mokafa points||TTo verify the functionality of Mokafaa points ")
    public void verify_LoyalityPointsRedeem() throws MessagingException, InterruptedException {
        mokafaPoints = new ASA_17094_MokafaPoints(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("VerifyMokafaPoints", scriptname);
           // mokafaPoints.swipingVertical();
            mokafaPoints.verify_DisplayMokafaPoints_Redeem()
                    .verifyClickRedeemBtn("0");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
         ReportManager.LogResult("micFail","Verify MokafaPoints","Not Verified MokafaPoints");
       e.printStackTrace();
        }
    }
    }
