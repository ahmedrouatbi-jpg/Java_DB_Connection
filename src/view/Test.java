package view;

import dao.MyConnection;

import java.sql.SQLException;

public class Test {
    public static void main(String[] args) {
        try{
            MyConnection myConnection= new MyConnection();
            if (myConnection.getMyConnection() != null){
                System.out.println("Connection Established");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
