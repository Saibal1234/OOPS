import java.awt.*;
import java.awt.event.*;

// Main class
public class layoutDemo extends Frame implements ActionListener {

    CardLayout card; // optional 
    Button b1, b2, b3, b4, b5;
    Panel bluePanel; // New panel

    public layoutDemo() {
        // --- Frame settings ---
        setTitle("AWT Layout Manager Demo");
        setSize(400, 300);
        setLayout(new FlowLayout()); // First layout

        // --- Buttons for FlowLayout demo ---
        b1 = new Button("One");
        b2 = new Button("Two");
        b3 = new Button("Three");
        b4 = new Button("Four");
        b5 = new Button("Switch to GridLayout");

        // --- Create a blue panel ---
        bluePanel = new Panel();
        bluePanel.setBackground(Color.blue);
        bluePanel.setPreferredSize(new Dimension(30, 30)); // Set panel size

        // Add components to frame
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);
        add(bluePanel); // Add blue panel to frame

        // Add action listener
        b5.addActionListener(this);

        // --- Add window listener to close window properly ---
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // When "Switch to GridLayout" is clicked
        setLayout(new GridLayout(2, 2, 10, 10)); // rows, cols, hgap, vgap
        removeAll(); // Remove old layout components

        add(new Button("A"));
        add(new Button("B"));
        add(new Button("C"));
        add(new Button("D"));

        validate(); // Refresh layout
    }

    public static void main(String[] args) {
        new layoutDemo();
    }
}