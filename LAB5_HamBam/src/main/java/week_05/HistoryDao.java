package week_05; 
import java.security.cert.X509Certificate; 
import java.sql.Connection; 
import java.sql.PreparedStatement; 
import java.sql.ResultSet; 
import java.sql.SQLException; 
import javax.swing.table.DefaultTableModel; 
/** Ghi / đọc bảng dbo.HashHistory và dbo.CertificateHistory (LAB5_HamBam). */ public final class HistoryDao { 
 private HistoryDao() { 
 } 
 /** inputType: TEXT hoặc FILE; fileName = null khi băm văn bản. */ 
 public static void insertDigest(String algorithm, String inputType, String fileName, String  hashValue) throws SQLException { 
 String sql = "INSERT INTO HashHistory(Algorithm, InputType, FileName, HashValue) VALUES  (?, ?, ?, ?)"; 
 try (Connection con = DbConfig.open(); PreparedStatement ps = con.prepareStatement(sql)) {  ps.setString(1, algorithm); 
 ps.setString(2, inputType); 
 ps.setString(3, fileName); 
 ps.setString(4, hashValue); 
 ps.executeUpdate(); 
 } 
 } 
 public static String tryInsertDigest(String algorithm, String inputType, String fileName, String  hashValue) { 
 if (!DbConfig.isReady()) { 
 return "(Chưa kết nối SQL Server - chưa lưu lịch sử)"; 
 } 
 try { 
 insertDigest(algorithm, inputType, fileName, hashValue);
return "(Đã lưu lịch sử MySql)"; 
 } catch (SQLException ex) { 
 return "(Lỗi lưu lịch sử: " + ex.getMessage() + ")"; 
 } 
 } 
 public static String tryInsertCertificate(X509Certificate cert) { 
 if (!DbConfig.isReady()) { 
 return "(Chưa kết nối SQL Server - chưa lưu lịch sử)"; 
 } 
 String sql = "INSERT INTO CertificateHistory(SubjectDN, SerialHex, Sha256Fingerprint)  VALUES (?, ?, ?)"; 
 try (Connection con = DbConfig.open(); PreparedStatement ps = con.prepareStatement(sql)) {  ps.setString(1, cert.getSubjectX500Principal().getName()); 
 ps.setString(2, cert.getSerialNumber().toString(16).toUpperCase());  ps.setString(3, HashUtil.toHex(java.security.MessageDigest.getInstance("SHA-256").digest(cert.getEncoded()))); 
 ps.executeUpdate(); 
 return "(Đã lưu thông tin chứng chỉ vào SQL Server)"; 
 } catch (Exception ex) { 
 return "(Lỗi lưu lịch sử: " + ex.getMessage() + ")"; 
 } 
 } 
 public static DefaultTableModel emptyModel() { 
 return new DefaultTableModel(new Object[] {"Id", "Thời gian", "Thuật toán", "Loại", "Tên  tệp", "Giá trị băm"}, 0) { 
 @Override 
 public boolean isCellEditable(int row, int column) { 
 return false;
} }; } public static DefaultTableModel loadLatest(int limit) throws SQLException { DefaultTableModel m=emptyModel(); try(Connection c=DbConfig.open(); PreparedStatement p=c.prepareStatement("SELECT Id, CreatedAt, Algorithm, InputType, FileName, RTRIM(HashValue) FROM HashHistory ORDER BY Id DESC LIMIT ?")){p.setInt(1,limit);try(ResultSet r=p.executeQuery()){while(r.next())m.addRow(new Object[]{r.getLong(1),r.getTimestamp(2),r.getString(3),r.getString(4),r.getString(5),r.getString(6)});}}return m;} }