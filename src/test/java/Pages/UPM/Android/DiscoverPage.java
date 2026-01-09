package Pages.UPM.Android;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DiscoverPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public DiscoverPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By extras_Tab = By.id("com.alrajhicapital:id/pills_picker_5");
    private final By familyMembers_BTN = By.id("com.alrajhicapital:id/popular_family_members_extras");
    private final By scrollView_pills = By.xpath("(//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/view_item\"])[7]/android.widget.HorizontalScrollView");


    /// Actions ///
    @Step("Tap on Extras Tab")
    public DiscoverPage clickOnExtrasTab() throws InterruptedException {
        utils.MoveToByCoordinates(driver,985,305,80,305);
        driver.element().verifyThat(extras_Tab).exists().perform();
        driver.touch().tap(extras_Tab);
        Report.ReportManager.LogResult("micPass", "Tap on Extras Tab", "Clicked Successfully");
        return this;
    }
    @Step("Tap on Family Members btn")
    public DiscoverPage clickOnFamilyMembers() {
        driver.element().verifyThat(familyMembers_BTN).exists().perform();
        driver.touch().tap(familyMembers_BTN);
        Report.ReportManager.LogResult("micPass", "Tap on Family Members btn", "Clicked Successfully");
        return this;
    }
    @Step("Scroll To End")
    public DiscoverPage scrollToFamilyMembersBtn() throws InterruptedException {
//        utils.MoveToByCoordinates(driver,507,1914,525,465);
//        utils.MoveToByCoordinates(driver,507,1914,525,465);
//        utils.MoveToByCoordinates(driver,507,1914,525,465);
//        utils.MoveToByCoordinates(driver,507,1914,525,465);
//        utils.MoveToByCoordinates(driver,507,1914,525,465);
        driver.element().touch().swipeElementIntoView("Family Members");

        Report.ReportManager.LogResult("micPass", "Scroll To End", "Scrolled Successfully");
        return this;
    }





}
