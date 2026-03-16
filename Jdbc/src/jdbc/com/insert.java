package jdbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class insert {
	   public static void main(String[] args) throws Exception {

	        String url = "jdbc:mysql://localhost:3306/Studentsagar";
	        String user = "root";
	        String pass = "root123";

	        // 1. Load Driver
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        System.out.println("Driver Loaded Successfully");

	        // 2. Establish Connection
	        Connection con = DriverManager.getConnection(url, user, pass);
	        System.out.println("Connected to Database");

	        // 3. Create Statement
	        Statement st = con.createStatement();

	        // 4. SQL SELECT Query
	        String sql = "INSERT INTO phone1 VALUES (5, 'Samsung', 25000)";

	        // 5. Execute Query
	        int rows = st.executeUpdate(sql);
	        System.out.println(rows + " row inserted");

	        // 7. Close Connections
	      
	        st.close();
	        con.close();
}
}
