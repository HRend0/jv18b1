package management;

import java.sql.Date;

public class Product {
    private int productId;
    private String productName;
    private double productPrice;
    private String productTitle;
    private Date productCreated;
    private String productCatalog;
    private String productStatus;

    public Product() {}

    public Product(String productName, double productPrice, String productTitle, Date productCreated, String productCatalog, String productStatus) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.productTitle = productTitle;
        this.productCreated = productCreated;
        this.productCatalog = productCatalog;
        this.productStatus = productStatus;
    }

    public Product(int productId, String productName, double productPrice, String productTitle, Date productCreated, String productCatalog, String productStatus) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productTitle = productTitle;
        this.productCreated = productCreated;
        this.productCatalog = productCatalog;
        this.productStatus = productStatus;
    }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getProductPrice() { return productPrice; }
    public void setProductPrice(double productPrice) { this.productPrice = productPrice; }

    public String getProductTitle() { return productTitle; }
    public void setProductTitle(String productTitle) { this.productTitle = productTitle; }

    public Date getProductCreated() { return productCreated; }
    public void setProductCreated(Date productCreated) { this.productCreated = productCreated; }

    public String getProductCatalog() { return productCatalog; }
    public void setProductCatalog(String productCatalog) { this.productCatalog = productCatalog; }

    public String getProductStatus() { return productStatus; }
    public void setProductStatus(String productStatus) { this.productStatus = productStatus; }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Tên: %-15s | Giá: %-8.2f | Tiêu đề: %-15s | Ngày tạo: %s | Danh mục: %-12s | Trạng thái: %s",
                productId, productName, productPrice, productTitle, productCreated, productCatalog, "1".equals(productStatus) ? "Hoạt động" : "Ẩn");
    }
}