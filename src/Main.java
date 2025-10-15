import javax.swing.*;
import java.awt.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("Swing!");

        // make a frame (window)
        JFrame frame = new JFrame("Dice Roller");

        // a label to display our results
        JLabel rollResult = new JLabel("Hello!");

        // make a d6 button
        JButton rollD6 = new JButton("Roll a d6");
        // actionListner controls what the button does on click. This one is using a lambda function
        rollD6.addActionListener(e -> {
            // calculate the result of a d6 roll
            int roll = (int) (Math.random() * 6) + 1;
            // set the label to display that result
            rollResult.setText("You rolled a " + roll);
        });
        // resize the button (this won't always be the exact size, layout may do some modification)
        rollD6.setPreferredSize(new Dimension(100,30));

        // make a d12 button
        JButton rollD12 = new JButton("Roll a d12");
        // actionListner controls what the button does on click. This one is using a lambda function
        rollD12.addActionListener(e -> {
            // calculate the result of a d12 roll
            int roll = (int) (Math.random() * 12) + 1;
            // set the label to display that result
            rollResult.setText("You rolled a " + roll);
        });
        // resize the button (this won't always be the exact size, layout may do some modification)
        rollD12.setPreferredSize(new Dimension(100, 30));

        // make a panel to hold buttons
        JPanel rollPanel = new JPanel();
        rollPanel.setLayout(new BoxLayout(rollPanel, BoxLayout.X_AXIS));

        // position and add results label
        rollResult.setHorizontalAlignment(SwingConstants.CENTER);
        rollResult.setVerticalAlignment(SwingConstants.CENTER);
        frame.add(rollResult);

        // add buttons to panel
        // the horizontal glue here keeps the two buttons centered
        rollPanel.add(Box.createHorizontalGlue());
        rollPanel.add(rollD6);
        rollPanel.add(rollD12);
        rollPanel.add(Box.createHorizontalGlue());

        // add panel to frame
        frame.add(rollPanel, BorderLayout.NORTH);


        // Set up window
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // make the window appear
        frame.setVisible(true);
    }
}