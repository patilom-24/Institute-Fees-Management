package com.om.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.om.beans.StudentBean;
import com.om.dao.StudentDao;

public class SearchStudent extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Retrieve search parameters from the form
        String srollno = request.getParameter("rollno");
        String name = request.getParameter("name");
        String course = request.getParameter("course");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Search Student</title>");
        out.println("<link rel='stylesheet' href='resources/bootstrap.min.css'/>");
        out.println("<link rel='stylesheet' href='style.css'/>");
        out.println("</head>");
        out.println("<body>");
        
        // Include navigation bar
        request.getRequestDispatcher("navaccountant.html").include(request, response);
        out.println("<div class='container'>");
        
        out.println("<h1>Search Student</h1>");
        
        // Handle rollno search
        if (srollno != null && !srollno.isEmpty()) {
            try {
                int rollno = Integer.parseInt(srollno); // Convert string to integer
                StudentBean bean = StudentDao.getRecordByRollno(rollno);
                
                if (bean != null && bean.getRollno() > 0) {
                    // Display single student details with Edit and Delete buttons
                    out.println("<table class='table table-bordered table-striped'>");
                    out.print("<tr><td>Rollno:</td><td>" + bean.getRollno() + "</td></tr>");
                    out.print("<tr><td>Name:</td><td>" + bean.getName() + "</td></tr>");
                    out.print("<tr><td>Contact:</td><td>" + bean.getContact() + "</td></tr>");
                    out.print("<tr><td>Course:</td><td>" + bean.getCourse() + "</td></tr>");
                    out.print("<tr><td>Fee:</td><td>" + bean.getFee() + "</td></tr>");
                    out.print("<tr><td>Fees paid: </td><td>" + bean.getPaid() + "</td></tr>");
                    out.print("<tr><td>Remaining Fees: </td><td>" + bean.getDue() + "</td></tr>");
                    out.print("<tr><td>Registration Date:</td><td>" + bean.getRegistrationDate() + "</td></tr>");
                    // Add Edit and Delete buttons for this student
                    out.print("<tr><td colspan='2' class='text-center'>");
                    out.print("<a href='EditStudentForm?rollno=" + bean.getRollno() + "' class='btn btn-warning'>Edit</a> ");
                    out.print("<a href='DeleteStudent?rollno=" + bean.getRollno() + "' class='btn btn-danger'>Delete</a>");
                    out.print("</td></tr>");
                    out.print("</table>");
                } else {
                    out.println("<p>Sorry, No Record found for Rollno " + rollno + "</p>");
                }
            } catch (NumberFormatException e) {
                out.println("<p>Error: Invalid roll number format. Please enter a valid number.</p>");
            }
        }
        
        // Handle name search
        else if (name != null && !name.isEmpty()) {
            List<StudentBean> students = StudentDao.getRecordsByName(name);
            if (students != null && !students.isEmpty()) {
                // Display list of students matching the name with Edit and Delete buttons
                out.println("<table class='table table-bordered table-striped'>");
                out.println("<tr><th>Rollno</th><th>Name</th><th>Contact</th><th>Course</th><th>Fee</th><th>Paid</th><th>Remaining Fee</th><th>Actions</th></tr>");
                for (StudentBean student : students) {
                    out.print("<tr><td>" + student.getRollno() + "</td>");
                    out.print("<td>" + student.getName() + "</td>");
                    out.print("<td>" + student.getContact() + "</td>");
                    out.print("<td>" + student.getCourse() + "</td>");
                    out.print("<td>" + student.getFee() + "</td>");
                    out.print("<td>" + student.getPaid() + "</td>");
                    out.print("<td>" + student.getDue() + "</td>");
                    // Add Edit and Delete buttons for each student
                    out.print("<td>");
                    out.print("<a href='EditStudentForm?rollno=" + student.getRollno() + "' class='btn btn-warning btn-sm'>Edit</a> ");
                    out.print("<a href='DeleteStudent?rollno=" + student.getRollno() + "' class='btn btn-danger btn-sm'>Delete</a>");
                    out.print("</td>");
                    out.print("</tr>");
                }
                out.println("</table>");
            } else {
                out.println("<p>No students found with the name: " + name + "</p>");
            }
        }
        
        // Handle course search
        else if (course != null && !course.isEmpty()) {
            List<StudentBean> students = StudentDao.getRecordsByCourse(course);
            if (students != null && !students.isEmpty()) {
                // Display list of students matching the course with Edit and Delete buttons
                out.println("<table class='table table-bordered table-striped'>");
                out.println("<tr><th>Rollno</th><th>Name</th><th>Contact</th><th>Course</th><th>Fee</th><th>Paid</th><th>Remaining Fee</th><th>Actions</th></tr>");
                for (StudentBean student : students) {
                    out.print("<tr><td>" + student.getRollno() + "</td>");
                    out.print("<td>" + student.getName() + "</td>");
                    out.print("<td>" + student.getContact() + "</td>");
                    out.print("<td>" + student.getCourse() + "</td>");
                    out.print("<td>" + student.getFee() + "</td>");
                    out.print("<td>" + student.getPaid() + "</td>");
                    out.print("<td>" + student.getDue() + "</td>");
                    // Add Edit and Delete buttons for each student
                    out.print("<td>");
                    out.print("<a href='EditStudentForm?rollno=" + student.getRollno() + "' class='btn btn-warning btn-sm'>Edit</a> ");
                    out.print("<a href='DeleteStudent?rollno=" + student.getRollno() + "' class='btn btn-danger btn-sm'>Delete</a>");
                    out.print("</td>");
                    out.print("</tr>");
                }
                out.println("</table>");
            } else {
                out.println("<p>No students found enrolled in the course: " + course + "</p>");
            }
        }
        
        // If no valid search criteria is provided
        else {
            out.println("<p>Please enter a roll number, name, or course to search.</p>");
        }
        
        out.println("</div>");
        
        // Include footer
        request.getRequestDispatcher("footer.html").include(request, response);
        out.println("</body>");
        out.println("</html>");
        
        out.close();
    }
}
