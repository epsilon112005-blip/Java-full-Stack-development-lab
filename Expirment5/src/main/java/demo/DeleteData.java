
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

public class DeleteData extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {

            String rno = request.getParameter("rollno");
            int rn = Integer.parseInt(rno);

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "smash");

            PreparedStatement ps =
                    con.prepareStatement("delete from mark where rollno=?");

            ps.setInt(1, rn);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                out.println("<h3>Record Deleted Successfully</h3>");
            } else {
                out.println("<h3>No Record Found</h3>");
            }

            out.println("<a href='main.html'>Back to Home</a>");

            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }

        out.close();
    }
}