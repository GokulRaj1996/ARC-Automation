package Tests;

import Helper.ExcelReader;
import Helper.OtpReader;
import Helper.utils;
import Pages.ProdValidation.SendEmailWithAttachment;
import Pages.Superapp.IOS.TopBar;
import Pages.Web.LandingPage;
import Pages.Web.SideBarMenuPage;
import com.google.common.io.Files;
import io.cucumber.java.eo.Do;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;
import com.shaft.driver.SHAFT;
//import com.shaft.driver.SHAFT.GUI.
import Pages.Superapp.IOS.SuperAppLogin;
import Pages.Superapp.IOS.SuperAppLoginIOS;
import Pages.Web.LoginPage;
import Pages.Web.WebLogin;
import Report.ReportManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.remote.AutomationName;
import org.apache.commons.io.FileUtils;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.ITestContext;
import org.testng.ITestResult;

import java.io.*;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

import static java.util.Objects.nonNull;
@Listeners(SkipTestListener.class)
public class BaseTest {
    public static SHAFT.GUI.WebDriver driver;
    public static boolean upmProduct_flag = false;
    public static boolean subscribeBtn_flag = false;
    public static String reportName;
    public static String errorText = "NA";
    public static String device;
    public static boolean loginStatus;
    public static String AppEnv;
    public static String baseURL;
    public static String OSVersion;
    public static String currentAvailableCash;
    public static String transactionAmount;
    public static String BrowserType;
    public static boolean sendEmailStatus;
    public static boolean networkErrorStatus;
    public static int slNo = 0;
    public static String screenshotStatus = System.getProperty("ScreenshotStatus");
    public static String otpStatic = System.getProperty("otpStatic");
    public static String otpLogin = System.getProperty("otpLogin");
    public static int pendWait = Integer.parseInt(System.getProperty("pendWait"));
    public static String executionStatus = "No";
    public static String executionSummary = "None";
    public static int iPassCount = 0;
    public static int iFailCount = 0;
    public static int iSkipCount = 0;
    public static int TCCount = 1;
    static Calendar calender = Calendar.getInstance();
    static SimpleDateFormat formater = new SimpleDateFormat("dd-MM-YY HH:mm:ss");
    public static String iStartTime = formater.format(calender.getTime());
    public static String SStartTime = formater.format(calender.getTime());
    static SuperAppLogin superapplogin;
    static SuperAppLoginIOS superapploginIOS;
    public static String excelFilePath;
    public static String excelFolderPath;
    public static File folder;
    public static File htmlFolder;
    public static String  folderPath;
    public static String htmlFolderPath;
    public static String htmlFileName;
    static ReportManager reportManager;
    public static boolean reloginStatus = false;
    public static String currentDirectory = System.getProperty("user.dir");
    public static String FullPathUPMData = currentDirectory + "/src/test/resources/testDataFiles/Onboarding_IDs.xlsx";
    public static String FullPathUPMDataIOS = currentDirectory + "/src/test/resources/testDataFiles/IOS_Onboarding_IDs.xlsx";
    public static String FullPathOnboardingDataSuperWeb = currentDirectory + "/src/test/resources/testDataFiles/SuperWeb_Onboarding_IDs.xlsx";
    public static String ID_UPM;
    public static String Mobile_UPM;
    public static String FatherMobile_UPM;
    public static String executionLocation;
    public static boolean UPM_Flag = true;
    public static String RuntimeReportFileName;
    public static String mailBody;
    public static String propFilePath = "src/main/resources/properties/variables.properties";
    public static List<String> listOfExcelFiles = new ArrayList<String>();
    public static List<String> listOfHtmlFiles = new ArrayList<String>();
    public static  String txtPath = "reportPaths.txt"; // File to store HTML paths
    public static  boolean sendEmail = Boolean.parseBoolean(System.getProperty("CleanExcel"));
    public static String portfolioName;
    public static Double traderValue;
    public static Double proValue;

