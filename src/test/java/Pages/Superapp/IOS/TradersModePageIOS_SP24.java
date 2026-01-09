package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class TradersModePageIOS_SP24 {
    SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public TradersModePageIOS_SP24(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    private final By selectedProducts = By.id("com.alrajhicapital:id/selectedProduct");
    public static final By international_Text = By.xpath("//android.widget.TextView[@text='International']");
    public static final By saudi_Text = By.xpath("//android.widget.TextView[@text='Saudi Market']");
    public static final By investmentFund_Text = By.xpath("//android.widget.TextView[@text='Investment Fund']");
    public static final By crowdFund_Text = By.xpath("//android.widget.TextView[@text='Crowd Fund']");
    public static final By alRajhiMashorah_Text = By.xpath("//android.widget.TextView[@text='Al Rajhi Mashorah']");
    public static final By iF_FundsCard=By.id("com.alrajhicapital:id/fund_card_0");
    public By products_Selection(int index) {
        return By.id("com.alrajhicapital:id/selected_product_" + index);
    }

    public TradersModePageIOS_SP24 clickOnSelectedProductsDropDown() {
        ReportManager = new ReportManager(driver);
        try {
            driver.touch().tap(selectedProducts);
            ReportManager.LogResult("micPass", "Click on SelectedProducts DropDown", "Clicked Successfully");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on SelectedProducts DropDown", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }


    public TradersModePageIOS_SP24 selectProducts(String ProductName) {
        ReportManager = new ReportManager(driver);
        try {
            if (ProductName.equalsIgnoreCase("Saudi")) {

                driver.touch().tap(products_Selection(1));
                ReportManager.LogResult("micPass", "Select Saudi Product", "Selected Product is Saudi");
            }
            if (ProductName.equalsIgnoreCase("InvestmentFund")) {

                driver.touch().tap(products_Selection(2));
                ReportManager.LogResult("micPass", "Select InvestmentFund Product", "Selected Product is InvestmentFund");
            }
            if (ProductName.equalsIgnoreCase("International")) {

                driver.touch().tap(products_Selection(3));
                ReportManager.LogResult("micPass", "Select International Product", "Selected Product is International");
            }
            if (ProductName.equalsIgnoreCase("CrowdFund")) {

                driver.touch().tap(products_Selection(4));
                ReportManager.LogResult("micPass", "Select CrowdFund Product", "Selected Product is CrowdFund");
            }
            if (ProductName.equalsIgnoreCase("Al Rajhi Mashorah")) {

                driver.touch().tap(products_Selection(5));
                ReportManager.LogResult("micPass", "Select AlRajhiMashorah Product", "Selected Product is AlRajhiMashorah");
            }

        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Select Products", "Error On Select Products");
            e.printStackTrace();

        }
        return this;
    }

    public TradersModePageIOS_SP24 Validate_SelectedProducts(String ProductName) {
        ReportManager = new ReportManager(driver);

        String selectedProducts = null;

        try {

            if (ProductName.equalsIgnoreCase("Saudi")) {
                selectedProducts = driver.getDriver().findElement(saudi_Text).getText();
                if (selectedProducts.contains("Saudi Market")) {
                    ReportManager.LogResult("micPass", "Select Saudi Product", "Verified Selected Product is Saudi");
                }
            }
            if (ProductName.equalsIgnoreCase("InvestmentFund")) {
                selectedProducts = driver.getDriver().findElement(investmentFund_Text).getText();
                if (selectedProducts.contains("Investment Fund")) {
                    ReportManager.LogResult("micPass", "Select InvestmentFund Product", "Verified Selected Product is InvestmentFund");
                }
            }
            if (ProductName.equalsIgnoreCase("International")) {
                selectedProducts = driver.getDriver().findElement(international_Text).getText();
                if (selectedProducts.contains("International")) {
                    ReportManager.LogResult("micPass", "Select International Product", "Verified Selected Product is International");
                }
            }
            if (ProductName.equalsIgnoreCase("CrowdFund")) {
                selectedProducts = driver.getDriver().findElement(crowdFund_Text).getText();
                if (selectedProducts.contains("Crowd Fund")) {
                    ReportManager.LogResult("micPass", "Select CrowdFund Product", "Verified Selected Product is CrowdFund");
                }
            }
            if (ProductName.equalsIgnoreCase("AlRajhiMashorah")) {
                selectedProducts = driver.getDriver().findElement(alRajhiMashorah_Text).getText();
                if (selectedProducts.contains("Al Rajhi Mashorah")) {
                    ReportManager.LogResult("micPass", "Select AlRajhiMashorah Product", "Selected Product is AlRajhiMashorah");
                }
            }
        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Select Products", "Error On Select Products");
            e.printStackTrace();

        }
        return this;
    }
    public TradersModePageIOS_SP24 clickOnFundCard() {
        ReportManager = new ReportManager(driver);
        try {
            driver.touch().tap(iF_FundsCard);
            ReportManager.LogResult("micPass", "Click on Fund Card", "Clicked Successfully");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on S Fund Card", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }
}
