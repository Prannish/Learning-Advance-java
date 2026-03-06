import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
class DataUpdate{
    public static void main(String[]args) {
        String name="root";
        String pass="1234";
        String url="jdbc:mysql://localhost:3306/kasthamandap";
        String sql="update students set name='shyam' where id='1'";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection(url,name,pass);
            Statement st=con.createStatement();
            st.executeUpdate(sql);
            System.out.println("Updated success");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}