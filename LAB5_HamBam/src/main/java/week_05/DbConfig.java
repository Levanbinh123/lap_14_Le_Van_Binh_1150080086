package week_05; 
import java.sql.Connection; 
import java.sql.DatabaseMetaData; 
import java.sql.DriverManager; 
import java.sql.SQLException; 

public final class DbConfig { 
 private static String server; 
 private static int port; 
 private static String database; 
 private static String user; 
 private static char[] password; 
 private DbConfig() { 
 } 
 public static synchronized void set(String newServer, int newPort, String newDatabase,  String newUser, char[] newPassword) { 
 if (newServer.isBlank() || newDatabase.isBlank() || newUser.isBlank()) {  throw new IllegalArgumentException("Server, Database và User không được để trống.");  } 
 if (newPort < 1 || newPort > 65535) { 
 throw new IllegalArgumentException("Port phải nằm trong khoảng 1 - 65535.");  } 
 server = newServer; 
 port = newPort; 
 database = newDatabase; 
 user = newUser; 
 password = newPassword.clone(); 
 } 
 public static synchronized void clear() { 
 server = null; 
 password = null; 
 } 
 /** true nếu đã nhập cấu hình và kết nối thử thành công. */ 
 public static synchronized boolean isReady() { 
 return server != null; 
 }
/** Mở một kết nối JDBC mới; nhớ đóng bằng try-with-resources. */ 
 public static synchronized Connection open() throws SQLException { 
 if (server == null) { 
 throw new SQLException("Chưa cấu hình SQL Server. Hãy mở form Kết nối SQL Server và bấm  Test Connection."); 
 } 
 String url = "jdbc:mysql://" + server + ":" + port
        + "/" + database
        + "?sslMode=DISABLED"
        + "&allowPublicKeyRetrieval=true"
        + "&connectTimeout=5000";
 return DriverManager.getConnection(url, user, new String(password)); 
 }
public static String test() throws SQLException { try(Connection c=open()){return "Kết nối thành công: "+c.getMetaData().getDatabaseProductName();} }
}
