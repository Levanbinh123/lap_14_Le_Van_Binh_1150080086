package week_05;
import javax.swing.*; import java.awt.*;
class LabForm extends JFrame {
 JPanel body=new JPanel(); interface Task {void run() throws Exception;}
 LabForm(String title){super(title);setDefaultCloseOperation(DISPOSE_ON_CLOSE);body.setLayout(new BoxLayout(body,BoxLayout.Y_AXIS));body.setBorder(BorderFactory.createEmptyBorder(15,18,15,18));setContentPane(new JScrollPane(body));}
 void row(String label,JComponent c){JPanel p=new JPanel(new BorderLayout(8,4));p.add(new JLabel(label),BorderLayout.NORTH);p.add(c);p.setAlignmentX(LEFT_ALIGNMENT);body.add(p);body.add(Box.createVerticalStrut(7));}
 void button(String name,Task task){JButton b=new JButton(name);b.setAlignmentX(LEFT_ALIGNMENT);b.addActionListener(e->{try{task.run();}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage(),"Lỗi",JOptionPane.ERROR_MESSAGE);}});body.add(b);body.add(Box.createVerticalStrut(5));}
 JTextArea area(String label,int rows,boolean edit){JTextArea a=new JTextArea(rows,55);a.setLineWrap(true);a.setEditable(edit);row(label,new JScrollPane(a));return a;}
 JTextField field(String label,String value){JTextField f=new JTextField(value,45);row(label,f);return f;}
 void finish(){pack();setSize(Math.max(650,getWidth()),Math.min(780,getHeight()+15));setLocationRelativeTo(null);}
}