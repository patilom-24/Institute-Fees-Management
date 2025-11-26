package com.om.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.NumberFormat;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.om.beans.StudentBean;
import com.om.dao.StudentDao;

public class ViewStudent extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>View Student</title>");
        out.println("<link rel='stylesheet' href='resources/bootstrap.min.css'/>");
        out.println("<link rel='stylesheet' href='style1.css'/>");
        out.println("</head>");
        out.println("<body>");
        
        // Including navigation
        request.getRequestDispatcher("navaccountant.html").include(request, response);
        
        out.println("<div class='container'>");
        out.print("<h1>View Students</h1>");
        
        // Fetch the list of students from the database
        List<StudentBean> list = StudentDao.getAllRecords();
        
        // Check if list is empty or null
        if (list == null || list.isEmpty()) {
            out.println("<p>No students found.</p>");
        } else {
            // Calculate total number of students, total fee, and total fees received
            int totalStudents = list.size();
            int totalFees = 0;
            int totalFeesReceived = 0;
            
            for (StudentBean bean : list) {
                totalFees += bean.getFee();
                totalFeesReceived += bean.getPaid();
            }

            // Format numbers as currency
            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance();
            String formattedTotalFees = currencyFormat.format(totalFees);
            String formattedTotalFeesReceived = currencyFormat.format(totalFeesReceived);

            // Display the summary information in a one-line, label-style format
            out.println("<div class='summary-line'>");
            out.println("<span><strong>Total Students:</strong> " + totalStudents + " | </span>");
            out.println("<span><strong>Total Fees:</strong> " + formattedTotalFees + " | </span>");
            out.println("<span><strong>Fees Received:</strong> " + formattedTotalFeesReceived + "</span>");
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
        }
        
        out.println("</div>");
        
        // Including footer
        request.getRequestDispatcher("footer.html").include(request, response);

        out.println("</body>");
        out.println("</html>");
        
        out.close();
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
