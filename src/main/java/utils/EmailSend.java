package utils;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;

public class EmailSend {

    public static void sendEmailWithReport(String reportPath, String summary, String testName) {

        final String fromEmail = "rohit.negi@magicbricks.com";
        final String password = "cnkw qatq pgxm hcri";
        final String toEmail = "rohit.negi@magicbricks.com,pankaj.dhammi@magicbricks.com,ankur.tyagi@magicbricks.com,dhiraj.harpalani@magicbricks.com,ashish.dixit@magicbricks.com,ankur.nigam@magicbricks.com,jitendra.chauhan1@magicbricks.com,varsha.chauhan@magicbricks.com,diksha1@magicbricks.com,anurag.kumar2@magicbricks.com,deepak.kumar1@magicbricks.com,anand.singh4@magicbricks.com,neeraj.kandwal@magicbricks.com";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        session.setDebug(true);

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("Automation Test Execution Report");

            // ---------------- TIMER START ----------------
            long startTime = System.currentTimeMillis();

            int totalPassed = 0;
            int totalFailed = 0;
            int totalSkipped = 0;

            // ---------------- TABLE ----------------
            StringBuilder tableHtml = new StringBuilder();

            tableHtml.append("<table border='1' cellpadding='5' cellspacing='0' style='border-collapse: collapse;'>")

                    // TEST NAME HEADER
                    .append("<tr style='background-color:#d9edf7;'>")
                    .append("<th colspan='5'>").append(testName).append("</th>")
                    .append("</tr>")

                    // COLUMN HEADER
                    .append("<tr style='background-color:#f2f2f2;'>")
                    .append("<th>Class</th><th>Passed</th><th>Failed</th><th>Skipped</th><th>Total</th>")
                    .append("</tr>");

            String[] classEntries = summary.split("\n\n");

            for (String classEntry : classEntries) {
                String[] lines = classEntry.split("\n");

                if (lines.length >= 4) {

                    String className = lines[0]
                            .replace("Test Class Name: ", "")
                            .replace("Class: ", "")
                            .trim();

                    int passed = Integer.parseInt(lines[1].replace("Passed: ", "").trim());
                    int failed = Integer.parseInt(lines[2].replace("Failed: ", "").trim());
                    int skipped = Integer.parseInt(lines[3].replace("Skipped: ", "").trim());

                    int rowTotal = passed + failed + skipped;

                    totalPassed += passed;
                    totalFailed += failed;
                    totalSkipped += skipped;

                    tableHtml.append("<tr>")
                            .append("<td>").append(className).append("</td>")
                            .append("<td>").append(passed).append("</td>")
                            .append("<td>").append(failed).append("</td>")
                            .append("<td>").append(skipped).append("</td>")
                            .append("<td>").append(rowTotal).append("</td>")
                            .append("</tr>");
                }
            }

            // ---------------- SUMMARY ----------------
            int totalTests = totalPassed + totalFailed + totalSkipped;

            double passPercent = (totalTests == 0) ? 0
                    : ((double) totalPassed / totalTests) * 100;

            long endTime = System.currentTimeMillis();
            long durationMs = endTime - startTime;
            long minutes = (durationMs / 1000) / 60;
            long seconds = (durationMs / 1000) % 60;

            tableHtml.append("<tr style='background-color:#ffeeba; font-weight:bold;'>")
                    .append("<td>Total</td>")
                    .append("<td>").append(totalPassed).append("</td>")
                    .append("<td>").append(totalFailed).append("</td>")
                    .append("<td>").append(totalSkipped).append("</td>")
                    .append("<td>").append(totalTests).append("</td>")
                    .append("</tr>")

                    .append("<tr style='background-color:#d4edda; font-weight:bold;'>")
                    .append("<td>Pass %</td>")
                    .append("<td colspan='4'>")
                    .append(String.format("%.2f", passPercent)).append("%</td>")
                    .append("</tr>");

                
            tableHtml.append("</table>");

            // ---------------- EMAIL BODY ----------------
            MimeBodyPart bodyPart = new MimeBodyPart();

            String bodyContent =
                    "<html><body>"
                            + "<p>Hi Team,</p>"
                            + "<p><b>Automation Execution Summary:</b></p>"
                            + tableHtml
                            + "<p>Please find the attached Extent Report.</p>"
                            + "<p>Regards,<br>Automation Bot</p>"
                            + "</body></html>";

            bodyPart.setContent(bodyContent, "text/html");

            // ---------------- ATTACHMENT ----------------
            MimeBodyPart attachmentPart = new MimeBodyPart();
            DataSource source = new FileDataSource(reportPath);
            attachmentPart.setDataHandler(new DataHandler(source));
            attachmentPart.setFileName("ExtentReport.html");

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(bodyPart);
            multipart.addBodyPart(attachmentPart);

            message.setContent(multipart);

            Transport.send(message);

            System.out.println("Email Sent Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}