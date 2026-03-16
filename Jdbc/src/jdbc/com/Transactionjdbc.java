package jdbc.com;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.Connection;


public class Transactionjdbc {

	public static void main(String[] args) {
				Connection con=null;
			    String url = "jdbc:mysql://localhost:3306/bankapp";
			       String user = "root";
			       String pass = "root123";
			       String sql1 = "UPDATE accountsricha SET balance = balance - ? WHERE accountNo = ?";
			       String sql2 = "UPDATE accountsricha SET balance = balance + ? WHERE accountNo = ?";
			      PreparedStatement  pst=null;
			      PreparedStatement  pst2=null;
			      
				 
				  Scanner sc= null;
	
				try {
	
					Class.forName("com.mysql.cj.jdbc.Driver");
					System.out.println("Driver load");
					con =DriverManager.getConnection(url,user,pass);
					 con.setAutoCommit(false);
					    pst=con.prepareStatement(sql1);
					    
					  sc = new Scanner(System.in);
					  System.out.println("enter Account number");
					  int useracc = sc.nextInt();
					  System.out.println("enter  receiver Account number");
					  int racc = sc.nextInt();
					  
					  System.out.println("enter Amount number");
					  double useracm = sc.nextDouble();
					  pst.setDouble(1,useracm);
					  pst.setInt(2,useracc);
					  pst.addBatch();
					  pst= con.prepareStatement(sql2);
					  
					  pst.setDouble(1,useracm);
					  pst.setInt(2,racc);
					  pst.addBatch();
					  pst.executeUpdate();
					 
					  con.commit();
					  con.setAutoCommit(true);
					  System.out.println("PTM Par paise paratp huie"+ useracm );
					  
				} catch (Exception e) {
					try {
						System.out.println("Error occured.dont worry your Money will be refunded within 24 hours");
						con.rollback();
					} catch (SQLException e1) {
						
						e1.printStackTrace();
					}
					
					
				}
				finally {
					try {
						con.close();
						sc.close();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
	}

}