    @BeforeSuite(alwaysRun = true)
    public void clearCustomReport() {
        boolean CleanExcel = Boolean.parseBoolean(System.getProperty("CleanExcel"));
        int Count = Integer.parseInt(Objects.requireNonNull(getPropValue("reportCounter", propFilePath)));
        System.out.println("before suite counter before update: " + Count);
        updatePropFile("reportCounter", String.valueOf(Count + 1), propFilePath);
        Count = Integer.parseInt(Objects.requireNonNull(getPropValue("reportCounter", propFilePath)));
        System.out.println("Counter before suite after update: " + Count);
        if (System.getProperty("os.name").contains("Windows")) {
            excelFolderPath = System.getProperty("user.dir") + "\\Execution_Summary\\";
            folder = new File(excelFolderPath);
            htmlFolderPath = System.getProperty("user.dir") + "\\AutomationReports\\";
            htmlFolder = new File(htmlFolderPath);
        } else {
            excelFolderPath = System.getProperty("user.dir") + "/Execution_Summary/";
            folder = new File(excelFolderPath);
            htmlFolderPath = System.getProperty("user.dir") + "/AutomationReports/";
            htmlFolder = new File(htmlFolderPath);
        }
        // Ensure the path ends with a slash
        folderPath = folder.getAbsolutePath();
        if (!folderPath.endsWith(File.separator)) {
            folderPath += File.separator;
        }
        for (final File fileEntry : Objects.requireNonNull(folder.listFiles())) {
            System.out.println("Folder path: " + folderPath + fileEntry.getName());
            listOfExcelFiles.add(folderPath + fileEntry.getName());
            if (CleanExcel && Count == 0) {
                ExcelReader.deleteAllRows(folderPath + fileEntry.getName());
            }

        }
    }

