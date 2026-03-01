//package demo;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//public class UpdateData {
//	protected void doGet(HttpServletRequest request, 
//			HttpServletResponse response) throws ServletException, 
//			IOException { 
//			// TODO Auto-generated method stub 
//			response.setContentType("text/html");   
//			PrintWriter out = response.getWriter();   
//			try{     
//			String rno=request.getParameter("rollno");   
//			int rn=Integer.valueOf(rno);   
//			Class.forName("com.mysql.jdbc.Driver");   
//			Connection con = DriverManager.getConnection(
//            	    "jdbc:mysql://localhost:3306/studentdb?characterEncoding=latin1",
//            	    "root",
//            	    "smash");
//			                 
//			  PreparedStatement st=con.prepareStatement("update mark set name=?,section=?,s1=?,s2=?,s3=?,s4=?,s5=?,s6=?,l1=?,l2=?  	where rollno=?");   
//			     
//			  st.setString(1, request.getParameter("name")); 
//			  st.setString(2, request.getParameter("section")); 
//			  st.setInt(3, 
//			Integer.valueOf(request.getParameter("sub1"))); 
//			  st.setInt(4, 
//			Integer.valueOf(request.getParameter("sub2"))); 
//			  st.setInt(5, 
//			Integer.valueOf(request.getParameter("sub3"))); 
//			  st.setInt(6, 
//			Integer.valueOf(request.getParameter("sub4"))); 
//			  st.setInt(7, 
//			Integer.valueOf(request.getParameter("sub5"))); 
//			  st.setInt(8, 
//			Integer.valueOf(request.getParameter("sub6"))); 
//			  st.setInt(9, 
//			Integer.valueOf(request.getParameter("lab1"))); 
//			  st.setInt(10, 
//			Integer.valueOf(request.getParameter("lab2"))); 
//			  st.setInt(11, 
//			Integer.valueOf(request.getParameter("rollno"))); 
//			  st.executeUpdate(); 
//			     
//			   
//			        out.println("<html><body><b>Successfully Updated" 
//			                        + "</b></body></html>"); 
//			        st.close(); 
//			  con.close(); 
//			 }catch(Exception e){ System.out.println(e);} 
//			  
//			         
//			finally{out.close();}   
//			}   
//			}
//
//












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

public class UpdateData extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {

            int rn = Integer.parseInt(request.getParameter("rollno"));

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "smash");

            PreparedStatement st = con.prepareStatement(
                    "update mark set name=?, section=?, s1=?, s2=?, s3=?, s4=?, s5=?, s6=?, l1=?, l2=? where rollno=?");

            st.setString(1, request.getParameter("name"));
            st.setString(2, request.getParameter("section"));
            st.setInt(3, Integer.parseInt(request.getParameter("sub1")));
            st.setInt(4, Integer.parseInt(request.getParameter("sub2")));
            st.setInt(5, Integer.parseInt(request.getParameter("sub3")));
            st.setInt(6, Integer.parseInt(request.getParameter("sub4")));
            st.setInt(7, Integer.parseInt(request.getParameter("sub5")));
            st.setInt(8, Integer.parseInt(request.getParameter("sub6")));
            st.setInt(9, Integer.parseInt(request.getParameter("lab1")));
            st.setInt(10, Integer.parseInt(request.getParameter("lab2")));
            st.setInt(11, rn);

            int rows = st.executeUpdate();

            if (rows > 0) {
                out.println("<h3>Record Updated Successfully</h3>");
            } else {
                out.println("<h3>No Record Found</h3>");
            }

            out.println("<a href='main.html'>Back to Home</a>");

            st.close();
            con.close();

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }

        out.close();
    }
}
