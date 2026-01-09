package Pages.ROBO.SanityPages;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class Robo_ASA_7559_Validate_VirtualFunctionality_Portfolios {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Robo_ASA_7559_Validate_VirtualFunctionality_Portfolios(SHAFT.GUI.WebDriver driver)
    {
        this.driver = driver;
    }

    public static final By subscribe = By.xpath("//android.widget.TextView[@text='Subscribe']");

    public static final By agreeAndSubmit = By.xpath("//android.widget.TextView[@text='Agree and Submit']");
    public static final By virtualPortfolio_BalancedPortfolio = By.xpath("(//android.view.View[@content-desc=\"Balanced\n" +
            "VIRTUAL PORTFOLIO\"])[2]");
    public void verifyAcceptTermsNCondition() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().scrollToElement(virtualPortfolio_BalancedPortfolio);
            driver.element().touch().tap(virtualPortfolio_BalancedPortfolio);
            ReportManager.LogResult("micPass", "Verify clicked the virtualPortfolio_BalancedPortfolio", "Successfully clicked virtualPortfolio_BalancedPortfolio");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}



