import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseCreation {
    public static void main(String[] args) {

            String name="root";
            String pass="1234";
            String url="jdbc:mysql://localhost:3306";
            String sql="create database kasthamandap";
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con= DriverManager.getConnection(url,name,pass);
                Statement st=con.createStatement();
                st.executeUpdate(sql);
                System.out.println("Database Created success");

            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
