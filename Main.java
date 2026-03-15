import java.io.*;
import javax.swing.*;

class Main {

    public static void main(String[] args)
    {
        // Creating the main frame
        JFrame frame = new JFrame();

        // Creating a 20x20 grid of buttons
        JButton[][] buttons = new JButton[20][20];
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setBounds(j * 25 + 250, i * 25 + 50, 25, 25);
                frame.add(buttons[i][j]);
            }
        }

        // making the 20x20 grid color of the squares grey and when clicked make them green
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                buttons[i][j].setBackground(java.awt.Color.GRAY);
                int finalI = i;
                int finalJ = j;
                buttons[i][j].addActionListener(e -> {
                    if (buttons[finalI][finalJ].getBackground() == java.awt.Color.GRAY) {
                        buttons[finalI][finalJ].setBackground(java.awt.Color.GREEN);
                    } else {
                        buttons[finalI][finalJ].setBackground(java.awt.Color.GRAY);
                    }
                });
            }
        }

        // Creating the buttons
        JButton play = new JButton("Play");
        JButton step = new JButton("Step");
        JButton clear = new JButton("Clear");
        JButton random = new JButton("Random");

        // x axis, y axis, width, height
        play.setBounds(150, 200, 220, 50);
        step.setBounds(150, 300, 220, 50);
        clear.setBounds(150, 400, 220, 50);
        random.setBounds(150, 500, 220, 50);

        // adding the buttons to JFrame
        frame.add(play);
        frame.add(step);
        frame.add(clear);
        frame.add(random);

        // setting the width and height of frame
        frame.setSize(1000, 600);

        // using no layout managers
        frame.setLayout(null);

        // making the frame visible
        frame.setVisible(true);
    }
}