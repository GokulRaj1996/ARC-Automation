package Pages.UCM.Android;

import Report.ReportManager;
import com.epam.reportportal.annotations.Step;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class TradersModePage_PortfolioPage {
    SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public TradersModePage_PortfolioPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
public static final By transferBtn=By.id("com.alrajhicapital:id/transfer_btn");

    public By products_Selection(int index) {
        return By.id("com.alrajhicapital:id/selected_product_" + index);
    }


    @Step("Click On TransferButton")
    public TradersModePage_PortfolioPage clickOnTransferButton() {
        ReportManager = new ReportManager(driver);
        try {
            driver.touch().tap(transferBtn);
            ReportManager.LogResult("micPass", "Click on transferBtn", "Clicked Successfully");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on transferBtn", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }
}
