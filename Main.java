import java.io.*;
import javax.swing.*;

class JButtonWithStatus extends JButton{
    boolean alive;

    JButtonWithStatus() {
        this.alive = false;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
        if (alive) {
            this.setBackground(java.awt.Color.GREEN);
        } else {
            this.setBackground(java.awt.Color.BLACK);
        }
    }

    public int checkNeighbors(JButtonWithStatus[][] newGen, int i, int j) {
        int aliveNeighbors = 0;

       for(int x = -1; x <= 1; x++) {
            for(int y = -1; y <= 1; y++) {
                if(x == 0 && y == 0) {
                    continue;
                }
                if(i + x >= 0 && i + x < newGen.length && j + y >= 0 && j + y < newGen[0].length) {
                    if(newGen[i + x][j + y].isAlive()) {
                        aliveNeighbors++;
                    }
                }
            }
        }


        // if(newGen[i+1][j] != null && newGen[i+1][j].isAlive() ||
        //     newGen[i-1][j] != null && newGen[i-1][j].isAlive() ||
        //     newGen[i][j+1] != null && newGen[i][j+1].isAlive() ||
        //     newGen[i][j-1] != null && newGen[i][j-1].isAlive() ||
        //     newGen[i+1][j+1] != null && newGen[i+1][j+1].isAlive() ||
        //     newGen[i-1][j-1] != null && newGen[i-1][j-1].isAlive() ||
        //     newGen[i+1][j-1] != null && newGen[i+1][j-1].isAlive() ||
        //     newGen[i-1][j+1] != null && newGen[i-1][j+1].isAlive()) {
        //     aliveNeighbors++;
        // }
        return aliveNeighbors;
    }

    public static void main(String[] args) {
        Main.main(args);
    }
}

public class Main {
    public static void main(String[] args) {
        // Creating the main frame
        JFrame frame = new JFrame();

        // Creating a 20x20 grid of buttons
        JButtonWithStatus[][] buttons = new JButtonWithStatus[20][20];
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                buttons[i][j] = new JButtonWithStatus();
                buttons[i][j].setBounds(j * 25 + 250, i * 25 + 50, 25, 25);
                frame.add(buttons[i][j]);
            }
        }

        // making the grid color of the squares grey and when clicked green
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                buttons[i][j].setBackground(java.awt.Color.BLACK);
                int finalI = i;
                int finalJ = j;
                buttons[i][j].addActionListener(e -> {
                    if (buttons[finalI][finalJ].getBackground() == java.awt.Color.BLACK) {
                        buttons[finalI][finalJ].setAlive(true);
                    } else {
                        buttons[finalI][finalJ].setAlive(false);
                    }
                });
            }
        }

        // creating the buttons
        JButton play = new JButton("Play");
        JButton step = new JButton("Step");
        JButton clear = new JButton("Clear");
        JButton random = new JButton("Random");

        // x axis, y axis, width, height
        play.setBounds(50, 200, 200, 50);
        step.setBounds(50, 300, 200, 50);
        clear.setBounds(50, 400, 200, 50);
        random.setBounds(50, 500, 200, 50);

        // adding the buttons to JFrame
        frame.add(play);
        frame.add(step);
        frame.add(clear);
        frame.add(random);

        // setting the width and height of frame
        frame.setSize(1000, 600);

        // end the Java process when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // using no layout managers
        frame.setLayout(null);

        // making the frame visible
        frame.setVisible(true);

        // random
        random.addActionListener(c -> {
            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < 20; j++) {
                    int randomNum = (int) (Math.random() * 2);
                    if (randomNum == 1) {
                        buttons[i][j].setAlive(true);
                    } else {
                        buttons[i][j].setAlive(false);
                    }
                }
            }
        });

        // clear
        clear.addActionListener(c -> {
            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < 20; j++) {
                    buttons[i][j].setAlive(false);
                }
            }
        });

        // step
        step.addActionListener(c -> {
            JButtonWithStatus[][] newGen = new JButtonWithStatus[20][20];
            boolean isEmpty = true;

            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < 20; j++) {
                    newGen[i][j] = new JButtonWithStatus();
                    newGen[i][j].setAlive(buttons[i][j].isAlive());
                    if (buttons[i][j].isAlive()) {
                        isEmpty = false;
                    }
                }
            }

            if (!isEmpty) {
                for (int i = 0; i < 20; i++) {
                    for (int j = 0; j < 20; j++) {
                        if(newGen[i][j].checkNeighbors(newGen,i,j) < 2) {
                            newGen[i][j].setAlive(false);
                        } else if (newGen[i][j].checkNeighbors(newGen,i,j) == 3) {
                            newGen[i][j].setAlive(true);
                        } else if (newGen[i][j].checkNeighbors(newGen,i,j) > 3) {
                            newGen[i][j].setAlive(false);
                        }
                    }
            }

            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < 20; j++) {
                    buttons[i][j].setAlive(newGen[i][j].isAlive());
                }
            }

            }
        });

        // play
        Timer timer = new Timer(250, e -> {
                step.doClick();
        });
        play.addActionListener(c -> {
            if (!timer.isRunning()) {
                timer.start();
                play.setText("Pause");
            } else {
                timer.stop();
                play.setText("Play");
            }
        });
    }
}