package demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class InsertData extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb?characterEncoding=latin1",
                    "root",
                    "smash"
            );

            PreparedStatement st = con.prepareStatement(
                    "insert into mark values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

            st.setInt(1, Integer.valueOf(request.getParameter("rollno")));
            st.setString(2, request.getParameter("name"));
            st.setString(3, request.getParameter("section"));
            st.setInt(4, Integer.valueOf(request.getParameter("sub1")));
            st.setInt(5, Integer.valueOf(request.getParameter("sub2")));
            st.setInt(6, Integer.valueOf(request.getParameter("sub3")));
            st.setInt(7, Integer.valueOf(request.getParameter("sub4")));
            st.setInt(8, Integer.valueOf(request.getParameter("sub5")));
            st.setInt(9, Integer.valueOf(request.getParameter("sub6")));
            st.setInt(10, Integer.valueOf(request.getParameter("lab1")));
            st.setInt(11, Integer.valueOf(request.getParameter("lab2")));

            st.executeUpdate();

            out.println("<html><body><h2>Successfully Inserted</h2>");
            out.println("<a href='main.html'>Back to Home</a>");
            out.println("</body></html>");

            st.close();
            con.close();

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}