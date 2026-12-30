/*
3.Create 'JdbcLayersCheck.java' in 'GymJdbc' that prints one labelled line each with the full class name 
of the three JDBC architecture parts `DriverManager`, `Connection` and `Statement` from `java.sql`, 
then counts the drivers returned by `DriverManager.getDrivers()` and prints 'Registered drivers: N'. 
Run it, paste the output as a comment at the end of the file, and submit the folder 'GymJdbc' with 'gym_setup.sql' inside. 
Hint: `Connection.class.getName()` gives the full name; `getDrivers()` returns an `Enumeration<Driver>`, 
so loop with `hasMoreElements()` and `nextElement()`.
*/
/*
Output :-
    DriverManager : java.sql.DriverManager
    Connection : java.sql.Connection
    Statement : java.sql.Statement
    Registered drivers: 0
    PS A:\Tops\JAVA\JDBC> 
*/
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.Driver;
import java.util.Enumeration;

public class JdbcLayersCheck{
    public static void main(String[] args){

        System.out.println("DriverManager : " + DriverManager.class.getName());
        System.out.println("Connection : " + Connection.class.getName());
        System.out.println("Statement : " + Statement.class.getName());

        Enumeration<Driver> drivers = DriverManager.getDrivers();
        int count = 0;

        while(drivers.hasMoreElements()){
            drivers.nextElement();
            count++;
        }
        System.out.println("Registered drivers: " + count);
    }
}
