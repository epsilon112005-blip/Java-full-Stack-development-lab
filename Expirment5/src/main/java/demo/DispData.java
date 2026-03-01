//package demo;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.ResultSetMetaData;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//public class DispData {
//
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws 
//	ServletException, IOException { 
//	// TODO Auto-generated method stub 
//	response.setContentType("text/html");  
//	PrintWriter out = response.getWriter();  
//	try{  
//	String rno=request.getParameter("rollno");  
//	int rn=Integer.valueOf(rno);  
//	Class.forName("com.mysql.jdbc.Driver");  
//	Connection con = DriverManager.getConnection(
//    	    "jdbc:mysql://localhost:3306/studentdb?characterEncoding=latin1",
//    	    "root",
//    	    "smash");  
//	PreparedStatement ps=con.prepareStatement("select * from mark where rollno=?");  
//	ps.setInt(1,rn);  
//	out.print("<table width=50% border=1>");  
//	out.print("<caption>Result:</caption>");  
//	ResultSet rs=ps.executeQuery();  
//	/* Printing column names */  
//	ResultSetMetaData rsmd=rs.getMetaData();  
//	int total=rsmd.getColumnCount();  
//	out.print("<tr>");  
//	for(int i=1;i<=total;i++)  
//	{  
//	out.print("<th>"+rsmd.getColumnName(i)+"</th>");  
//	}  
//	out.print("<th>Status</th></tr>");  
//	/* Printing result */  
//	while(rs.next())  
//	{  
//	out.print("<tr><td>"+rs.getInt(1)+"</td><td>"+rs.getString(2)+   
//	"</td><td>"+rs.getString(3)+ rs.getInt(4)+"</td><td>" + rs.getInt(5)+"</td><td>" +  
//	rs.getInt(6)+"</td><td>"+ rs.getInt(7)+"</td><td>" + rs.getInt(8)+"</td><td>"+ 
//	rs.getInt(9)+"</td><td>"+ rs.getInt(10)+"</td><td>"+rs.getInt(11)+"</td><td>");  
//	if(rs.getInt(4)>=40 && rs.getInt(5)>=40 && rs.getInt(6)>=40 && rs.getInt(7)>=40 && 
//	rs.getInt(8)>=40 && rs.getInt(9)>=40 && rs.getInt(10)>=40 && rs.getInt(11)>=40)  
//	out.print("<td>Pass</td>"+"</td></tr>"); 
//	else 
//	out.print("<td>Fail</td>"+"</td></tr>"); 
//	}  
//	out.print("</table>");  
//	}catch (Exception e2) {e2.printStackTrace();}  
//	finally{out.close();}  
//	}  
//	}

package demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DispData extends HttpServlet {

    protected void doGet(HttpServletRequest request,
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
                    con.prepareStatement("select * from mark where rollno=?");

            ps.setInt(1, rn);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                out.print("<h3>No Record Found</h3>");
                return;
            }

            out.print("<table border=1>");
            out.print("<caption>Result</caption>");

            ResultSetMetaData rsmd = rs.getMetaData();
            int total = rsmd.getColumnCount();

            out.print("<tr>");
            for (int i = 1; i <= total; i++) {
                out.print("<th>" + rsmd.getColumnName(i) + "</th>");
            }
            out.print("<th>Status</th></tr>");

            do {
                out.print("<tr>");
                for (int i = 1; i <= total; i++) {
                    out.print("<td>" + rs.getString(i) + "</td>");
                }

                if (rs.getInt(4) >= 40 &&
                    rs.getInt(5) >= 40 &&
                    rs.getInt(6) >= 40 &&
                    rs.getInt(7) >= 40 &&
                    rs.getInt(8) >= 40 &&
                    rs.getInt(9) >= 40 &&
                    rs.getInt(10) >= 40 &&
                    rs.getInt(11) >= 40) {

                    out.print("<td>Pass</td>");
                } else {
                    out.print("<td>Fail</td>");
                }

                out.print("</tr>");

            } while (rs.next());

            out.print("</table>");

            con.close();

        } catch (Exception e) {
            out.print("Error: " + e.getMessage());
        }

        out.close();
    }
}

