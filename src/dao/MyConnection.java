package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.lang.Class.forName;

public class MyConnection {

    private final static String serverName = "localhost";
    private final static int port = 3306;
    private final static String dbName = "gestion_produit";
    private final static String userName = "root";
    private final static String password = "";

    public Connection getMyConnection() {
        return myConnection;
    }

    private Connection myConnection;

    public MyConnection() throws ClassNotFoundException, SQLException {
        //chargement du pilote
        forName("com.mysql.jdbc.Driver");

        //Formater lurl de connection
        String url = "jdbc:mysql://" + serverName + ":" + port + "/" + dbName;

        //recuperer la connexion
        myConnection = DriverManager.getConnection(url, userName, password);

    }

}
