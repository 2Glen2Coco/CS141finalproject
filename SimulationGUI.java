package cs141project;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.Timer;
import javax.swing.SwingUtilities;

// Displays the simulation and its controls.
public class SimulationGUI extends JPanel {

    private World world;
    private Timer timer;
    private JButton playButton;

    private int cellSize = 30;

    // Creates the world, buttons and animation timer.
    public SimulationGUI() {

        world = new World();

        setLayout(new BorderLayout());

        playButton = new JButton("Play");

        JButton resetButton = new JButton("Reset");

        JPanel controls = new JPanel();

        controls.add(playButton);
        controls.add(resetButton);

        add(controls, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(
                world.getWidth() * cellSize,
                world.getHeight() * cellSize + 40));

        // Run one simulation turn whenever the timer fires.
        timer = new Timer(Settings.TURN_DELAY, e -> {

            world.takeTurn();
            repaint();
        });

        playButton.addActionListener(e -> togglePlay());

        resetButton.addActionListener(e -> reset());
    }

    // Starts or pauses the simulation.
    public void togglePlay() {

        if (timer.isRunning()) {

            timer.stop();
            playButton.setText("Play");

        } else {

            timer.start();
            playButton.setText("Pause");
        }
    }

    // Stops the simulation and creates a new world.
    public void reset() {

        timer.stop();

        playButton.setText("Play");

        world = new World();

        repaint();
    }

    // Draws the current grid and its entities.
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        for (int row = 0; row < world.getHeight(); row++) {

            for (int col = 0; col < world.getWidth(); col++) {

                int x = col * cellSize;
                int y = row * cellSize;

                Entity entity = world.getEntity(row, col);

                g.setColor(Color.WHITE);

                g.fillRect(x, y, cellSize, cellSize);

                g.setColor(Color.LIGHT_GRAY);

                g.drawRect(x, y, cellSize, cellSize);

                if (entity != null) {

                    if (entity.getSymbol() == 'F') {

                        g.setColor(Color.GREEN);

                    } else if (entity.getSymbol() == 'C') {

                        g.setColor(Color.BLUE);

                    } else {

                        g.setColor(Color.RED);
                    }

                    g.fillOval(
                            x + 5,
                            y + 5,
                            cellSize - 10,
                            cellSize - 10);
                }
            }
        }
    }

    // Creates and displays the application window.
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Creature Simulation");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.add(new SimulationGUI());

            frame.pack();

            frame.setResizable(false);

            frame.setLocationRelativeTo(null);

            frame.setVisible(true);
        });
    }

}