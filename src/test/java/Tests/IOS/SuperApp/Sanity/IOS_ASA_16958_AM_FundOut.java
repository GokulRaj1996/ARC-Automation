package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16958_AM_FundOut extends BaseTest {
    ReportManager reportManager;

    @Test(description = "AM || Cash transfer SAR || Verify if user is able to do Fund Out || IOS view || ASA-16958")
    public void verifyAmFundOut() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("AM_Cash_transfer_SAR_Verify_if_user_is_able_to_do_Fund_Out_IOS_ASA_16958", scriptname);

            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOnWithdrawIOS()
                    .selectArbAccount("0");
            new CashTransfersPage(driver).enterCashAmount("1")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnCashOut()
                    .clickOnDoneBtn()
                    .clickOnNotNowBtn();
            new Footer(driver).clickOnHome();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "AM || Cash transfer SAR || Verify if user is able to do Fund Out || IOS view || ASA-16958",
                    "Error on AM || Cash transfer SAR || Verify if user is able to do Fund Out || IOS view || ASA-16958: /n" + e.getMessage());
            e.printStackTrace();

        }

//        if(OtpReader.smsFlag.equals(Boolean.TRUE)){
//            reportManager.LogResult("micPass","Verify on SMS Notification","SMS Notification received successfully");
//            System.out.println("SMS Pass");
//        }
//        if(OtpReader.mailFlag.equals(Boolean.TRUE)){
//            reportManager.LogResult("micPass","Verify on mail Notification","mail Notification received successfully");
//            System.out.println("mail Pass");
//        }

    }
}
