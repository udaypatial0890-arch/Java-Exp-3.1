package com.example;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class EmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String empId = request.getParameter("empId");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/companydb", "root", "");

            if (empId == null || empId.isEmpty()) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM employees");
                out.println("<h2>Employee List</h2><ul>");
                while (rs.next()) {
                    out.println("<li>" + rs.getInt(1) + " - " + rs.getString(2) + " (" + rs.getString(3) + ")</li>");
                }
                out.println("</ul>");
            } else {
                PreparedStatement ps = con.prepareStatement("SELECT * FROM employees WHERE id=?");
                ps.setInt(1, Integer.parseInt(empId));
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    out.println("<h2>Employee Details</h2>");
                    out.println("ID: " + rs.getInt(1) + "<br>Name: " + rs.getString(2) + "<br>Dept: " + rs.getString(3));
                } else {
                    out.println("<h3>No employee found!</h3>");
                }
            }
            con.close();
        } catch (Exception e) {
            out.println(e);
        }
    }
}