package Com_Utility;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
 
public class SQL_DataBase_Connectivity {
 
	
    public static Connection getConnection() throws Exception {
        
        String url = "";
        String username = "Rohit";
        String password = "password";
        
        
        
        Connection connection = DriverManager.getConnection(url, username, password);
        return connection;
    }
    
 
    public static String getDataFromDatabase(String query) throws Exception {
 
        Connection connection = getConnection();
        Statement statement = connection.createStatement();
        
        ResultSet resultSet = statement.executeQuery(query);
        String result = "";
       
        if (resultSet.next()) {
            result = resultSet.getString(1); 
        }
 
   
        connection.close();
        return result;
 
    }
}
 
