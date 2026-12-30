import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class MemberOps {
    static int addMember(String fullName,String city,String plan,double monthlyFee){
        String query = "INSERT INTO members(full_name,city,plan,monthly_fee) VALUES(?,?,?,?);";
        PreparedStatement ps = null;
        Connection con = null;
        try {
            con = GymDb.getConnection();
            ps = con.prepareStatement(query);
            ps.setString(1, fullName);
            ps.setString(2, city);
            ps.setString(3, plan);
            ps.setDouble(4, monthlyFee);
            int rowsaffected = ps.executeUpdate();
            System.out.println("Rows affected : " + rowsaffected);
            return rowsaffected;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
        finally{
            if(ps!=null){
                try {
                    ps.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if(con!=null){
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    static int renewPlan(int memberId, String newPlan, double newFee){
        String query = "UPDATE members SET plan = ?, monthly_fee = ? WHERE member_id = ?";
        PreparedStatement ps = null;
        Connection con = null;
        try {
            con = GymDb.getConnection();
            ps = con.prepareStatement(query);
            ps.setString(1, newPlan);
            ps.setDouble(2, newFee);
            ps.setInt(3, memberId);
            int rowsaffected = ps.executeUpdate();
            System.out.println("Rows affected : " + rowsaffected);
            if(rowsaffected == 0){
                System.out.println("No member found with id " + memberId);
            }
            return rowsaffected;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
        finally{
            if(ps!=null){
                try {
                    ps.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if(con!=null){
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static int deleteMember(int memberId){
        String query = "DELETE FROM members WHERE member_id = ?";
        PreparedStatement ps = null;
        Connection con = null;
        try {
            con = GymDb.getConnection();
            ps = con.prepareStatement(query);
            ps.setInt(1, memberId);
            int rowsaffected = ps.executeUpdate();
            System.out.println("Rows affected : " + rowsaffected);
            if(rowsaffected == 0){
                System.out.println("No member found with id " + memberId);
            }
            return rowsaffected;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
        finally{
            if(ps!=null){
                try {
                    ps.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if(con!=null){
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static void showMembersByCity(String city){
        String query = "SELECT member_id,full_name,plan,monthly_fee FROM members WHERE city = ?";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = GymDb.getConnection();
            ps = con.prepareStatement(query);
            ps.setString(1, city);
            rs = ps.executeQuery();
            boolean found = false;
            while(rs.next()){
                found = true;
                System.out.printf("Member Id : %d, Name : %s, Plan : %s, Fee : %.2f%n",rs.getInt("member_id"), rs.getString("full_name"), rs.getString("plan"), rs.getDouble("monthly_fee"));
            }
            if(!found){
                System.out.println("No member found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args){
        // System.out.println("Add Arjun rows affected: " + addMember("Arjun Desai", "Surat", "MONTHLY", 1400.0));
        // System.out.println("Add Kavya rows affected: " + addMember("Kavya Iyer", "Ahmedabad", "ANNUAL", 950.0));
        // System.out.println("Add Manish rows affected: " + addMember("Manish Tiwari", "Jaipur", "QUARTERLY", 1300.0));

        // System.out.println("Renew member id 2 rows affected: " + renewPlan(2, "ANNUAL", 1150.0));

        // System.out.println("Delete member id 10 rows affected: " + deleteMember(10));
        // System.out.println("Delete member id 999 rows affected: " + deleteMember(999));
        showMembersByCity("Indore");
    }
}