package management;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/product";
    private static final String USER = "postgres";
    private static final String PASSWORD = "025689Rend";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM get_all_products()";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToProduct(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi tải danh sách sản phẩm: " + e.getMessage());
        }
        return list;
    }

    public void addProduct(Product p) {
        String sql = "CALL insert_product(?, ?, ?, ?, ?, ?::bit)";
        Connection conn = null;

        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, p.getProductName());
                stmt.setDouble(2, p.getProductPrice());
                stmt.setString(3, p.getProductTitle());
                stmt.setDate(4, p.getProductCreated());
                stmt.setString(5, p.getProductCatalog());
                stmt.setString(6, p.getProductStatus());

                stmt.execute();
                conn.commit();
                System.out.println("Thêm mới sản phẩm thành công!");
            }
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Transaction đã được Rollback do lỗi hệ thống.");
                } catch (SQLException ex) {
                    System.out.println("Lỗi khi rollback: " + ex.getMessage());
                }
            }
            System.out.println("Không thể thêm sản phẩm mới: " + e.getMessage());
        } finally {
            closeConnection(conn);
        }
    }

    public void updateProduct(Product p) {
        String sql = "CALL update_product(?, ?, ?, ?, ?, ?, ?::bit)";
        Connection conn = null;

        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, p.getProductId());
                stmt.setString(2, p.getProductName());
                stmt.setDouble(3, p.getProductPrice());
                stmt.setString(4, p.getProductTitle());
                stmt.setDate(5, p.getProductCreated());
                stmt.setString(6, p.getProductCatalog());
                stmt.setString(7, p.getProductStatus());

                stmt.execute();
                conn.commit();
                System.out.println("Cập nhật thông tin sản phẩm thành công!");
            }
        } catch (SQLException e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            System.out.println("Không thể cập nhật sản phẩm: " + e.getMessage());
        } finally {
            closeConnection(conn);
        }
    }

    public void deleteProduct(int id) {
        String sql = "CALL delete_product(?)";
        Connection conn = null;

        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, id);
                stmt.execute();
                conn.commit();
                System.out.println("Đã xóa sản phẩm mã số " + id + " thành công!");
            }
        } catch (SQLException e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            System.out.println("Không thể xóa sản phẩm: " + e.getMessage());
        } finally {
            closeConnection(conn);
        }
    }

    public List<Product> searchProductByName(String name) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM search_product_by_name(?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToProduct(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Lỗi tìm kiếm sản phẩm: " + e.getMessage());
        }
        return list;
    }

    public List<Product> getProductsSortedByPrice() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM get_products_sorted_by_price()";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToProduct(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi sắp xếp sản phẩm: " + e.getMessage());
        }
        return list;
    }

    public void displayCatalogStatistics() {
        String sql = "SELECT * FROM count_products_by_catalog()";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println(String.format("\n%-20s | %-10s", "Tên Danh Mục", "Số Lượng SP"));
            System.out.println("---------------------------------------");
            while (rs.next()) {
                System.out.println(String.format("%-20s | %-10d chiếc",
                        rs.getString("catalog_name"), rs.getLong("total_count")));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi hiển thị thống kê danh mục: " + e.getMessage());
        }
    }

    public boolean checkProductExists(int id) {
        String sql = "SELECT COUNT(*) FROM Product WHERE Product_Id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private void closeConnection(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    private Product mapResultSetToProduct(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getDouble("price"),
                rs.getString("title"),
                rs.getDate("created"),
                rs.getString("catalog"),
                rs.getString("status")
        );
    }
}