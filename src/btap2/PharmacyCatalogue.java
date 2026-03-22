package btap2;

import java.sql.*;

import static java.sql.DriverManager.getConnection;

public class PharmacyCatalogue {
    private static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "123456";

    public static void main(String[] args) {
        String sql = "SELECT medicine_name, stock FROM medicine";

        try {
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            boolean isEmpty = true;

            while (rs.next()) {
                isEmpty = false;

                String name = rs.getString("medicine_name");
                int stock = rs.getInt("stock");

                System.out.println("Tên thuốc: " + name + " - " + "Số lượng: " + stock);
            }

            if (isEmpty) {
                System.out.println("Kho thuốc trống");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
