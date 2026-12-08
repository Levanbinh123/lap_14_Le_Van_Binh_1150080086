package week_05;
import javax.swing.*; import java.nio.file.*; import java.security.cert.X509Certificate;
public class frm_SHA extends LabForm { 
 public frm_SHA(){super("5.2 - SHA");var a=area("Plaintext",2,true);var h1=area("SHA-1",2,false);var h2=area("SHA-256",2,false);var h3=area("SHA-512",3,false);var s=new JLabel();button("SHA Hash",()->{h1.setText(SHAUtil.sha1(a.getText()));h2.setText(SHAUtil.sha256(a.getText()));h3.setText(SHAUtil.sha512(a.getText()));HistoryDao.tryInsertDigest("SHA-1","TEXT",null,h1.getText());HistoryDao.tryInsertDigest("SHA-512","TEXT",null,h3.getText());s.setText("40 / 64 / 128 HEX. "+HistoryDao.tryInsertDigest("SHA-256","TEXT",null,h2.getText()));});row("Trạng thái",s);
finish();} 
 public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_SHA().setVisible(true));} }