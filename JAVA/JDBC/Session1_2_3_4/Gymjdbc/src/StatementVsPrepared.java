import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class StatementVsPrepared {
    static int deactivateUnsafe(String name){
        Connection con = null;
        Statement st = null;
        int rows = 0;
        try{
            con = GymDb.getConnection();
            st = con.createStatement();
            String query = "UPDATE members SET status = 'INACTIVE' WHERE full_name = '" + name + "'";
            rows = st.executeUpdate(query);
            return rows;
        }catch(SQLException e){
            e.printStackTrace();
            return rows;
        }finally{
            if(st!=null){
                try {
                    st.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if(con!=null){
                try {
                    st.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    static int deactivateSafe(String name){
        Connection con = null;
        PreparedStatement pst = null;
        int rows = 0;
        try{
            String query = "UPDATE members SET status = 'INACTIVE' WHERE full_name = ?";
            con = GymDb.getConnection();
            pst = con.prepareStatement(query);
            pst.setString(1,name);
            rows = pst.executeUpdate();
            return rows;
        }catch(SQLException e){
            e.printStackTrace();
            return rows;
        }finally{
            if(pst!=null){
                try {
                    pst.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if(con!=null){
                try {
                    pst.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args){
        System.out.println(deactivateUnsafe("Aarav Sharma"));
        System.out.println(deactivateSafe("Aarav Sharma"));
        System.out.println(deactivateUnsafe("x' OR '1'='1"));
        System.out.println(deactivateSafe("x' OR '1'='1"));
    }
}
// deactivateUnsafe() changed every row (13 rows) when passed "x' OR '1'='1"
// because string concatenation turned the query into:
// UPDATE members SET status = 'INACTIVE' WHERE full_name = 'x' OR '1'='1'
// Since '1'='1' is always true, all rows were updated.
// deactivateSafe() affected 0 rows because PreparedStatement treated the input as plain text.