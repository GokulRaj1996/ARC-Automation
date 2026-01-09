package Tests.Android.Sanity;

import Pages.Superapp.IOS.HomePage;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17019_Home_Verify_NewsSection extends BaseTest {

    @Test(description = "Dashboard || Explore ||To verify functionality of News & Updates  - Android view || ASA-17019")
    public void verifyOnNewsSection() {
        new HomePage(driver).clickOnExploreTab()
                .verifyOnNewsViewMoreBtn();
    }
}
