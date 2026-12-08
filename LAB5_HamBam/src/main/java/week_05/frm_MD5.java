package week_05;
import javax.swing.*; import java.nio.file.*; import java.security.cert.X509Certificate;
public class frm_MD5 extends LabForm { 
 public frm_MD5(){super("5.1 - MD5");var a=area("Plaintext",3,true);var h=area("MD5",2,false);var s=new JLabel();button("MD5 Hash",()->{String v=MD5Util.md5(a.getText());h.setText(v);s.setText("32 HEX. "+HistoryDao.tryInsertDigest("MD5","TEXT",null,v));});row("Trạng thái",s);
finish();} 
 public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_MD5().setVisible(true));} }