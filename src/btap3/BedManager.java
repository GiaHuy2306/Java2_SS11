package btap3;

import btap1.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BedManager {

    public void updateBedStatus(String bedId) {

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            DBContext db = new DBContext();
            conn = db.getConnection();

            String sql = "UPDATE beds SET bed_status = ? WHERE bed_id = ?";
            ps = conn.prepareStatement(sql);

            ps.setString(1, "Đang sử dụng");
            ps.setString(2, bedId);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Cập nhật thành công giường: " + bedId);
            } else {
                System.out.println("Mã giường không tồn tại: " + bedId);
            }

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }

    public static void main (String[] args) {
        BedManager bedManager = new BedManager();
        bedManager.updateBedStatus("Bed_001");
        bedManager.updateBedStatus("Bed_999");
    }
}
