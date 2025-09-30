import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionUtility {

    private final static String url="jdbc:postgresql://localhost:5432/scb2025demo";
    private final static String username="postgres";

    private final static String password="sa";

    static Connection conn = null;

    public static Connection getConnection(){
        try{
            //load the driver
            Class.forName("org.postgresql.Driver");

            //create the connection
            conn = DriverManager.getConnection(url,username,password);
            System.out.println("Connected Successfully !");
        }
        catch (ClassNotFoundException e){
            StackTraceElement[] trace = e.getStackTrace();
            for(StackTraceElement element : trace){
                System.out.println("Exception at : "+element);
            }
        }
        catch (Exception e){
            StackTraceElement[] trace = e.getStackTrace();
            for(StackTraceElement element : trace){
                System.out.println("Exception at : "+element);
            }
        }
        return  conn;
    }
}
