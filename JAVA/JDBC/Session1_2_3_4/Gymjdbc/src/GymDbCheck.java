import java.sql.SQLException;
import java.sql.Connection;
public class GymDbCheck {
    public static void main(String[] args)throws SQLException{
        Connection con = GymDb.getConnection();
        System.out.println(con.getCatalog());
        System.out.println(con.isValid(2));
        con.close();
        System.out.println(con.isClosed());
    }
}
