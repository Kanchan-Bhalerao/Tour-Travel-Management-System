import java.sql.*;

public class BookingService {
    public void saveBooking(String name,String destination) {
        try{
            Connection con=DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/travel","root","password");
            PreparedStatement ps=con.prepareStatement(
            "insert into booking(name,destination) values(?,?)");
            ps.setString(1,name);
            ps.setString(2,destination);
            ps.executeUpdate();
            con.close();
        }catch(Exception e){System.out.println(e);}
    }
}
