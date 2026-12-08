package week_05;
import javax.swing.*; import java.nio.file.*; import java.security.cert.X509Certificate;
public class frm_Menu extends LabForm { 
 public frm_Menu(){super("LAB 5 - Hàm băm");setDefaultCloseOperation(EXIT_ON_CLOSE);button("Kết nối SQL Server",()->new frm_KetNoiSQL().setVisible(true));button("5.1 MD5",()->new frm_MD5().setVisible(true));button("5.2 SHA",()->new frm_SHA().setVisible(true));button("5.3 File Hash",()->new frm_FileHash().setVisible(true));button("5.4 Chứng chỉ X.509",()->new frm_SSL().setVisible(true));button("5.5 BCrypt",()->new frm_BCrypt().setVisible(true));button("Xem lịch sử băm",()->new frm_LichSu().setVisible(true));
finish();} 
 public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_Menu().setVisible(true));} }