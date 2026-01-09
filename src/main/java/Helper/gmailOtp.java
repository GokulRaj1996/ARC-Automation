package Helper;
import javax.mail.*;
import javax.mail.internet.MimeMultipart;
import java.util.Properties;

public class gmailOtp {

        public static String otpReader(String productType) {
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

            String otp = null;
            try {
                // Establish a session
                Session session = Session.getInstance(properties);

                // Connect to the store
                Store store = session.getStore("imap");

                if (productType.equalsIgnoreCase("NotUCM")) {
                    store.connect(host,username,password);
                } else if (productType.equalsIgnoreCase("UCM")) {
                    store.connect(host,username_ucm,password_ucm);
                }

                // Open the inbox folder
                Folder inbox = store.getFolder("INBOX");
                inbox.open(Folder.READ_ONLY);

                // Fetch messages
                Message[] messages = inbox.getMessages();
                System.out.println("Number of emails: " + messages.length);

                // Iterate through messages
                for (int i = messages.length - 1; i >= 0; i--) {
                    Message message = messages[i];

                    String subject = message.getSubject();
                    if (subject != null && subject.contains("SMSForwarder")) { // Filter based on subject
                        System.out.println("Subject: " + subject);

                        String content = getTextFromMessage(message);
                        System.out.println("Email Content: " + content);


                        // Extract OTP using regex
                        otp = extractOTP(content);
                        // delete used/read otp mail
                        message.setFlag(Flags.Flag.DELETED, true);
                        if (otp != null) {
                            System.out.println("Extracted OTP: " + otp);
                            break; // Stop after finding the first OTP
                        }
                    }
                }

                // Close connections
                inbox.close(false);
                store.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return otp;
        }

        // Utility to extract text from an email
        private static String getTextFromMessage(Message message) throws Exception {
            if (message.isMimeType("text/plain")) {
                return message.getContent().toString();
            } else if (message.isMimeType("multipart/*")) {
                MimeMultipart mimeMultipart = (MimeMultipart) message.getContent();
                StringBuilder result = new StringBuilder();
                for (int i = 0; i < mimeMultipart.getCount(); i++) {
                    result.append(mimeMultipart.getBodyPart(i).getContent().toString());
                }
                return result.toString();
            }
            return "";
        }

        // Utility to extract OTP using regex
        private static String extractOTP(String content) {
            String regex = "\\b\\d{4,6}\\b"; // Matches a 4 to 6 digit number
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
            java.util.regex.Matcher matcher = pattern.matcher(content);
            if (matcher.find()) {
                return matcher.group();
            }
            return null;
        }

}
