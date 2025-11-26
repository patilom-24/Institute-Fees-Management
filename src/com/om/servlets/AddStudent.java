/*package com.om.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.om.beans.StudentBean;
import com.om.dao.StudentDao;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class AddStudent extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the input data from the form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String sex = request.getParameter("sex");
        String[] courses = request.getParameterValues("course[]");
        String course = String.join(", ", courses);
        int fee = Integer.parseInt(request.getParameter("fee"));
        int paid = Integer.parseInt(request.getParameter("paid"));
        int due = Integer.parseInt(request.getParameter("due"));
        String address = request.getParameter("address");
        String contact = request.getParameter("contact");

        // Create a StudentBean object
        StudentBean bean = new StudentBean(name, email, sex, course, fee, paid, due, address, contact);

        // Save student data to the database
        int status = StudentDao.save(bean);

        // Prepare response HTML
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Add Student</title>");
        out.println("<link rel='stylesheet' href='resources/bootstrap.min.css'/>");
        out.println("<link rel='stylesheet' href='style.css'/>");
        out.println("</head>");
        out.println("<body>");
        request.getRequestDispatcher("navaccountant.html").include(request, response);
        out.println("<div class='container'>");

        // Check if student was added successfully
        if (status > 0) {
            out.println("<h3>Student added successfully!</h3>");
            // Send the appropriate email based on the payment status
            if (paid == fee) {
                sendFullPaymentEmail(name, email, course, fee, paid, due);
            } else {
                sendPartialPaymentReminderEmail(name, email, course, fee, paid, due);
            }
        } else {
            out.println("<h3>Failed to add student. Please try again.</h3>");
        }

        // Display the form again
        request.getRequestDispatcher("AddStudentForm.html").include(request, response);
        out.println("</div>");
        request.getRequestDispatcher("footer.html").include(request, response);
        out.println("</body>");
        out.println("</html>");

        out.close();
    }

    // Utility method to send registration email for full payment
    private void sendFullPaymentEmail(String name, String email, String course, int fee, int paid, int due) {
        // SMTP server configuration
        String host = "smtp.gmail.com";  
        String fromEmail = "omp93481@gmail.com";  
        String appPassword = "fpbomlilljilquyw";  // Use your Gmail app password

        // Set up mail server properties
        Properties properties = new Properties();
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        // Create session with authentication
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, appPassword);
            }
        });

        try {
            // Create a new MimeMessage
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(email));
            message.setSubject("Registration Successful");

            // Compose the email content for full payment
            String emailContent = "<h2>Dear " + name + ",</h2>";
            emailContent += "<p>We are pleased to inform you that your registration at CodeCravers Academy has been successfully completed.</p>";
            emailContent += "<p><strong>Here are the details of your registration:</strong></p>";
            emailContent += "<ul>";
            emailContent += "<li><strong>Courses:</strong> " + course + "</li>";
            emailContent += "<li><strong>Total Fee:</strong> " + fee + "</li>";
            emailContent += "<li><strong>Paid Fee:</strong> " + paid + "</li>";
            emailContent += "</ul>";
            emailContent += "<p>Your payment has been successfully processed. Thank you for completing your fee payment.</p>";
            emailContent += "<p>If you have any questions, feel free to contact us at <strong>support@codecravers.com</strong>.</p>";
            emailContent += "<p>We look forward to your successful journey with us!</p>";
            emailContent += "<p>Best Regards,</p>";
            emailContent += "<p><strong>CodeCravers Academy Team</strong></p>";

            // Set the email content and send the email
            message.setContent(emailContent, "text/html");

            // Send email
            Transport.send(message);
            System.out.println("Registration email (Full Payment) sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Failed to send registration email.");
        }
    }

    // Utility method to send reminder email for partial payment
    private void sendPartialPaymentReminderEmail(String name, String email, String course, int fee, int paid, int due) {
        // SMTP server configuration
        String host = "smtp.gmail.com";  
        String fromEmail = "omp93481@gmail.com";  
        String appPassword = "fpbomlilljilquyw";  // Use your Gmail app password

        // Set up mail server properties
        Properties properties = new Properties();
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        // Create session with authentication
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, appPassword);
            }
        });

        try {
            // Create a new MimeMessage
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(email));
            message.setSubject("Registration succesfull");

            // Compose the email content for partial payment
            String emailContent = "<h2>Dear " + name + ",</h2>";
            emailContent += "<p>We are writing to remind you that you have an outstanding balance for your registration at CodeCravers Academy.</p>";
            emailContent += "<p><strong>Here are the details of your registration and payment status:</strong></p>";
            emailContent += "<ul>";
            emailContent += "<li><strong>Courses:</strong> " + course + "</li>";
            emailContent += "<li><strong>Total Fee:</strong> " + fee + "</li>";
            emailContent += "<li><strong>Paid Fee:</strong> " + paid + "</li>";
            emailContent += "<li><strong>Remaining Fee:</strong> " + due + "</li>";
            emailContent += "</ul>";
            emailContent += "<p><strong>Important:</strong> Please make the remaining payment of " + due + " as soon as possible to avoid any penalties or interruptions in your course access.</p>";
            emailContent += "<p>If you have any questions or need assistance, feel free to contact us at <strong>support@codecravers.com</strong>.</p>";
            emailContent += "<p>We look forward to your successful journey with us!</p>";
            emailContent += "<p>Best Regards,</p>";
            emailContent += "<p><strong>CodeCravers Academy Team</strong></p>";

            // Set the email content and send the email
            message.setContent(emailContent, "text/html");

            // Send email
            Transport.send(message);
            System.out.println("Reminder email (Partial Payment) sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Failed to send reminder email.");
        }
    }
}
*/
package com.om.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.om.beans.StudentBean;
import com.om.dao.StudentDao;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

