package btap4;

import btap1.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FindPatient {
    public void findPatientByName(String name) {

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            DBContext db = new DBContext();
            conn = db.getConnection();

            String sql = "SELECT * FROM patient WHERE patient_name = ?";
            ps = conn.prepareStatement(sql);

            ps.setString(1, name);

            rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(rs.getString("patient_name"));
            }

            if (!found) {
                System.out.println("Khong tim thay benh nhan");
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }

    public static void main(String[] args) {
        FindPatient patient = new FindPatient();
        patient.findPatientByName("John");
        patient.findPatientByName("Anna");
    }
}
