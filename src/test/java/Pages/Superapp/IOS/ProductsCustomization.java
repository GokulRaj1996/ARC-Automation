package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsCustomization {

    private final SHAFT.GUI.WebDriver driver;

    public ProductsCustomization(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ReportManager reportManager;

    /////////// Locators ///////////

    private final By saudiToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/ product_preference_sm");
    private final By investToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/ product_preference_if");
    private final By internationalToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/ product_preference_ib");
    private final By mashorahToggle = AppiumBy.accessibilityId("com.alrajhicapital:id/ product_preference_rm");
    private final By saveBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/save");

    ////////// Actions //////////

    @Step("Click on saudi toggle")
    public ProductsCustomization clickOnSaudiToggle() {
        driver.touch().tap(saudiToggle);
        ReportManager.LogResult("micPass", "Click on saudi toggle", "Clicked Successfully");
        return this;
    }

    @Step("Click on invest toggle")
    public ProductsCustomization clickOnInvestToggle() {
        driver.touch().tap(investToggle);
        ReportManager.LogResult("micPass", "Click on invest toggle", "Clicked Successfully");
        return this;
    }

    @Step("Click on international toggle")
    public ProductsCustomization clickOnInternationalToggle() {
        driver.touch().tap(internationalToggle);
        ReportManager.LogResult("micPass", "Click on international toggle", "Clicked Successfully");
        return this;
    }

    @Step("Click on mashorah toggle")
    public ProductsCustomization clickOnMashorahToggle() {
        driver.touch().tap(mashorahToggle);
        ReportManager.LogResult("micPass", "Click on mashorah toggle", "Clicked Successfully");
        return this;
    }
    @Step("verify on mashorah toggle")
    public ProductsCustomization verifyOnMashorahToggle() {
        driver.assertThat().element(mashorahToggle).matchesReferenceImage().perform();
        ReportManager.LogResult("micPass", "Click on mashorah toggle", "Clicked Successfully");
        return this;
    }

    @Step("Click on save btn")
    public ProductsCustomization clickOnSaveButton() {
        driver.touch().tap(saveBtn);
        ReportManager.LogResult("micPass", "Click on save btn", "Clicked Successfully");
        return this;
    }

}
