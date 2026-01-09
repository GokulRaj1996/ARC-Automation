package Pages.Superapp.Android;

import Helper.utils;
import com.epam.reportportal.annotations.Step;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class ExtrasPage {
    Report.ReportManager ReportManager;
    SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public ExtrasPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    private static final By avgCalculator = By.id("com.alrajhicapital:id/e_avg_cost_calculator_text");
    private static final By optionDropDown = By.id("com.alrajhicapital:id/undefined_dropdown");
    private static final By option_Custom = By.xpath("//android.widget.TextView[@text='Custom']");
    private static final By selectPortfolio = By.id("com.alrajhicapital:id/select_portfolio");
    private static final By saudiMarketPortfolio = By.id("com.alrajhicapital:id/portfolios_sheet_item_0");
    private static final By selectButton = By.id("com.alrajhicapital:id/select");
    private static final By addHoldingsFromPortfolio = By.xpath("//android.widget.TextView[@text='Add Holdings from Portfolio']");
    private static final By selectStock = By.xpath("//android.widget.TextView[@text='Select Stock']");
    private static final By ribbleStock = By.id("(//android.view.ViewGroup[@content-desc=\"Button\"])[1]");
    private static final By confirmBtn = By.id("com.alrajhicapital:id/btn_confirm");
    private static final By saveBtn = By.id("com.alrajhicapital:id/save");
    private static final By calculate = By.id("com.alrajhicapital:id/calculate");
    private static final By clear = By.id("com.alrajhicapital:id/clear");

    @Step("click On Avg Calaculator")
    public ExtrasPage clickOnAvgCalculator() {
        try {
            driver.element().click(avgCalculator);
            ReportManager.LogResult("micPass", "Click on Avg Calculator", "Clicked SUccessfull");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Avg Calculator", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Select Option")
    public ExtrasPage selectOption(String Option) {
        try {
            driver.element().click(optionDropDown);
            ReportManager.LogResult("micPass", "Click On option DropDown", "Clicked Successful");
            if (Option.equalsIgnoreCase("Custom")) {
                driver.element().click(option_Custom);
                ReportManager.LogResult("micPass", "Click on Custom Option", "Clicked Custom Option Successful");
            } else if (Option.equalsIgnoreCase("AddHoldings")) {
                driver.element().click(addHoldingsFromPortfolio);
                ReportManager.LogResult("micPass", "Click on Add Holdings From Stock Option Option", "Clicked Add Holdings From Stock Option Option Successful");
                driver.element().click(selectPortfolio);
                ReportManager.LogResult("micPass","Click On SelectPortfolio","Clicked Successful");
                driver.element().click(saudiMarketPortfolio);
                ReportManager.LogResult("micPass","Click On saudiMarketPortfolio","Clicked Successful");
                driver.element().click(selectButton);
                driver.element().click(selectStock);
                ReportManager.LogResult("micPass","Click On selectStock","Selected Successful");
                utils.tapByLocation(driver,226,1297);
                driver.element().click(confirmBtn);
                driver.element().click(saveBtn);
                driver.element().click(calculate);
                ReportManager.LogResult("micPass","Click On Calculate Button ","Clicked Successful");
                driver.verifyThat().element(By.xpath("//android.widget.TextView[@text='Average Price']")).exists().perform();
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Option" + Option, "Clicked" + Option + "Successful");
            e.printStackTrace();
        }
        return this;
    }

}

