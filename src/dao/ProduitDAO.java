package dao;

import entity.Product;

import java.sql.SQLException;

public class ProduitDAO {

    MyConnection myConnection;
    public ProduitDAO() throws SQLException, ClassNotFoundException {
        myConnection = new MyConnection();
    }

    public boolean addProduct(Product product){
        return false;
    }

    public Product getProduct(int code){
        Product current = null;
        return current;
    }

}
