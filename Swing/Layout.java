import javax.swing.*;
import java.awt.*;
//flow layout
// class Layout{
//     public static void main(String args[]){
//         JFrame frame =new JFrame("Pritam Paul");
//         frame.setLayout(new FlowLayout());
//         JButton b1 = new JButton("b1");
//         JButton b2 = new JButton("b2");
//         JButton b3 = new JButton("b3");
//         frame.setSize(400,400);
//         frame.add(b1);
//         frame.add(b2);
//         frame.add(b3);
//         frame.setVisible(true);
//     }
// }

//boarder Layout
// class Layout{
//     public static void main(String args[]){
//         JFrame frame =new JFrame("Pritam Paul");
//         frame.setLayout(new BorderLayout());
//         frame.add(new JButton("NORTH"),BorderLayout.NORTH);
//         frame.add(new JButton("SOUTH"),BorderLayout.SOUTH);
//         frame.add(new JButton("EAST"),BorderLayout.EAST);
//         frame.add(new JButton("WEST"),BorderLayout.WEST);
//         frame.add(new JButton("CENTER"),BorderLayout.CENTER);
//          frame.setSize(400,400);
//         frame.setVisible(true);
//     }
// }


//grid layout
class Layout{
    public static void main(String args[]){
        JFrame frame =new JFrame("Pritam Paul");
        frame.setLayout(new GridLayout(2,2));
        JButton b1 = new JButton("b1");
        JButton b2 = new JButton("b2");
        JButton b3 = new JButton("b3");
        JButton b4 = new JButton("b4");
        JButton b5 = new JButton("b5");

        frame.setSize(400,400);
        frame.add(b1);
        frame.add(b2);
        frame.add(b3);
        frame.add(b4);
        frame.add(b5);
        frame.setVisible(true);
    }
}