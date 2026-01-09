package Pages.ProdValidation;

import java.io.*;
import java.util.Properties;

import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.activation.FileDataSource;

import jakarta.mail.BodyPart;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

import Tests.BaseTest;

public class SendEmailWithAttachment extends BaseTest {
    public static void SendEmail(String mailBody) throws IOException {

        final String username = "ejadaautomation@gmail.com";
        final String password = "nypm oiqy aekp joro";

        // setting gmail smtp properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // check the authentication
        Session session = Session.getInstance(props, new jakarta.mail.Authenticator() {
            protected jakarta.mail.PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });
        String FullPath;
        try {

            //String FullPath = System.getProperty("user.dir") + "\\AutomationReports\\TestExecutionSuiteSummary.html";

            FullPath = htmlFolderPath + BaseTest.reportName + ".html";

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("ejadaautomation@gmail.com"));

            // recipients email address
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse("vkumar@ejada.com,mabouaamer@ejada.com"));

            // add the Subject of email
            message.setSubject("Automation || Execution Result || Build Sample");

            String textBody = """
                    Dear All,

                    Please find the Consolidated Execution Report.

                    Regards,

                    ARC Automation Team.""";
            // Create a multipart message
            MimeMultipart multipart = new MimeMultipart();

            // Part 1: Plain text message
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(textBody);

            // Part 2: HTML message
            MimeBodyPart htmlPart = new MimeBodyPart();
            htmlPart.setContent(mailBody, "text/html");

            // attach the file
//            MimeBodyPart mimeBodyPart = new MimeBodyPart();
//            mimeBodyPart.attachFile(new File(FullPath));
//            multipart.addBodyPart(mimeBodyPart);

            // Add both parts to the email
//            multipart.addBodyPart(textPart);
            multipart.addBodyPart(htmlPart);
            // Convert list to a Set to remove duplicates
//            Set<String> uniqueSet = new HashSet<>(listOfHtmlFiles);
//
//            // Convert back to a List if needed
//            listOfHtmlFiles = new ArrayList<>(uniqueSet);

            // Part 3: Attach multiple files
//            for (String filePath : listOfHtmlFiles) {
//                System.out.println("html file in sendMail: "+filePath);
//                File file = new File(filePath);
//                if (file.exists()) {
//                    MimeBodyPart attachmentPart = new MimeBodyPart();
//                    DataSource source = new FileDataSource(file);
//                    attachmentPart.setDataHandler(new DataHandler(source));
//                    attachmentPart.setFileName(file.getName()); // Set file name
//                    multipart.addBodyPart(attachmentPart);
//                } else {
//                    System.out.println("File not found: " + filePath);
//                }
//            }

            // Part 3: Attach multiple files
            try (BufferedReader br = new BufferedReader(new FileReader(txtPath))) {
                String htmlPath;
                while ((htmlPath = br.readLine()) != null) {
                    System.out.println("html file is : " + htmlPath);
                    File file = new File(htmlPath);
                    if (file.exists()) {
                        MimeBodyPart attachmentPart = new MimeBodyPart();
                        DataSource source = new FileDataSource(file);
                        attachmentPart.setDataHandler(new DataHandler(source));
                        attachmentPart.setFileName(file.getName()); // Set file name
                        multipart.addBodyPart(attachmentPart);
                    } else {
                        System.out.println("File not found: " + htmlPath);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }


            // Set the email content
            message.setContent(multipart);

            Transport.send(message);

            System.out.println("Email Sent Successfully");
            // Delete the paths from TXT file Paths
            try ( FileWriter writer = new FileWriter(txtPath, false)) { // false = overwrite mode
                writer.write(""); // Write empty content to clear the file
                System.out.println("File content deleted successfully.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (MessagingException e) {
            e.printStackTrace();

        }
    }

    public static void SendEmail() throws IOException {

        final String username = "ejadaautomation@gmail.com";
        final String password = "nypm oiqy aekp joro";

        // setting gmail smtp properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // check the authentication
        Session session = Session.getInstance(props, new jakarta.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });
        String FullPath;
        try {
            //String FullPath = System.getProperty("user.dir") + "\\AutomationReports\\TestExecutionSuiteSummary.html";
            if (System.getProperty("os.name").contains("Windows")) {
                FullPath = System.getProperty("user.dir") + "\\AutomationReports\\" + BaseTest.reportName + ".html";
            } else {
                FullPath = System.getProperty("user.dir") + "/AutomationReports/" + BaseTest.reportName + ".html";

            }
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("ejadaautomation@gmail.com"));

            // recipients email address
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse("vkumar@ejada.com,abdelazizk@alrajhi-capital.sa,mjohn@ejada.com"));

            // add the Subject of email
            message.setSubject("Production Health Check Failure Report");

            Multipart multipart = new MimeMultipart();

            // add the body message
            BodyPart bodyPart = new MimeBodyPart();
            bodyPart.setText("Dear All, " + "\n\n" + "Please find the attached Production Health Check Failure Report." + "\n\n" + "Regards" + "\n\n" + "ARC Automation Team.");
            multipart.addBodyPart(bodyPart);

            // attach the file
            MimeBodyPart mimeBodyPart = new MimeBodyPart();
            mimeBodyPart.attachFile(new File(FullPath));
            multipart.addBodyPart(mimeBodyPart);

            message.setContent(multipart);

            Transport.send(message);

            System.out.println("Email Sent Successfully");

        } catch (MessagingException e) {
            e.printStackTrace();

        }
    }
}