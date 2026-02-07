
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


@WebServlet("/Servlet")
public class Servlet extends HttpServlet {

	public void service(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		String Name=request.getParameter("name");
		String Email=request.getParameter("email");
		String UserId=request.getParameter("userid");
		String Upassword=request.getParameter("upassword");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String user="root";
			String password="jdbcjdbc";
			String url="jdbc:mysql://localhost:3306/Javadatabase";

			Connection connect = DriverManager.getConnection(url,user,password);
			  PreparedStatement st=connect.prepareStatement("INSERT INTO personalInfo(Name,Email,UserId,Upassword)"
			  		+ "VALUES(?,?,?,?)");
			  
			  st.setString(1,Name);
			  st.setString(2,Email);
			  st.setString(3,UserId);
			  st.setString(4,Upassword);
			  
			      int RowCount=st.executeUpdate();
			      
			     PrintWriter writer = response.getWriter();
			      
			      if(RowCount!=0) {
			    	  
			    	 
			    	  writer.println("<h1> Registration Succesfull !! </h1>");
			    	  
			      }else {
			    	  writer.println("<h1> Registration Failed !! </h1>");
			      }
			      
			      writer.close();
			      st.close();
			      connect.close();
			
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
	} catch (Exception m) {
		
		m.printStackTrace();
	}
	
	}

}
