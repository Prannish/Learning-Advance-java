import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class TableCreation {
    public static void main(String[]args) {
        String name="root";
        String pass="1234";
        String url="jdbc:mysql://localhost:3306/kasthamandap";
        String sql="create table students(id int primary key auto_increment,name varchar(50)," +
                "address varchar(50))";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection(url,name,pass);
            Statement st=con.createStatement();
            st.executeUpdate(sql);
            System.out.println("Table created success");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}