    @Parameters({"loginname", "password", "executionDevie", "newLogin"})
    @BeforeClass(alwaysRun = true)
    public static void setUp(String loginname, String password, String executionDevie, String newLogin) throws Exception {
        Instant start = Instant.now();
        System.out.println("Last Run Status is : " + executionStatus);
        System.out.println("loginStatus: " + loginStatus);
        System.out.println("login name: " + loginname);
        System.setProperty("otpStatic", otpStatic);
        System.out.println("otpStatic: " + otpStatic);
        RuntimeReportFileName = "Execution_Summary_Report";
        if (newLogin.equalsIgnoreCase("Yes")) {
            System.out.println("newLogin is Yes");
            System.out.println("create with new session");
            configEnv(executionDevie);
            if (!loginname.equalsIgnoreCase("None")) {
                System.out.println("loginName is Yes");
                if (device.equalsIgnoreCase("Web")) {
                    Weblogin(loginname, password);
                } else {
                    login(loginname, password, executionDevie);
                    for (int i = 0; i < 2; i++) {
                        if (!BaseTest.loginStatus) {
                            driver.quit();
                            System.out.println("i before config = " + i);
                            Thread.sleep(10000);
                            configEnv(executionDevie);
                            login(loginname, password, executionDevie);
                            System.out.println("i after config = " + i);
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        else if (newLogin.equalsIgnoreCase("No") && !device.equalsIgnoreCase("Web")) {
            System.out.println("newLogin is No");
            if (upmProduct_flag && (driver != null)) {
                utils.killAndLaunchApp(driver);
            } else if ((driver == null || !loginStatus) && !loginname.equalsIgnoreCase("None")) {
                System.out.println("driver is null");
                System.out.println("loginStatus : " + loginStatus);
                System.out.println("create new session");
                configEnv(executionDevie);
                if (!loginname.equalsIgnoreCase("None")) {
                    login(loginname, password, executionDevie);
                }
            } else if (!executionStatus.equalsIgnoreCase("Success") && !loginname.equalsIgnoreCase("none")) {
                System.out.println("executionStatus : " + executionStatus);
                System.out.println("relogin with same session - resetDriver");
                new Pages.Superapp.IOS.LoginPage(driver).reLogin(loginname, password, executionDevie);
            } else if (loginname.equalsIgnoreCase("none")) {
                System.out.println("the app will close and open again now 1");
                utils.killAndLaunchApp(driver);
            }
        } else if (newLogin.equalsIgnoreCase("No") && device.equalsIgnoreCase("Web")) {
            driver.browser().navigateToURL(baseURL);
        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }

    @BeforeMethod
    public void beforeMethod(ITestContext context, ITestResult result) throws Exception {
        String filePath;
        File SRCPath;
        File DescPath;
        executionSummary = "None";
        boolean DynamicReportStatus = Boolean.parseBoolean(System.getProperty("DynamicReport"));
        if (System.getProperty("os.name").contains("Windows")) {
            filePath = System.getProperty("user.dir") + "\\Execution_Summary\\";
        } else {
            filePath = System.getProperty("user.dir") + "/Execution_Summary/";
        }
        System.out.println(filePath);
        String packageName = result.getTestClass().getRealClass().getPackage().getName();
        System.out.println("Running Test from Package: " + packageName);
        packageName = packageName.replace(".", "_");
        File DownloadFile = new File(filePath, packageName + ".xlsx");
        SRCPath = new File(excelFolderPath+"Execution_Summary_Report.xlsx");
        DescPath = new File(excelFolderPath + packageName + ".xlsx");

        if (DynamicReportStatus) {
            if (!DownloadFile.exists()) {
                Files.copy(SRCPath, DescPath);
                System.out.println("new file: " + DescPath.getName());
            }
            RuntimeReportFileName = packageName;
        } else {
            RuntimeReportFileName = "Execution_Summary_Report";
        }
        listOfExcelFiles.add(DescPath.toString());

        ReportManager.ExecutionSuiteSummary();
    }

    @Parameters({"loginname", "password", "executionDevie"})
    @AfterClass(alwaysRun = true)
    public void resetDriver(String loginname, String password, String executionDevie) throws Exception {
        if (!device.equalsIgnoreCase("Web") && !upmProduct_flag) {
            System.out.println("Last Run Status is : " + executionStatus);
            System.out.println("username: " + loginname);
            System.out.println("password: " + password);
            System.out.println("loginStatus: " + loginStatus);
            //        executionStatus = "Success";
//            device = executionDevie;

            if (executionStatus.equalsIgnoreCase("Success")) {
                ReportManager.newNavigateToHome();
            }
        }
    }

    @AfterMethod(alwaysRun = true)
    //@AfterTest(alwaysRun = true)
    public void afterMethod() throws Exception {
        Instant start = Instant.now();
        reportManager = new ReportManager(driver);
        System.out.println("inside after math");
        if (!executionStatus.equalsIgnoreCase("Success") && (!errorText.equalsIgnoreCase("Network Error"))) {
            excelFilePath = excelFolderPath + RuntimeReportFileName + ".xlsx";
            System.out.println("excelPath: " + excelFilePath);
            FileInputStream inputStream = new FileInputStream(new File(excelFilePath));
            Workbook workbook = WorkbookFactory.create(inputStream);
            Sheet sheet = workbook.getSheet("Summary_Report");
            //int rowCount = TCCount;
            int rowCount = sheet.getLastRowNum();
            System.out.println("rowCount: in After Method" + rowCount);
            Cell cell2Update = sheet.getRow(rowCount).getCell(0);
            String testScript = cell2Update.getStringCellValue();
            inputStream.close();
            workbook.close();

            if (!executionStatus.equalsIgnoreCase("Success") && executionSummary.equalsIgnoreCase("None")) {
                ReportManager.LogResult("micFail", testScript, "Error on : " + testScript);
                ReportManager.TestCaseExecutiveSummary();
            }
            if (sendEmailStatus) {
                SendEmailWithAttachment.SendEmail();
            }
        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() throws Exception {
        ReportManager.ExecutionSuiteSummary();
        if (nonNull(driver))
            driver.quit();
        int Count = Integer.parseInt(Objects.requireNonNull(getPropValue("reportCounter", propFilePath)));
        System.out.println("after suite counter before update: " + Count);
        updatePropFile("reportCounter", String.valueOf(Count - 1), propFilePath);
//        System.setProperty("Counter", Integer.toString(Count - 1));
        Count = Integer.parseInt(Objects.requireNonNull(getPropValue("reportCounter", propFilePath)));
        System.out.println("after suite counter after update: " + Count);

        for (final File fileEntry : Objects.requireNonNull(folder.listFiles())) {
            listOfExcelFiles.add(fileEntry.toString());
        }
        // Convert list to a Set to remove duplicates
        Set<String> uniqueSet = new HashSet<>(listOfExcelFiles);

        // Convert back to a List if needed
        listOfExcelFiles = new ArrayList<>(uniqueSet);
        System.out.println("Size:" + listOfExcelFiles.size());

        if (Count == 0) {
            ReportManager.ConsolidatedSummary();
            if(sendEmail){
                SendEmailWithAttachment.SendEmail(mailBody);
            }
        }
    }

    public static void configEnv(String executionDevie) {
        Instant start = Instant.now();
        reportManager = new ReportManager(driver);
        AppEnv = (System.getProperty("applicationENV"));
        sendEmailStatus = (Boolean.parseBoolean(System.getProperty("sendEmailStatus")));
        executionStatus = "Success";
        baseURL = (System.getProperty("baseURL"));
        OSVersion = (System.getProperty("OSVersion"));
        BrowserType = (System.getProperty("BrowserVersion"));
        device = executionDevie;
        executionLocation = System.getProperty("executionLocation");
        System.out.println("Address is : " + executionLocation);
        if (executionLocation.equalsIgnoreCase("local")) {
            localSetup(device);
        }
        else if (executionLocation.equalsIgnoreCase("browserstack")) {
            browserStackSetup();
            if (Objects.equals(device, "Android")) {
                androidSetup();
            } else if (Objects.equals(device, "IOS")) {
                iosSetup();
            }
        }
        if (Objects.equals(device, "Web")) {
            webSetup();
        }
        if (driver != null && Objects.equals(device, "Web")) {
            driver.quit();
        }
        driver = new SHAFT.GUI.WebDriver();
        System.out.println(">>>>>> driver initialized <<<<<<");
        System.out.println(System.getProperty("executionLocation"));
        if (device.equalsIgnoreCase("web")) {
            try {
                driver.browser().navigateToURL(baseURL);
                driver.browser().navigateToURL(baseURL);
            }catch (org.openqa.selenium.TimeoutException e){
                driver.browser().navigateToURL(baseURL);
            }
//            try {
//                Thread.sleep(30000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            Actions action = new Actions(driver.getDriver());
//            action.keyDown(Keys.CONTROL).sendKeys("l").keyUp(Keys.CONTROL)
//                    .sendKeys(Keys.RETURN)
//                    .perform();
        } else if (System.getProperty("executionLocation").equalsIgnoreCase("local")) {
            utils.killAndLaunchApp(driver);
        }
        Instant stop = Instant.now();
        Duration d = Duration.between(start, stop);
        String methodName = Thread.currentThread().getStackTrace()[1].getMethodName();
        System.out.println(methodName + " method time in seconds: " + d.toSeconds());
    }

    public void navigateToHomePage() {

        driver.browser().navigateToURL(baseURL);
        JavascriptExecutor js = (JavascriptExecutor) driver.getDriver();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        new SideBarMenuPage(driver).handleKycPopup();
//        js.executeScript("arguments[0].click();",driver.getDriver().findElement(By.xpath("//button[contains(text(),'sit')]")));
//        JavascriptExecutor js = (JavascriptExecutor) ( driver.getDriver());
//        String zoom = "document.body.style.zoom = '80.0%'";
//        js.executeScript(zoom);
    }

    public static void updatePropFile(String propName, String newValue, String propFilePath) {
        try {
            // Load existing properties
            Properties props = new Properties();
            FileInputStream in = new FileInputStream(propFilePath);
            props.load(in);
            in.close();

            // Update the property value
            props.setProperty(propName, newValue);

            // Save the updated properties back to file
            FileOutputStream out = new FileOutputStream(propFilePath);
            props.store(out, "Updated property file");
            out.close();

            System.out.println("Property updated successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String  getPropValue(String propName, String propFilePath) {
        Properties props = new Properties();
        try (FileInputStream input = new FileInputStream(propFilePath)) {
            props.load(input);
            return props.getProperty(propName); // Return the property value
        } catch (IOException e) {
            e.printStackTrace();
            return null; // Return null if there's an error
        }
    }

    public static void login(String loginname, String password, String executionDevie) {
        System.out.println(loginname);
        System.out.println(password);
        try {
            ReportManager.CreateResultFile("superAppLogin", "appLogin");
            if (System.getProperty("executionLocation").equalsIgnoreCase("browserstack")) {
                new Pages.Superapp.IOS.LoginPage(driver).login(loginname, password);
            } else {
                new Pages.Superapp.IOS.LoginPage(driver).localLogin(loginname, password);
            }
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Login to App", "Error on Login: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    private static final By kycPopup = By.xpath("//*[text()='KYC expired!']/../preceding-sibling::div[2]/button");

    public static void handleKycPopup() {
//        try {
//            if (driver.getDriver().findElement(kycPopup).isDisplayed()) {
//                driver.getDriver().findElement(kycPopup).click();
//            }
//        }catch (Exception e){
//
//        }
    }

    public static void Weblogin(String loginname, String password) {
        System.out.println(loginname);
        System.out.println(password);
        try {
            ReportManager.CreateResultFile("superWebLogin", "WebLogin");
            if(baseURL.contains("arcwebuat")){
                new WebLogin(driver).WebLogin(loginname, password);
                new LoginPage(driver).enterOTP(OtpReader.otpReader(driver,"NotUCM"));
                sleep(3);
                new LandingPage(driver).clickUserAvatar();
                sleep(3);
                new LandingPage(driver).clickLogout();
                new WebLogin(driver).WebLoginUAT(loginname, password);
            }else{
                new WebLogin(driver).WebLogin(loginname, password);
                new LoginPage(driver).enterOTP(OtpReader.otpReader(driver,"NotUCM"));
                handleKycPopup();
            }

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Login to App", "Error on Login: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void sleep(int seconds) {
        try {
            Thread.sleep(1000 * seconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void loginWithUserNameAndPassword(String loginname, String password) {
        System.out.println(loginname);
        System.out.println(password);
        try {
            new LoginPage(driver).validateLoginPage().loginWithUserNameAndPassword(loginname, password);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Login to App", "Error on Login: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void webSetup() {
        //String ss="Windows 11";

        SHAFT.Properties.platform.set().targetPlatform(OSVersion)
                .enableBiDi(false);
        SHAFT.Properties.web.set().headlessExecution(false)
                .targetBrowserName(BrowserType);
        SHAFT.Properties.web.set().incognitoMode(true);
    }
    public static int value;
    public static void localSetup(String device) {
        SHAFT.Properties.allure.set().customLogo(System.getProperty("user.dir") + "/AutomationReports/Logo/ARCap.jpg")
                .customTitle("ARC Automation Report")
                .accumulateReports(false);

        if(AppEnv.equalsIgnoreCase("PROD") && device.equalsIgnoreCase("web")){
            value = 240;
        } else {
            value = 35;
        }
        SHAFT.Properties.timeouts.set().pageLoadTimeout(value);
        SHAFT.Properties.timeouts.set().browserNavigationTimeout(value);
        SHAFT.Properties.timeouts.set().defaultElementIdentificationTimeout(value);
        SHAFT.Properties.timeouts.set().defaultElementIdentificationTimeout(value);
        SHAFT.Properties.visuals.set().videoParamsRecordVideo(false);
        if (device.equalsIgnoreCase("web")) {
            SHAFT.Properties.platform.set().executionAddress(System.getProperty("executionLocation"));
        }
        else if (device.equalsIgnoreCase("android")) {
            SHAFT.Properties.platform.set().executionAddress(System.getProperty("localAppium"))
                    .targetPlatform("android");
            SHAFT.Properties.mobile.set().automationName("UIAutomator2")
                    .deviceName(System.getProperty("localAndroidDeviceName"))
                    .udid(System.getProperty("localAndroidUuid"))
                    .appPackage("com.alrajhicapital")
//                    .appActivity("com.alrajhicapital.MainActivity")
//                    .app(System.getProperty("localAndroidApp"))
            ;
        }
        else if (device.equalsIgnoreCase("IOS")) {
            SHAFT.Properties.platform.set().executionAddress(System.getProperty("localAppium"))
                    .targetPlatform("IOS");
            SHAFT.Properties.mobile.set().udid(System.getProperty("localIOSUuid"))
                    .automationName("XCUITest")
                    .appPackage("com.alrajhicapital.capital")
                    .platformVersion(System.getProperty("localIOSVersion"));
        }

    }

    public static void browserStackSetup() {
        SHAFT.Properties.platform.set().executionAddress(System.getProperty("executionLocation"));
        SHAFT.Properties.reporting.set().captureWebDriverLogs(true);
        SHAFT.Properties.timeouts.set().defaultElementIdentificationTimeout(35);
        SHAFT.Properties.allure.set().customLogo(System.getProperty("user.dir") + "/Logo/ARCap.png")
                .customTitle("ARC Superapp")
                .accumulateReports(false)
                .accumulateHistory(false);
        SHAFT.Properties.browserStack.set().accessKey(System.getProperty("accessKey"))
                .username(System.getProperty("username"))
                .networkLogs(true)
                .debug(Boolean.parseBoolean(System.getProperty("debug")))
                .enableBiometric(Boolean.parseBoolean(System.getProperty("enableBioMetric")))
                .networkLogs(true);
    }

    public static void androidSetup() {
        SHAFT.Properties.platform.set().targetPlatform(Platform.ANDROID.name());
        SHAFT.Properties.mobile.set().automationName(AutomationName.ANDROID_UIAUTOMATOR2);
        SHAFT.Properties.browserStack.set().appUrl(System.getProperty("appUrl"))
                .deviceName(System.getProperty("deviceName"))
                .platformVersion(System.getProperty("platformVersion"))
                .appName(System.getProperty("appName")).appName(System.getProperty("appName")).acceptInsecureCerts(true);;
    }

    public static void iosSetup() {
        SHAFT.Properties.platform.set().targetPlatform(Platform.IOS.name());
        SHAFT.Properties.mobile.set().automationName(AutomationName.IOS_XCUI_TEST);
        SHAFT.Properties.browserStack.set().appUrl(System.getProperty("appUrl_IOS"))
                .deviceName(System.getProperty("deviceName_IOS"))
                .platformVersion(System.getProperty("platformVersion_IOS"))
                .appName(System.getProperty("appName_IOS"))
                .acceptInsecureCerts(false);
    }

    public static String captureScreenShotMobAndriod(SHAFT.GUI.WebDriver driver, String screenshotName) {
        try {
            Thread.sleep(1500);
            String imagesDirectory = "./AutomationReports/screenShots" + "/";
            //String imagesDirectory = System.getProperty("user.dir") + "/screenShots" + "/";
            Calendar calander = Calendar.getInstance();
            SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yy_hh_mm_ss");
            File src = ((TakesScreenshot) driver.getDriver()).getScreenshotAs(OutputType.FILE);
            String dest = imagesDirectory + screenshotName + "-" + formater.format(calander.getTime()) + ".png";
            File destination = new File(dest);
            FileUtils.copyFile(src, destination);
            return dest;
        } catch (Exception e) {
            System.out.println(e.toString());
            return e.toString();
        }
    }

    public static void writeDatainExcel(String scriptName, String currentStatus, String reportPath) {
        excelFilePath = excelFolderPath + RuntimeReportFileName + ".xlsx";

        try {
            FileInputStream inputStream = new FileInputStream(new File(excelFilePath));
            Workbook workbook = WorkbookFactory.create(inputStream);
            Sheet sheet = workbook.getSheet("Summary_Report");
            int rowCount = sheet.getLastRowNum();
            Row row = sheet.createRow(++rowCount);
            Cell celltoupdate = row.createCell(0);
            celltoupdate.setCellValue(scriptName);
            celltoupdate = row.createCell(1);
            celltoupdate.setCellValue(currentStatus);
            celltoupdate = row.createCell(2);
            celltoupdate.setCellValue(reportPath);
            inputStream.close();
            FileOutputStream outputStream = new FileOutputStream(excelFilePath);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();

        } catch (IOException | EncryptedDocumentException ex) {
            ex.printStackTrace();
        }
    }

    public static void updateResult(String currentStatus) {

        excelFilePath = excelFolderPath + RuntimeReportFileName + ".xlsx";

        try {
            FileInputStream inputStream = new FileInputStream(new File(excelFilePath));
            Workbook workbook = WorkbookFactory.create(inputStream);

            Sheet sheet = workbook.getSheet("Summary_Report");
            int rowCount = sheet.getLastRowNum();
            //int rowCount = TCCount;
            Cell cell2Update = sheet.getRow(rowCount).getCell(0);
            String testScript = cell2Update.getStringCellValue();
            //System.out.println(testScript);
            System.out.println(currentStatus);
            if (!testScript.contains("Login") && (currentStatus.equalsIgnoreCase("Success"))) {
                cell2Update = sheet.getRow(rowCount).getCell(1);
                cell2Update.setCellValue("Pass");
            } else if ( !testScript.contains("Login") &&(currentStatus.equalsIgnoreCase("Skip"))) {
                cell2Update = sheet.getRow(rowCount).getCell(1);
                cell2Update.setCellValue("Skip");
            } else {
                cell2Update = sheet.getRow(rowCount).getCell(1);
                cell2Update.setCellValue("Fail");
            }

            inputStream.close();
            FileOutputStream outputStream = new FileOutputStream(excelFilePath);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();

        } catch (IOException | EncryptedDocumentException ex) {
            ex.printStackTrace();
        }
    }

}



