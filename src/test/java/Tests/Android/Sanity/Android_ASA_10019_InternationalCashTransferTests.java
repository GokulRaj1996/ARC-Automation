package Tests.Android.Sanity;

import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.InternalTransferpage;
import Pages.Superapp.IOS.SideMenuPage;
import Pages.Superapp.IOS.TopBar;

public class Android_ASA_10019_InternationalCashTransferTests extends BaseTest {

    @Test(description = "IB ||To verify when customer clicks on cash transfer option he is able to land on cash transfer page ||Android view || ASA-10019")
    public void IBCashTransfer() throws InterruptedException {
        new SideMenuPage(driver).clickOnBurgerMenu()
                .clickOnInternationalDrawer()
                .clickOnInternationalCashTransfer()
                .clickOnInternalTransfer();
        new InternalTransferpage(driver).validateOnInternalTransfer();
        new TopBar(driver).clickOnBackBtn();

        new SideMenuPage(driver).clickOnBurgerMenu()
                .clickOnInternationalCashTransfer()
                .clickOnCashOut();
        new CashTransfersPage(driver).validateOnCashOut();
        new TopBar(driver).clickOnBackBtn();

        new SideMenuPage(driver).clickOnBurgerMenu()
                .clickOnInternationalCashTransfer()
                .clickOnAddCash()
                .validateOnAddCash();

    }
}
