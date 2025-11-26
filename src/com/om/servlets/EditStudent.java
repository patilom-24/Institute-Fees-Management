package com.om.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.om.beans.StudentBean;
import com.om.dao.StudentDao;

public class EditStudent extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        int rollno = Integer.parseInt(request.getParameter("rollno"));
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
        
        // Create StudentBean object
        StudentBean bean = new StudentBean(rollno, name, email, sex, course, fee, paid, due, address, contact, null);
        
        // Update student data in the database
        int status = StudentDao.update(bean);

        // Check if the fee has been fully paid
        if (paid == fee) {
            // Send email notification to the student
            sendEmail(email, name, fee, paid,course);
        }
        
        // Redirect to view student page
        response.sendRedirect("ViewStudent");
        
        out.close();
    }

    // Method to send email notification
    private void sendEmail(String recipientEmail, String studentName, int totalFee, int paidAmount,String course) {
        // SMTP server configuration (for Gmail in this case)
        String host = "smtp.gmail.com";
        final String from = "omp93481@gmail.com";  // Use your email address
        final String password = "fpbomlilljilquyw";  // Use your email password

        Properties properties = new Properties();
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        // Create a session with the SMTP server settings
        Session session = Session.getInstance(properties, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        try {
            // Compose the email message
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(recipientEmail));
            message.setSubject("Remaning fees of " + course+" paid Succesfully");
            message.setText("Dear " + studentName + ",\n\n"
                    + "We are pleased to inform you that your remaining fee has been successfully paid.\n\n"
                    + "Payment Details:\n"
                    + "Total Fee: Rs. " + totalFee + "\n"
                    + "Paid Fee: Rs. " + paidAmount + "\n\n"
                    + "Thank you for completing the payment. If you have any queries, feel free to reach out to us.\n\n"
                    + "Best regards,\n"
                    + "CodeCravers Team");

            // Send the email
            Transport.send(message);
            System.out.println("Payment confirmation email sent successfully to " + recipientEmail);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
