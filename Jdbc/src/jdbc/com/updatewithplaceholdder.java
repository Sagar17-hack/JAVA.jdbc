package jdbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class updatewithplaceholdder {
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
//	      

	        
	        String sql = "UPDATE phone1 SET price = ? WHERE id = ?";
	        
	        PreparedStatement ps = con.prepareStatement(sql);
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("Plese enter the values");
	        int id = sc.nextInt();
	        System.out.println("Enter the price");
	        int price = sc.nextInt();
	        ps.setInt(2,price);
	        ps.setInt(1, id);
	        
	        
	      

	        // 5. Execute Query
	        int rows = ps.executeUpdate();
	        System.out.println(rows + " row updated");
	        
	        

	       
	      
	        ps.close();
	        con.close();
}
}
