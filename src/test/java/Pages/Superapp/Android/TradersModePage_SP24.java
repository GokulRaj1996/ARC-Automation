package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import com.epam.reportportal.annotations.Step;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class TradersModePage_SP24 {
    SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public TradersModePage_SP24(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    private final By selectedProducts = By.id("com.alrajhicapital:id/select_product_press");
    private final By selectedProducts_TradersMode = By.id("com.alrajhicapital:id/selectedProduct");

    public static final By international_Text = By.xpath("//android.widget.TextView[@text='International']");
    public static final By saudi_Text = By.xpath("//android.widget.TextView[@text='Saudi Market']");
    public static final By investmentFund_Text = By.xpath("//android.widget.TextView[@text='Investment Fund']");
    public static final By crowdFund_Text = By.xpath("//android.widget.TextView[@text='Crowd Fund']");
    public static final By alRajhiMashorah_Text = By.xpath("//android.widget.TextView[@text='Al Rajhi Mashorah']");
    public static final By iF_FundsCard = By.id("com.alrajhicapital:id/if_funds_product_fund_0");
    public static final By liteMode_PortfolioBtn = By.id("com.alrajhicapital:id/homepage_tab_2");

    public By products_Selection(int index) {
        return By.id("com.alrajhicapital:id/selected_product_" + index);
    }

    public TradersModePage_SP24 clickOnSelectedProductsDropDown() {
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
    public TradersModePage_SP24 clickOnSelectedProducts_TradersMode() {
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

    public TradersModePage_SP24 selectProducts(String ProductName) {
        ReportManager = new ReportManager(driver);
        clickOnSelectedProductsDropDown();
        try {
            if (ProductName.equalsIgnoreCase("AllProducts")) {

                driver.touch().tap(products_Selection(0));
                ReportManager.LogResult("micPass", "Select Saudi Product", "Selected Product is Saudi");
            }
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

    public TradersModePage_SP24 Validate_SelectedProducts(String ProductName) {
        ReportManager = new ReportManager(driver);

        String selectedProducts = null;

        try {

            if (ProductName.equalsIgnoreCase("Saudi")) {
                utils.waitForElementToPresent(driver, saudi_Text, 10);
                selectedProducts = driver.getDriver().findElement(saudi_Text).getText();
                if (selectedProducts.contains("Saudi Market")) {
                    ReportManager.LogResult("micPass", "Select Saudi Product", "Verified Selected Product is Saudi");
                }
            }
            if (ProductName.equalsIgnoreCase("InvestmentFund")) {
                utils.waitForElementToPresent(driver, investmentFund_Text, 10);
                selectedProducts = driver.getDriver().findElement(investmentFund_Text).getText();
                if (selectedProducts.contains("Investment Fund")) {
                    ReportManager.LogResult("micPass", "Select InvestmentFund Product", "Verified Selected Product is InvestmentFund");
                }
            }
            if (ProductName.equalsIgnoreCase("International")) {
                utils.waitForElementToPresent(driver, international_Text, 10);
                selectedProducts = driver.getDriver().findElement(international_Text).getText();
                if (selectedProducts.contains("International")) {
                    ReportManager.LogResult("micPass", "Select International Product", "Verified Selected Product is International");
                }
            }
            if (ProductName.equalsIgnoreCase("CrowdFund")) {
                utils.waitForElementToPresent(driver, crowdFund_Text, 10);
                selectedProducts = driver.getDriver().findElement(crowdFund_Text).getText();
                if (selectedProducts.contains("Crowd Fund")) {
                    ReportManager.LogResult("micPass", "Select CrowdFund Product", "Verified Selected Product is CrowdFund");
                }
            }
            if (ProductName.equalsIgnoreCase("AlRajhiMashorah")) {
                utils.waitForElementToPresent(driver, alRajhiMashorah_Text, 10);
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

    public TradersModePage_SP24 clickOnFundCard() {
        ReportManager = new ReportManager(driver);
        try {
            utils.waitForElementToPresent(driver,iF_FundsCard,50);
            driver.touch().tap(iF_FundsCard);
            ReportManager.LogResult("micPass", "Click on Fund Card", "Clicked Successfully");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on S Fund Card", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }
    @Step("Click On LiteMode-Home-PortfolioBtn")
    public TradersModePage_SP24 clickOnPortfolioBtn() {
        ReportManager = new ReportManager(driver);
        try {
            driver.touch().tap(liteMode_PortfolioBtn);
            ReportManager.LogResult("micPass", "Click on liteMode_PortfolioBtn", "Clicked Successfully");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on liteMode_PortfolioBtn", "Error on Clicked");
            e.printStackTrace();
        }
        return this;
    }
}
