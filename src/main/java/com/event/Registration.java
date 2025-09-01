package com.event;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@WebServlet("/register")
public class Registration extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String attendeesno = request.getParameter("attendeesno");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Use the new user (nihaal@localhost)
            String url = "jdbc:mysql://localhost:3306/realdb";  // MySQL is inside WSL
            String user = "nihaal";
            String password = "mypassword";

            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();

            int result = stmt.executeUpdate(
                "INSERT INTO event(name, phone, email, attendeesno) " +
                "VALUES ('" + name + "','" + phone + "','" + email + "','" + attendeesno + "')"
            );

            out.println("<html><body bgcolor='wheat'><center><h1>");
            if (result != 0)
                out.println(name + ", you are successfully registered!");
            else
                out.println(name + ", registration failed. Please try again.");
            out.println("</h1></center></body></html>");

            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
