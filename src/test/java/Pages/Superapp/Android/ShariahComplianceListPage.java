package Pages.Superapp.Android;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ShariahComplianceListPage {
    private SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ShariahComplianceListPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    private final By tasi_View = By.id("com.alrajhicapital:id/shariah_lb_item_0");
    private final By nomuc_View = By.id("com.alrajhicapital:id/shariah_lb_item_1");
    private final By uSA_View = By.id("com.alrajhicapital:id/shariah_ib_item_0");
    private final By gcc_MeenaMarkets_View = By.id("com.alrajhicapital:id/shariah_ib_item_0");

    public ShariahComplianceListPage verify_DownloadListDisplay() {

        driver.verifyThat().element(tasi_View).exists();
        ReportManager.LogResult("micPass", "Verify Display the Tasi Download", "Displayed the tasi Download Option Successfull");
        driver.verifyThat().element(nomuc_View).exists();
        ReportManager.LogResult("micPass", "Verify Display the NOMUC Download", "Displayed the NOMUC Download Option Successfull");
        driver.verifyThat().element(uSA_View).exists();
        ReportManager.LogResult("micPass", "Verify Display the USA Download", "Displayed the USA Download Option Successfull");
        driver.verifyThat().element(gcc_MeenaMarkets_View).exists();
        ReportManager.LogResult("micPass", "Verify Display the GCC_MEENA MARKETS Download", "Displayed the GCC_MEENA MARKETSDownload Option Successfull");
        return this;
    }


}
