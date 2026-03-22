package btap1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.sql.DriverManager.getConnection;

// Phần 1 - Phân tích
//        Cạn kiệt tài nguyên (Connection Pool Exhaustion): Mỗi cơ sở dữ liệu (MySQL, SQL Server...) đều có một giới hạn
//        tối đa số lượng kết nối đồng thời (Max Connections). Khi bạn gọi getConnection() mà không close(), kết nối đó
//        vẫn chiếm dụng bộ nhớ và một "slot" trong hàng đợi của Server. Khi đạt ngưỡng giới hạn, Server sẽ từ chối mọi
//        yêu cầu mới, khiến ứng dụng bị treo.
//
//        Rò rỉ bộ nhớ (Memory Leak): Mỗi đối tượng Connection trong Java chiếm một phần RAM. Nếu tích tụ hàng nghìn kết
//        nối treo, JVM sẽ sớm gặp lỗi OutOfMemoryError.
//
//        Tình trạng khẩn cấp trong y tế: Trong môi trường bệnh viện, việc không thể truy xuất hồ sơ bệnh nhân trong vài
//        phút có thể dẫn đến những sai sót y khoa nghiêm trọng. Hệ thống cần sự ổn định tuyệt đối (High Availability).

// Phần 2 - Thực thi: Viết lại lớp DBContext

public class DBContext {

    private static final String URL = "jdbc:mysql://localhost:3306/Hospital_DB";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "123456";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}