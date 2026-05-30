import javax.swing.JFrame;
//creating a window
// class First{
//     public static void main(String args[]){
//         JFrame frame = new JFrame("my first window");
//         frame.setSize(300,400);
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setVisible(true);
//     }
// }

import javax.swing.JButton;
//adding button
// class First{
//     public static void main(String args[]){
//         JFrame frame = new JFrame("my first window");
//         JButton button = new JButton("click me");
//         frame.add(button);

//         frame.setSize(300,400);
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setVisible(true);
//     }
// }

//adding event listner
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

class First{
    public static void main(String args[]){
        JFrame frame = new JFrame("my first window");
        JButton button = new JButton("click me");
        button.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                System.out.println("button was clicked");
            }
        });
        frame.add(button);
        
        frame.setSize(300,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}