// Twilio imports
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

//@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Twilio Account SID and Auth Token
    public static final String ACCOUNT_SID = "AC2067e0e3f98df00a4b3aa7e0d86a1cdb"; // Replace with your Twilio Account SID
    public static final String AUTH_TOKEN = "977d3000d42a8f0811031371de700b02";   // Replace with your Twilio Auth Token
    public static final String TWILIO_PHONE_NUMBER = "+17753695325"; // Replace with your Twilio phone number

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the input data from the form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String sex = request.getParameter("sex");
        String[] courses = request.getParameterValues("course[]");
        String course = String.join(", ", courses);
        int fee = Integer.parseInt(request.getParameter("fee"));
        int paid = Integer.parseInt(request.getParameter("paid"));
        int due = Integer.parseInt(request.getParameter("due"));
        String address = request.getParameter("address");
        String contact = request.getParameter("contact");

        // Create a StudentBean object
        StudentBean bean = new StudentBean(name, email, sex, course, fee, paid, due, address, contact);

        // Save student data to the database
        int status = StudentDao.save(bean);

        // Prepare response HTML
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Add Student</title>");
        out.println("<link rel='stylesheet' href='resources/bootstrap.min.css'/>");
        out.println("<link rel='stylesheet' href='style.css'/>");
        out.println("</head>");
        out.println("<body>");
        request.getRequestDispatcher("navaccountant.html").include(request, response);
        out.println("<div class='container'>");

        // Check if student was added successfully
        if (status > 0) {
            out.println("<h3>Student added successfully!</h3>");
            // Send an SMS notification
            sendSms(contact, "Hello " + name + ",from om patil your registration for the course(s) (" + course + ") is successful. Thank you!");

            // Send the appropriate email based on the payment status
           /*if (paid == fee) {
                sendFullPaymentEmail(name, email, course, fee, paid, due);
            } else {
                sendPartialPaymentReminderEmail(name, email, course, fee, paid, due);
            }*/
        } else {
            out.println("<h3>Failed to add student. Please try again.</h3>");
        }

        // Display the form again
        request.getRequestDispatcher("AddStudentForm.html").include(request, response);
        out.println("</div>");
        request.getRequestDispatcher("footer.html").include(request, response);
        out.println("</body>");
        out.println("</html>");

        out.close();
    }

    // Utility method to send SMS using Twilio
    private void sendSms(String toPhoneNumber, String messageContent) {
        try {
            // Add default country code if not already present
            if (!toPhoneNumber.startsWith("+")) {
                toPhoneNumber = "+91" + toPhoneNumber; // Replace "+91" with your default country code
            }

            // Initialize Twilio
            Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

            // Send SMS
            Message message = Message.creator(
                new PhoneNumber(toPhoneNumber),  // Recipient's phone number with country code
                new PhoneNumber(TWILIO_PHONE_NUMBER), // Your Twilio phone number
                messageContent                   // SMS content
            ).create();

            System.out.println("SMS sent successfully! Message SID: " + message.getSid());
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to send SMS: " + e.getMessage());
        }
    }

    // Email methods (sendFullPaymentEmail, sendPartialPaymentReminderEmail) remain unchanged
}
