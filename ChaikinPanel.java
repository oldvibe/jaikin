import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ChaikinPanel extends JPanel {
    private final List<Point> points = new ArrayList<>();
    private final List<List<Point>> steps = new ArrayList<>();
    private boolean entered = false;
    private boolean lessThanOnePoint = false;
    private int currentStep = 0;
    private long lastTime = System.currentTimeMillis();

    public ChaikinPanel() {
        setBackground(Color.BLACK);
        setFocusable(true);

        // --- Mouse click handler ---
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!entered) {
                    Point pt = new Point(e.getX(), e.getY());
                    if (points.contains(pt)) { 
                        return;
                    }
                    points.add(new Point(e.getX(), e.getY()));
                    lessThanOnePoint = false;
                    repaint();
                }
            }
        });

        // --- Keyboard handler ---
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPressed(e);
            }
        });

        // --- Animation timer ---
        Timer timer = new Timer(50, e -> {
            if (entered && !steps.isEmpty() && points.size() >= 3) {
                long now = System.currentTimeMillis();
                if (now - lastTime > 500) {
                    currentStep = (currentStep + 1) % steps.size();
                    lastTime = now;
                    repaint();
                }
            }
        });
        timer.start();
    }

    private void handleKeyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        } else if (code == KeyEvent.VK_SPACE) {
            points.clear();
            entered = false;
            steps.clear();
            currentStep = 0;
            repaint();
        } else if (code == KeyEvent.VK_ENTER) {
            if (points.size() < 2) {
                lessThanOnePoint = true;
                repaint();
                return;
            }

            entered = true;
            lessThanOnePoint = false;
            steps.clear();

            if (points.size() >= 3) {
                List<Point> algoPoints = Chaikin.deepCopy(points);
                for (int i = 0; i < 7; i++) {
                    steps.add(Chaikin.deepCopy(algoPoints));
                    algoPoints = Chaikin.chaikinStep(algoPoints);
                }
                currentStep = 0;
                lastTime = System.currentTimeMillis();
            }
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.GREEN);
        g.drawString("-> Press Enter to start Chaikin", 20, 20);
        g.drawString("-> Left Click to add points", 20, 40);
        g.drawString("-> Press Delete to clear", 20, 60);
        g.drawString("-> Press Escape to quit", 20, 80);

        for (Point p : points) {
            g.setColor(Color.GRAY);
            g.fillOval(p.x - 3, p.y - 3, 6, 6);
            g.setColor(Color.BLACK);
            g.fillOval(p.x - 1, p.y - 1, 2, 2);
        }

        if (lessThanOnePoint) {
            g.setColor(Color.RED);
            g.drawString("Please draw at least two points first!", 20, getHeight() - 20);
        }

        if (entered) {
            g.setColor(Color.RED);

            if (points.size() == 1) {
                Point p = points.get(0);
                g.fillOval(p.x - 3, p.y - 3, 6, 6);
            } else if (points.size() == 2) {
                Point a = points.get(0);
                Point b = points.get(1);
                g.drawLine(a.x, a.y, b.x, b.y);
            } else if (!steps.isEmpty()) {
                List<Point> step = steps.get(currentStep);
                for (int i = 0; i < step.size() - 1; i++) {
                    Point a = step.get(i);
                    Point b = step.get(i + 1);
                    g.drawLine(a.x, a.y, b.x, b.y);
                }
                g.drawString("Step " + (currentStep + 1), getWidth() - 80, getHeight() - 20);
            }
        }
    }
}