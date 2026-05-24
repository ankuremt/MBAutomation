package oldutils;

import java.util.Properties;
import javax.activation.*;
import javax.mail.*;
import javax.mail.internet.*;

import listeners.TestListener;
import base.TestBase;

import java.io.File;

/*
public class EmailSend extends TestBase {

    public static void sendEmailWithReport(String toEmail) {

        final String fromEmail = "rohit.negi@magicbricks.com";
        final String password = "";  // your email app password

        String subject = "Automation Test Report";

        int total = TestListener.passedCount 
                  + TestListener.failedCount 
                  + TestListener.skippedCount;

        String bodyText =
                "<h2>Test Execution Summary</h2>"
                + "<table border='1' cellpadding='5' style='border-collapse:collapse;'>"
                + "<tr>"
                + "<th>Total</th>"
                + "<th>Passed</th>"
                + "<th>Failed</th>"
                + "<th>Skipped</th>"
                + "</tr>"
                + "<tr>"
                + "<td>" + total + "</td>"
                + "<td style='color:green;'>" + TestListener.passedCount + "</td>"
                + "<td style='color:red;'>" + TestListener.failedCount + "</td>"
                + "<td style='color:orange;'>" + TestListener.skippedCount + "</td>"
                + "</tr>"
                + "</table>"
                + "<br/>"
                + "<p>Extent Report is attached with this email.</p>";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail, "Test Automation"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);

            MimeBodyPart bodyPart = new MimeBodyPart();
            bodyPart.setContent(bodyText, "text/html");

            MimeBodyPart attachmentPart = new MimeBodyPart();
           // String filePath = "C:\\Users\\Rohit.Negi\\new\\eclipse-workspace\\mbsearch\\test-output\\ExtentReport.html";
            String filePath = System.getProperty("user.dir")
                    + File.separator + "test-output"
                    + File.separator + "ExtentReport.html";

            File file = new File(filePath);
            if (!file.exists()) {
                System.out.println("❌ Report file NOT found at: " + filePath);
                return;
            }

            DataSource source = new FileDataSource(file);
            attachmentPart.setDataHandler(new DataHandler(source));
            attachmentPart.setFileName("ExtentReport.html");

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(bodyPart);
            multipart.addBodyPart(attachmentPart);

            message.setContent(multipart);

            Transport.send(message);
            System.out.println("✅ Email sent successfully to " + toEmail);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
*/
