import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymConnectionTest {
    static boolean tryConnect(String url,String user,String password){
        Connection con = null;
        try {
            con = DriverManager.getConnection(url,user,password);
            return true;
        } catch (SQLException e) {
            System.out.println(
                e.getMessage() + 
                e.getSQLState() + 
                e.getErrorCode()
            );
            return false;
        }
        finally{
            if(con!=null){
                try {
                    con.close();
                } catch (SQLException e) {
                    System.out.println(
                        e.getMessage() + 
                        e.getSQLState() + 
                        e.getErrorCode()
                    );
                }
            }
        }
    }
    public static void main(String[] args)throws SQLException {
        String url = GymConnectionInfo.buildUrl("localhost",3306,"gym_db");
        tryConnect(url, GymConnectionInfo.USERNAME,GymConnectionInfo.PASSWORD);
        // try{
        //     Connection con = DriverManager.getConnection(url,GymConnectionInfo.USERNAME,GymConnectionInfo.PASSWORD);
        //     System.out.println("Connected to gym_db");
        //     con.close();
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }
    }
}
