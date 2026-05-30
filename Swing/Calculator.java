import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class Calculator{
    public static void main(String args[]){
   JFrame frame = new JFrame("Calculator");
   frame.setLayout(new GridLayout(5,2));
   JLabel A = new JLabel("A");
   JTextField a = new JTextField();
   JLabel B = new JLabel("B");
   JTextField b = new JTextField();
   JLabel OP = new JLabel("OP");
   JTextField op = new JTextField();
   JButton cal = new JButton("calculate");
   JLabel res = new JLabel("Result : ");
   cal.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent e){
         int a1 = Integer.parseInt(a.getText());
         int b1 = Integer.parseInt(b.getText());
         String text = op.getText();
         if(text.equals("sum")){ System.out.println(a1+b1);
         int p = a1+b1;
          res.setText("Result : "+p);
         }
    }
   });
   frame.add(A);
   frame.add(a);
   frame.add(B);
   frame.add(b);
   frame.add(op);
   frame.add(cal);
   frame.add(res);
   frame.setSize(400,400);
   frame.setVisible(true);
   frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
}