public class GymConnectionInfo{

    static String buildUrl(String host, int port, String dbName){
        return "jdbc:mysql://" + host + ":" + port + "/" + dbName;
    }

    public static final String USERNAME = "root";
    public static final String PASSWORD = "2007";

    public static void main(String[] args){
        String URL = buildUrl("localhost",3306,"gym_db");
        System.out.println(URL);
        URL = buildUrl("127.0.0.1",3307,"gym_test");
        System.out.println(URL);
    }
}
