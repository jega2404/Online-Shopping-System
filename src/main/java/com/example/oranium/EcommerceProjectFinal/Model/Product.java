package com.example.oranium.EcommerceProjectFinal.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_Id")  // Matches your DB column
    private int productId;

    @Column(name = "Product_Name") // Matches your DB column
    private String productName;

    @Column(name = "Product_Desc") // Matches your DB column, create this column in DB if missing
    private String productDesc;

    @Column(name = "Product_Price") // Matches your DB column, create this column in DB if missing
    private double productPrice;

    @Column(name="Product_Qty")
    private int productQuantity;

//    @Column(name = "Product_Image") // Matches your DB column, create this column in DB if missing
//    @OneToOne(fetch = FetchType.EAGER)

    private String productImage;

    // Default constructor
    public Product() {
    }

    // Constructor with all fields except ID
    public Product(String productName, String productDesc, double productPrice, String productImage,int productQuantity) {
        this.productName = productName;
        this.productDesc = productDesc;
        this.productPrice = productPrice;
        this.productImage = productImage;
        this.productQuantity=productQuantity;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productDesc='" + productDesc + '\'' +
                ", productPrice=" + productPrice +
                ", productQuantity=" + productQuantity +
                ", productImage='" + productImage + '\'' +
                '}';
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(int productQuantity) {
        this.productQuantity = productQuantity;
    }

    // Constructor with all fields
    public Product(int productId, String productName, String productDesc, double productPrice, String productImage) {
        this.productId = productId;
        this.productName = productName;
        this.productDesc = productDesc;
        this.productPrice = productPrice;
        this.productImage = productImage;
    }

    // Getters and Setters
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDesc() {
        return productDesc;
    }

    public void setProductDesc(String productDesc) {
        this.productDesc = productDesc;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductImage() {
        return productImage;
    }

    public void setProductImage(String productImage) {
        this.productImage = productImage;
    }

}
