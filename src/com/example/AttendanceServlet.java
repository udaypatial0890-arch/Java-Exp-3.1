package com.example;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("studentId"));
        String name = request.getParameter("name");
        int presentDays = Integer.parseInt(request.getParameter("presentDays"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/companydb", "root", "");

            PreparedStatement ps = con.prepareStatement("INSERT INTO attendance VALUES (?, ?, ?)");
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, presentDays);
            ps.executeUpdate();

            out.println("<h3>Attendance Saved Successfully!</h3>");
            con.close();
        } catch (Exception e) {
            out.println(e);
        }
    }
}