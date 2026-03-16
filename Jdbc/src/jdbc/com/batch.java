package jdbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class batch {
	   public static void main(String[] args) throws Exception {

	        String url = "jdbc:mysql://localhost:3306/Studentsagar";
	        String user = "root";
	        String pass = "root123";
	        String sql1 = "INSERT INTO phone1 VALUES (202, 'Samsung', 25000)";
	        String sql2 = "INSERT INTO phone1 VALUES (201, 'lava', 25000)";
	        String sql3 = "INSERT INTO phone1 VALUES (203, 'vivo', 55000)";
	        String sql4 = "INSERT INTO phone1 VALUES (204, 'adidas', 25040)";

	        // 1. Load Driver
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        System.out.println("Driver Loaded Successfully");

	        // 2. Establish Connection
	        Connection con = DriverManager.getConnection(url, user, pass);
	        System.out.println("Connected to Database");

	        // 3. Create Statement
	        Statement st = con.createStatement();
//	        st.execute(sql1);
//	        st.execute(sql2);
//	        st.execute(sql3);
//	        st.execute(sql4);
	        st.addBatch(sql1);
	        st.addBatch(sql2);
	        st.addBatch(sql3);
	        st.addBatch(sql4);
	        System.out.println("Data added");
	        

	        // 4. SQL SELECT Query
	        

	        // 5. Execute Query
	  
	        
	        // 7. Close Connections
	      
	        st.close();
	        con.close();
}

}
