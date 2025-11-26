package com.om.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.NumberFormat;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.om.beans.StudentBean;
import com.om.dao.StudentDao;
import com.om.servlets.*;

public class DueFee extends HttpServlet {
    
    // Handle GET request to display students with due fees
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Due Fee</title>");
        out.println("<link rel='stylesheet' href='resources/bootstrap.min.css'/>");
        out.println("<link rel='stylesheet' href='style.css'/>");
        out.println("</head>");
        out.println("<body>");
        
        // Including navigation
        request.getRequestDispatcher("navaccountant.html").include(request, response);

        out.println("<div class='container'>");
        out.print("<h1>Students with Due Fees</h1>");
        
        // Fetch students with due fees from the database
        List<StudentBean> list = StudentDao.getDues();
        
        // Initialize totals for summary
        int totalStudents = list.size();
        int totalDue = 0;

        // Calculate total remaining fees
        for (StudentBean bean : list) {
            totalDue += bean.getDue();
        }

        // Format numbers as currency
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance();
        String formattedTotalDue = currencyFormat.format(totalDue);

        // Display the summary information in a table-like format
        out.println("<div class='summary-container'>");
        out.println("<div class='summary-item'><strong>Total Students with Due Fees:</strong> " + totalStudents + "</div>");
        out.println("<div class='summary-item'><strong>Total Fees Remaining:</strong> " + formattedTotalDue + "</div>");
        out.println("</div>");
        
        // Display the students table
        out.println("<table class='table table-bordered table-striped'>");
        out.print("<tr><th>Rollno</th><th>Name</th><th>Email</th><th>Sex</th><th>Course</th><th>Fee</th><th>Paid</th><th>Due</th><th>Address</th><th>Contact</th><th>Edit</th><th>Delete</th></tr>");
        
        for (StudentBean bean : list) {
            out.print("<tr>");
            out.print("<td>" + bean.getRollno() + "</td>");
            out.print("<td>" + escapeHtml(bean.getName()) + "</td>");
            out.print("<td>" + escapeHtml(bean.getEmail()) + "</td>");
            out.print("<td>" + escapeHtml(bean.getSex()) + "</td>");
            out.print("<td>" + escapeHtml(bean.getCourse()) + "</td>");
            out.print("<td>" + currencyFormat.format(bean.getFee()) + "</td>");
            out.print("<td>" + currencyFormat.format(bean.getPaid()) + "</td>");
            out.print("<td>" + currencyFormat.format(bean.getDue()) + "</td>");
            out.print("<td>" + escapeHtml(bean.getAddress()) + "</td>");
            out.print("<td>" + escapeHtml(bean.getContact()) + "</td>");
            out.print("<td><a href='EditStudentForm?rollno=" + bean.getRollno() + "'>Edit</a></td>");
            out.print("<td><a href='DeleteStudent?rollno=" + bean.getRollno() + "'>Delete</a></td>");
            out.print("</tr>");
        }
        
        out.println("</table>");
        
        // Add a button to send reminder emails
        out.println("<form method='post' action='DueFee'>");
        out.println("<button type='submit' class='btn btn-danger' name='sendReminder'>Send Payment Reminder Emails</button>");
        out.println("</form>");
        
        // Add a success message if the reminder was sent
        if (request.getParameter("emailSent") != null) {
            out.println("<div class='alert alert-success'>Reminder emails sent successfully!</div>");
        }

        out.println("</div>");
        
        // Including footer
        request.getRequestDispatcher("footer.html").include(request, response);

        out.println("</body>");
        out.println("</html>");
        
        out.close();
    }

    // Handle POST request when the 'Send Reminder' button is clicked
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // If the "Send Reminder" button is clicked
        if (request.getParameter("sendReminder") != null) {
            // Get the list of students with due fees
            List<StudentBean> list = StudentDao.getDues();

            // Send reminder email to each student with due fees
            for (StudentBean student : list) {
                double dueAmount = student.getDue();
                if (dueAmount > 0) {
                    String email = student.getEmail();
                    String name = student.getName();
                    String course = student.getCourse();
                    String subject = "Reminder: Pay Your Remaining Fees";
                    String message = "Dear " + name + ",\n\n" +
                                     "This is a reminder to pay your remaining fees of Rs. " + dueAmount + ".\n" +
                    		         "Of courses you join :"+course +" of Worth fees/Toatal fees \n"+
                                     "Please make the payment at your earliest convenience.\n\n" +
                                     "Best regards,\nThe CodeCravers Team";
                    
                    // Send the email (using utility method from EmailUtil class)
                    EmailUtil.sendEmail(email, subject, message);
                }
            }
            
            // After sending the emails, redirect back to the DueFee page with a success message
            response.sendRedirect("DueFee?emailSent=true");
        }
    }

    // Utility method to escape HTML special characters to avoid XSS
    private String escapeHtml(String input) {
        if (input == null) {
            return "";
        }
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
}
