package Tests.IOS.SuperApp.SuperAppOutDatedTCs;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.SanityPages.ASA_17144_ExploreSector_Functionality;
import Pages.Superapp.SanityPages.ASA_17421_AMCashTransfer_FundIn_ARB_AM_USD;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17421_CASH_Transfer_Fund_IN extends BaseTest{

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_17144_ExploreSector_Functionality verifyExploreSectorFunctionality;
    ASA_17421_AMCashTransfer_FundIn_ARB_AM_USD verifyPortfolioPage;

    @Test(priority = 1)
    public void verifyExploreSectorFunctionality() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyExploreSectorFunctionality = new ASA_17144_ExploreSector_Functionality(driver);

       verifyPortfolioPage= new ASA_17421_AMCashTransfer_FundIn_ARB_AM_USD(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Explore_Sector_Functionality",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                    .clickOnMyInvestmentPortfoliosBtn();

            verifyPortfolioPage.verifyAM_CashTransfer();



            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Explore_Sector_Functionality",
                    "Error on Verify_Explore_Sector_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
