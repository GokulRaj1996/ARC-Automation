package Helper;

import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import jakarta.mail.*;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Properties;
import jakarta.mail.internet.MimeMultipart;

public class OtpReader {

    public static Boolean smsFlag = Boolean.FALSE;
    public static Boolean mailFlag = Boolean.FALSE;
    public static String otpStatic = System.getProperty("otpStatic");
    public static String otpLogin = System.getProperty("otpLogin");
    public static String applicationENV = System.getProperty("applicationENV");
    public static final By otpContainer = By.id("com.alrajhicapital:id/otp_verification_otp_container");
    public static final By cvv = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_container");
    public static String otpReader() {
        return null;
    }

    public static void sendAction(SHAFT.GUI.WebDriver driver, String otp){
        Actions actions = new Actions(driver.getDriver());
        if (StringUtils.isNotEmpty(otp))
        {
            utils.waitForElementToPresent(driver,otpContainer,10);
            actions.sendKeys(otp).perform();
        }
    }

    public static void sendAction_card(SHAFT.GUI.WebDriver driver, String otp){
        Actions actions = new Actions(driver.getDriver());
        utils.waitForElementToPresent(driver,cvv,6);
            actions.sendKeys(otp).perform();

    }
    public static String otpReader(SHAFT.GUI.WebDriver driver ,String productType) throws InterruptedException {
        System.out.println("otpStatic inside otpReader: " +System.getProperty("otpStatic"));
        String otp = null;
        if(System.getProperty("otpStatic").equalsIgnoreCase("true") ) {
            System.out.println("The OTP is 0901" );
            otp = "0901";
//            Thread.sleep(2000);
        }

        else if (System.getProperty("otpStatic").equalsIgnoreCase("false") || applicationENV.equalsIgnoreCase("PROD")){

            // Your email credentials
            final String host = "imap.gmail.com";
            final String username = "ejadaautomation@gmail.com";
            final String password = "nypm oiqy aekp joro";
            final String username_ucm = "ejadaautomation3@gmail.com";
            final String password_ucm = "fahl zvex kxow khra";

            // Set properties for the IMAP server
            Properties properties = new Properties();
            properties.put("mail.imap.host", host);
            properties.put("mail.imap.port", "993");
            properties.put("mail.imap.starttls.enable", "true");
            properties.put("mail.imap.ssl.enable", "true");
            properties.put("mail.imap.connectiontimeout", "10000");  // Connection timeout in ms
            properties.put("mail.imap.timeout", "10000");           // Socket timeout in ms
            properties.put("mail.imap.partialfetch", "false");      // Disable partial fetch
            properties.put("mail.imap.fetchsize", "2097152");       // 2 MB fetch size
            try {
                Thread.sleep(Duration.ofSeconds(25));
                // Establish a session
                Session session = Session.getInstance(properties);
//                session.setDebug(true);
                // Connect to the store
                Store store = session.getStore("imap");

                if (productType.equalsIgnoreCase("NotUCM")) {
                    store.connect(host, username, password);
                } else if (productType.equalsIgnoreCase("UCM")) {
                    store.connect(host, username_ucm, password_ucm);
                }

                // Open the inbox folder
                Folder inbox = store.getFolder("INBOX");
                inbox.open(Folder.READ_WRITE);

                // Fetch messages
                Message[] messages = inbox.getMessages();
                System.out.println("Number of emails: " + messages.length);

                // Iterate through messages
                for (int i = messages.length - 1; i >= 0; i--) {
                    Message message = messages[i];
                    Address[] from = message.getFrom();
                    System.out.println("From: " + from[0].toString());
                    String subject = message.getSubject();
                    if(productType.equalsIgnoreCase("mokafaa") && from[0].toString().equalsIgnoreCase("no-reply@alrajhibank.com.sa")) {
                        System.out.println("Subject: " + subject);
                        String content = getTextFromMessage(message);
                        // Extract OTP using regex
                        otp = extractOTP(content);
                        if (otp != null) {
                            System.out.println("Extracted OTP: " + otp);
                            break; // Stop after finding the first OTP
                        }
                    }
                    else if (subject != null && (subject.contains("SMSForwarder"))) { // Filter based on subject
                        System.out.println("Subject: " + subject);

                        String content = getTextFromMessage(message);
                        // set mail and sms flag for notification cases
                        if (content.contains("Cash Transfer")) {
                            smsFlag = Boolean.TRUE;
                            mailFlag = Boolean.TRUE;
                            System.out.println("sms flag= " + smsFlag);
                            System.out.println("mail flag= " + mailFlag);
                        }

                        // Extract OTP using regex
                        otp = extractOTP(content);
                        if (otp != null) {
                            System.out.println("Extracted OTP: " + otp);
                            break; // Stop after finding the first OTP
                        }
                    }
                    // delete used/read otp mail
                    message.setFlag(Flags.Flag.DELETED, true);
                }

                // Close connections
                inbox.close(false);
                store.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return otp;
    }

    // Utility to extract text from an email
    private static String getTextFromMessage(Message message) throws Exception {
        if (message.isMimeType("text/plain")) {
            // Use InputStreamReader to read content fully
            InputStream is = message.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            return content.toString().trim();
        } else if (message.isMimeType("text/html")) {
            return org.jsoup.Jsoup.parse(message.getContent().toString()).text(); // Strip HTML tags
        } else if (message.isMimeType("multipart/*")) {
            MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
            return getTextFromMimeMultipart(mimeMultipart);
        }
        return "";
    }
    private static String getTextFromMimeMultipart(MimeMultipart mimeMultipart) throws Exception {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < mimeMultipart.getCount(); i++) {
            BodyPart bodyPart = mimeMultipart.getBodyPart(i);
            if (bodyPart.isMimeType("text/plain")) {
                result.append(bodyPart.getContent());
            } else if (bodyPart.isMimeType("text/html")) {
                result.append(org.jsoup.Jsoup.parse(bodyPart.getContent().toString()).text());
            } else if (bodyPart.getContent() instanceof MimeMultipart) {
                result.append(getTextFromMimeMultipart((MimeMultipart) bodyPart.getContent()));
            }
        }
        return result.toString();
    }

    // Utility to extract OTP using regex
    private static String extractOTP(String content) {
        String regex = "\\b\\d{3,6}\\b"; // Matches a 4 to 6 digit number
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
        java.util.regex.Matcher matcher = pattern.matcher(content);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }
}
