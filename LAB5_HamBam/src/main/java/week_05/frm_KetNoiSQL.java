package week_05;
import javax.swing.*; import java.nio.file.*; import java.security.cert.X509Certificate;
public class frm_KetNoiSQL extends LabForm { 
 public frm_KetNoiSQL(){super("Kết nối MySQL");
 var host=field("Server","127.0.0.1");
 var port=field("Port","3306");
 var db=field("Database","LAB5_HamBam");
 var u=field("User","lab5_user");
 var p=new JPasswordField(30);row("Password",p);
 var s=new JLabel("Chưa kết nối");
 button("Test Connection",()->{try{DbConfig.set(host.getText().trim(),Integer.parseInt(port.getText().trim()),db.getText().trim(),u.getText().trim(),p.getPassword());s.setText(DbConfig.test());}catch(Exception ex){DbConfig.clear();s.setText("Kết nối thất bại");throw ex;}});
 button("Xem lịch sử",()->new frm_LichSu().setVisible(true));row("Trạng thái",s);
finish();} 
 public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_KetNoiSQL().setVisible(true));} }