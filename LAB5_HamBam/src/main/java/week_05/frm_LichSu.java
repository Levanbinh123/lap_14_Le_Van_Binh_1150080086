package week_05;
import javax.swing.*; import java.nio.file.*; import java.security.cert.X509Certificate;
public class frm_LichSu extends LabForm { 
 public frm_LichSu(){super("Lịch sử SQL Server");var table=new JTable(HistoryDao.emptyModel());row("50 dòng mới nhất",new JScrollPane(table));var s=new JLabel();button("Tải lại",()->{table.setModel(HistoryDao.loadLatest(50));s.setText("Đã tải "+table.getRowCount()+" dòng");});row("Trạng thái",s);try{table.setModel(HistoryDao.loadLatest(50));}catch(Exception ex){s.setText(ex.getMessage());}
finish();} 
 public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_LichSu().setVisible(true));} }