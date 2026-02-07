import java.awt.*;
import java.awt.event.*;

class MyFrame extends Frame implements ActionListener {
    MyButton btn1, btn2;

    MyFrame() {
        setTitle("Frame in Java");
        setSize(800, 600);
        setLayout(new FlowLayout());
        setBackground(Color.YELLOW);

        btn1 = new MyButton("OK");
        btn2 = new MyButton("Cancel");

        btn1.addActionListener(this);
        btn2.addActionListener(this);

        add(btn1);
        add(btn2);
    }

    public void actionPerformed(ActionEvent e) {
        System.out.println("Button Clicked: " + e.getActionCommand());
    }
}

class MyPanel extends Panel {
    MyPanel() {
        setBackground(Color.GREEN);
        setLayout(new FlowLayout());
        setSize(600, 600);
    }
}

class MyButton extends Button {
    MyButton(String label) {
        super(label);
    }
}

public class problem1 {
    public static void main(String[] args) {
        MyFrame frame = new MyFrame();
        MyPanel panel = new MyPanel();
        frame.add(panel);
        frame.setVisible(true);

        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
    }
}