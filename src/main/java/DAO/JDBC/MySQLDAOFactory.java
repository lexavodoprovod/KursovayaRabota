package DAO.JDBC;

import DAO.Interfaces.IDAOFactory;
import DAO.Interfaces.TrackDAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static DAO.JDBC.Config.*;

public class MySQLDAOFactory implements IDAOFactory {
    private static IDAOFactory factory;


   private MySQLDAOFactory(){
       try{
           Class.forName("com.mysql.cj.jdbc.Driver");
       }catch (ClassNotFoundException e){
           e.printStackTrace();
       }
   }

   public static IDAOFactory getInstance(){
       if(factory == null){
           factory = new MySQLDAOFactory();
       }
       return factory;
   }

   private static Connection getConnection(){
       String connectionString = "jdbc:mysql://" + dbHost + ":" + dbPort + "/" + dbName;
       try{
           return DriverManager.getConnection(connectionString, dbUser, dbPass);
       }catch(SQLException e){
            e.printStackTrace();
       }
       return null;
   }



    @Override
    public TrackDAO getTrackDAO() {
        return new TrackDAOJdbc(getConnection());
    }
}
