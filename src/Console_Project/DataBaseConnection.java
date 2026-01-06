package Console_Project;

import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.Connection;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DataBaseConnection {
    private static DataBaseConnection instance;
    private static Connection connection;
    private static final Logger logger=LogManager.getLogger();

    private DataBaseConnection() {
        try {
            connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/JournalApp","root","abi@1234");
            logger.info("JDBC Connection successful");
        }catch(SQLException e) {
            logger.fatal("JDBC Connection Failed");
        }
    }

    public static DataBaseConnection getInstant() {
        if(instance==null)
            instance=new DataBaseConnection();
        logger.info("accessed getInstant of dbConnection");
        return instance;
    }

    public Connection getConnection() {
        logger.info("accessed get connection of dbConnection");
        return connection;
    }
}
