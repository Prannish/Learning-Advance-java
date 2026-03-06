import java.sql.*;
class UpdateExample{
    public static void main(String[]args) {
        String name="root";
        String pass="1234";
        String url="jdbc:mysql://localhost:3306/pranish";
        String sql="update java set name='shyam' where id='1'";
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