package entity;

public class Product {

    private int code;
    private String label;
    private double prix;

    public Product(int code, String label, double prix) {
        this.code = code;
        this.label = label;
        this.prix = prix;
    }

    public int getCode() {
        return code;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

}
