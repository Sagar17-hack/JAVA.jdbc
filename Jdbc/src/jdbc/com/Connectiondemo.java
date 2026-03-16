package jdbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Connectiondemo {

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
        String sql = "SELECT * FROM phone1";

        // 5. Execute Query
        ResultSet rs = st.executeQuery(sql);

        // 6. Fetch Data
        while (rs.next()) {
            int id = rs.getInt("id");
            String brand = rs.getString("Brand");
            int price = rs.getInt("price");

            System.out.println(id + " | " + brand + " | " + price);
        }

        // 7. Close Connections
        rs.close();
        st.close();
        con.close();
    }
}
