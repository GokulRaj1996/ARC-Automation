package Pages.Superapp.Android;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


public class ShariahListSettings {
    private SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ShariahListSettings(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    private final By shariah_SaudiMarket = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='Saudi Market']");
    private final By shariah_Internatiol = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='International Market']");
    private final By ARC_List = By.xpath("(//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='ARC List']");
    private final By General_List = By.xpath("(//android.widget.TextView[@resource-id='com.alrajhicapital:id/text_press' and @text='General List']");
    private final By shariah_checkbox = By.xpath("//android.widget.CheckBox[@resource-id='com.alrajhicapital:id/BouncyCheckbox_pressable']/android.view.ViewGroup/android.view.ViewGroup");
    private final By saveChanges = By.id("com.alrajhicapital:id/save_changes");
    private final By goToDashboard = By.xpath("(//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/view_item'])[11]");

    @Step("click on Shariah SaudiMarket")
    public ShariahListSettings clickOnShariahSaudiMarket() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(shariah_SaudiMarket);
        Report.ReportManager.LogResult("micPass", "click on Shariah SaudiMarket", "Shariah SaudiMarket clicked Successfully");
        return this;
    }

    @Step("click on ARC List")
    public ShariahListSettings clickOnARCList() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(ARC_List);
        Report.ReportManager.LogResult("micPass", "click on Shariah SaudiMarket", "Shariah SaudiMarket clicked Successfully");
        return this;
    }

    @Step("click on General List")
    public ShariahListSettings clickOnGeneralList() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(General_List);
        Report.ReportManager.LogResult("micPass", "click on Shariah SaudiMarket", "Shariah SaudiMarket clicked Successfully");
        return this;
    }

    @Step("click on Shariah Checkbox")
    public ShariahListSettings clickOnShariahCheckbox() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(shariah_checkbox);
        Report.ReportManager.LogResult("micPass", "click on Shariah Checkbox", "Shariah Checkbox clicked Successfully");
        return this;
    }

    @Step("click on Save Changes")
    public ShariahListSettings clickOnSaveChanges() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(saveChanges);
        Report.ReportManager.LogResult("micPass", "click on Save Changes", "Save Changes clicked Successfully");
        return this;
    }

    @Step("click on Go to Dashboard")
    public ShariahListSettings clickOnGoToDashboard() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(goToDashboard);
        Report.ReportManager.LogResult("micPass", "click on Go to Dashboard", "Go to Dashboard clicked Successfully");
        return this;
    }



}
