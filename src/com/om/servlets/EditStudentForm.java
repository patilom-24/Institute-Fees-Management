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

public class EditStudentForm extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        String srollno = request.getParameter("rollno");
        int rollno = Integer.parseInt(srollno);
        StudentBean bean = StudentDao.getRecordByRollno(rollno);

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Edit Student Form</title>");
        
        // External CSS
        out.println("<link rel='stylesheet' href='resources/bootstrap.min.css'/>");
        out.println("<link rel='stylesheet' href='style.css'/>"); // Assuming you have this CSS file in the correct path
        
        // Inline CSS for custom styles
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; padding: 20px; background-color: #f9f9f9; }");
        out.println("table { width: 100%; max-width: 800px; margin: 0 auto; border-collapse: collapse; background-color: white; padding: 15px; box-shadow: 0 0 10px rgba(0, 0, 0, 0.1); }");
        out.println("td { padding: 8px; }");
        out.println("label { font-size: 14px; }");
        out.println("input[type='text'], input[type='email'], input[type='number'], textarea, select { padding: 8px; margin: 5px 0; width: 100%; box-sizing: border-box; border: 1px solid #ccc; border-radius: 4px; }");
        out.println("textarea { resize: vertical; }");
        out.println("input[type='radio'] { margin-right: 5px; }");
        out.println("input[type='submit'] { padding: 10px 20px; background-color: #4CAF50; color: white; border: none; cursor: pointer; border-radius: 4px; }");
        out.println("input[type='submit']:hover { background-color: #45a049; }");
        out.println(".courses label { display: inline-block; margin-right: 20px; cursor: pointer; user-select: none; }");
        out.println("@media (max-width: 600px) { table { width: 100%; } td { display: block; width: 100%; } label { font-size: 14px; } input[type='submit'] { width: 100%; } }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        
        // Including navigation (assuming 'navaccountant.html' exists)
        request.getRequestDispatcher("navaccountant.html").include(request, response);
        
        out.println("<div class='container'>");
        out.print("<h1>Edit Student Form</h1>");
        out.print("<form action='EditStudent' method='post' id='studentForm'>");
        out.print("<table>");
        out.print("<tr><td><input type='hidden' name='rollno' value='" + bean.getRollno() + "'/></td></tr>");
        
        // Name Field
        out.print("<tr><td><label for='name'>Name:</label></td><td><input type='text' id='name' name='name' value='" + bean.getName() + "' required/></td></tr>");
        
        // Email Field
        out.print("<tr><td><label for='email'>Email:</label></td><td><input type='email' id='email' name='email' value='" + bean.getEmail() + "' required/></td></tr>");
        
        // Gender Field
        out.print("<tr><td><label>Gender:</label></td><td>");
        out.print("<label><input type='radio' name='sex' value='male' " + ("male".equals(bean.getSex()) ? "checked" : "") + " required /> Male</label>");
        out.print("<label><input type='radio' name='sex' value='female' " + ("female".equals(bean.getSex()) ? "checked" : "") + " required /> Female</label>");
        out.print("</td></tr>");
        
        // Courses Field
        out.print("<tr><td><label>Courses:</label></td><td class='courses'>");
        String[] courses = bean.getCourse().split(", ");
        String[] allCourses = {"Java", "Adv.java", "C", "Adv.C", "DSA", "Mathematics", "C++", "Python"};
        for (String course : allCourses) {
            out.print("<label><input type='checkbox' name='course[]' value='" + course + "' " + (isCourseSelected(courses, course) ? "checked" : "") + " /> " + course + "</label>");
        }
        out.print("</td></tr>");
        
        // Fee Fields
        out.print("<tr><td><label for='fee'>Fee:</label></td><td><input type='number' id='fee' name='fee' value='" + bean.getFee() + "' min='0' required/></td></tr>");
        out.print("<tr><td><label for='paid'>Paid:</label></td><td><input type='number' id='paid' name='paid' value='" + bean.getPaid() + "' min='0' required/></td></tr>");
        out.print("<tr><td><label for='due'>Due:</label></td><td><input type='number' id='due' name='due' value='" + bean.getDue() + "' min='0' required readonly/></td></tr>");
        
        // Address Field
        out.print("<tr><td><label for='address'>Address:</label></td><td><textarea id='address' name='address' style='width:100%; height:100px;' required>" + bean.getAddress() + "</textarea></td></tr>");
        
        // Contact Field
        out.print("<tr><td><label for='contact'>Contact No:</label></td><td><input type='text' id='contact' name='contact' value='" + bean.getContact() + "' pattern='^\\d{10}$' required placeholder='10-digit mobile number' maxlength='10'/></td></tr>");
        
        // Submit Button
        out.print("<tr><td colspan='2' align='center'><input type='submit' value='Update Student'/></td></tr>");
        out.print("</table>");
        out.print("</form>");
        
        out.println("</div>");
        
        // Including footer (assuming 'footer.html' exists)
        request.getRequestDispatcher("footer.html").include(request, response);
        
        // JavaScript for fee due calculation and validation
        out.println("<script>");
        out.println("function updateDue() {");
        out.println("    const fee = parseFloat(document.getElementById('fee').value);");
        out.println("    const paid = parseFloat(document.getElementById('paid').value);");
        out.println("    if (!isNaN(fee) && !isNaN(paid)) {");
        out.println("        const due = fee - paid;");
        out.println("        document.getElementById('due').value = due >= 0 ? due : 0;");
        out.println("    }");
        out.println("}");
        out.println("document.getElementById('fee').addEventListener('input', updateDue);");
        out.println("document.getElementById('paid').addEventListener('input', updateDue);");
        out.println("</script>");
        
        out.println("</body>");
        out.println("</html>");
        
        out.close();
    }

    private boolean isCourseSelected(String[] courses, String course) {
        for (String c : courses) {
            if (c.equals(course)) {
                return true;
            }
        }
        return false;
    }
}
