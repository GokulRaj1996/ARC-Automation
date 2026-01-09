package Tests;


import Pages.Web.CreatePortFoliosPage;
import Pages.Web.LandingPage;
import Pages.Web.LoginPage;
import Pages.Web.PortFoliosPage;

import Pages.Web.*;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import static Helper.ExcelReader.*;

public class BaseTestWeb extends BaseTest{

    public LandingPage landingPage;
    public LoginPage loginPage;
    public MPINPage mpinPage;
    public PasswordRecoveryPage passwordRecoveryPage;
    public UserNameRecoveryPage userNameRecoveryPage;
    public PortFoliosPage portFoliosPage;
    public CreatePortFoliosPage createPortFoliosPage;
    public PortFolioSdetailsPage portFolioSdetailsPage;
    public HoldingDetailsPage holdingDetailsPage;
    public SettingsPage settingsPage;
    public SideBarMenuPage sideBarMenuPage;
    public AlertViewFromSideMenuPage alertViewFromSideMenuPage;
    public DeleteAlertPopupPage deleteAlertPopupPage;
    public CreateAlertViewPage createAlertViewPage;
    public StockSectorPage stockSectorPage;
    public StocksPage stocksPage;
    public SubscriptionsPage subscriptionsPage;
    public OpenAccountPage openAccountPage;
    public WatchListPage watchListPage;
    public StockScreenerPage stockScreenerPage;
    public DiscoverPage discoverPage;

    public FundsPage fundsPage;
    public TradePage tradePage;
    public CashPage cashPage;
    public OrderPage orderPage;
    public SecurityPage securityPage;
    public PersonalAccountPage personalAccountPage;
    public BankAndWorkInformationPage bankAndWorkInformationPage;
    public FinancialInformationPage financialInformationPage;
    public InvestmentInformationPage investmentInformationPage;
    public StockScreenerPageFilters stockScreenerPageFilters;
    @BeforeClass(alwaysRun = true)
    public  void setUp(){
        loginPage = new LoginPage(driver);
        landingPage = new LandingPage(driver);
        mpinPage = new MPINPage(driver);
        userNameRecoveryPage = new UserNameRecoveryPage(driver);
        passwordRecoveryPage = new PasswordRecoveryPage(driver);
        portFoliosPage = new PortFoliosPage(driver);
        createPortFoliosPage = new CreatePortFoliosPage(driver);
        portFolioSdetailsPage = new PortFolioSdetailsPage(driver);
        holdingDetailsPage = new HoldingDetailsPage(driver);
        settingsPage = new SettingsPage(driver);
        sideBarMenuPage = new SideBarMenuPage(driver);
        alertViewFromSideMenuPage = new AlertViewFromSideMenuPage(driver);
        deleteAlertPopupPage = new DeleteAlertPopupPage(driver);
        createAlertViewPage = new CreateAlertViewPage(driver);
        personalAccountPage = new PersonalAccountPage(driver);
        stocksPage = new StocksPage(driver);
        fundsPage = new FundsPage(driver);
        tradePage = new TradePage(driver);
        subscriptionsPage = new SubscriptionsPage(driver);
        watchListPage = new WatchListPage(driver);
        stockSectorPage = new StockSectorPage(driver);
        stockScreenerPage = new StockScreenerPage(driver);
        cashPage = new CashPage(driver);
        orderPage = new OrderPage(driver);
        securityPage = new SecurityPage(driver);
        openAccountPage = new OpenAccountPage(driver);
        bankAndWorkInformationPage = new BankAndWorkInformationPage(driver);
        financialInformationPage = new FinancialInformationPage(driver);
        discoverPage = new DiscoverPage(driver);
        investmentInformationPage = new InvestmentInformationPage(driver);
        stockScreenerPageFilters = new StockScreenerPageFilters(driver);
    }

//    @BeforeMethod(alwaysRun = true)
//    public  void resetBase (){
//        navigateToHomePage();
//    }

    @Override
    @AfterMethod(alwaysRun = true)
    public void afterMethod() throws Exception {
        if(loginStatus) {
//            landingPage.clickUserAvatar();
//            landingPage.clickLogout();
            loginStatus = false;
        }
    }

    public String readDataForonboarding(String filepath, String SheetName){
        Object numbers = freaddata_diff(filepath, SheetName);
        String FullString = numbers.toString();
        return FullString;
    }

    public String getID(String FullString){
       return GetID(FullString);
    }

    public String getAdultPhNo(String FullString){
        return GetMobileNumber(FullString);
    }

    public String getFatherPhNo(String FullString){
        return GetFatherNumber(FullString);
    }

}
