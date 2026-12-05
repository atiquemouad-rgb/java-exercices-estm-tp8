package Config;

import DBException.DbException;
import entities.ActionBD;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbConnection {
    private static Connection connection;


    public static Connection getconnection() {
        try {
            if (connection != null) {
                return connection;
            }
            Properties prop = new Properties();
            try{
                InputStream input = DbConnection.class.getClassLoader().getResourceAsStream("App.properties");
                if(input ==null){
                    throw new DbException("Fichier inexstants");
                }
                prop.load(input);
            }catch (Exception e){
                e.printStackTrace();
                throw new DbException("Erreur dans la recuperation : " + e.getClass().getSimpleName() + " - " + e.getMessage());
            }
            connection = DriverManager.getConnection(prop.getProperty("app.url"),prop.getProperty("app.user"),prop.getProperty("app.pass"));
            connection.setAutoCommit(false);
            return connection;
        }catch (Exception e){
            e.printStackTrace();
            throw new DbException("Erreur dans la recuperation : " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }



    }

    public static void commit(ActionBD action){
        try{
            boolean transaction=false;
            if(connection.getAutoCommit()) {
                connection.setAutoCommit(false);
                transaction = true;
            }
            action.executer();
            if(transaction){
                connection.commit();
                connection.setAutoCommit(true);
            }

        }catch (Exception e){
            try {
                rollback();
            }catch (RuntimeException er){
                throw new DbException("Erreur : " +er.getMessage());
            }
            System.out.println("Erreur dans la connection");
        }
        try {
            connection.setAutoCommit(true);

        }catch (Exception e){
            throw new DbException("Erreur dans la connection");
        }
    }

    public static void rollback(){
        try{
            if(!connection.getAutoCommit()) {
                connection.rollback();
                connection.setAutoCommit(true);
            }
        }catch (SQLException e){
            System.out.println("Erreur dans la connection");
        }
    }
    public static void fermer(){
        try {
            if(!connection.getAutoCommit()) {
                connection.commit();
            }
            connection.close();
        }catch (Exception e){
            throw new DbException("Erreur dans la fermeture");
        }
    }

}
