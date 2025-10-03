import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ChaikinPanel extends JPanel implements KeyListener, MouseListener {
    private List<Point> points = new ArrayList<>();
    private List<List<Point>> steps = new ArrayList<>();
    private boolean entered = false;
    private boolean lessThanOnePoint = false;
    private int currentStep = 0;
    private long lastTime = System.currentTimeMillis();

    public ChaikinPanel() {
        setBackground(Color.BLACK);
        setFocusable(true);
        addMouseListener(this);
        addKeyListener(this);

        Timer timer = new Timer(50, e -> {
            if (entered && !steps.isEmpty()) {
                long now = System.currentTimeMillis();
                if (now - lastTime > 500) {
                    currentStep++;
                    if (currentStep >= steps.size()) {
                        currentStep = 0;
                    }
                    lastTime = now;
                    repaint();
                }
            }
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.GREEN);
        g.drawString("-> Press Enter to start Chaikin", 20, 20);
        g.drawString("-> Left Click to add points", 20, 40);
        g.drawString("-> Need 2 points for line, 3+ for algo", 20, 60);
        g.drawString("-> Press Escape to quit", 20, 80);
        g.drawString("-> Press Delete to clear", 20, 100);

        for (Point p : points) {
            g.setColor(Color.GRAY);
            g.fillOval(p.x - 3, p.y - 3, 6, 6);
            g.setColor(Color.BLACK);
            g.fillOval(p.x - 1, p.y - 1, 2, 2);
        }

        if (lessThanOnePoint) {
            g.setColor(Color.RED);
            g.drawString("Please draw at least 2 points first!", 20, getHeight() - 20);
        }

        // draw lines
        if (entered && !steps.isEmpty()) {
            List<Point> step = steps.get(currentStep);
            g.setColor(Color.RED);
            if (step.size() == 1) {
                Point p = step.get(0);
                g.fillOval(p.x - 3, p.y - 3, 6, 6);
            } else if (step.size() == 2) {
                // two points, draw straight line
                Point a = step.get(0);
                Point b = step.get(1);
                g.drawLine(a.x, a.y, b.x, b.y);
            } else {
                // more than 2 points, draw polyline
                for (int i = 0; i < step.size() - 1; i++) {
                    Point a = step.get(i);
                    Point b = step.get(i + 1);
                    g.drawLine(a.x, a.y, b.x, b.y);
                }
            }
            g.drawString("Step " + (currentStep + 1), getWidth() - 80, getHeight() - 20);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        } else if (code == KeyEvent.VK_DELETE) {
            points.clear();
            entered = false;
            steps.clear();
            currentStep = 0;
            repaint();
        } else if (code == KeyEvent.VK_ENTER) {
            if (points.size() >= 1) {
                entered = true;
                steps.clear();
                List<Point> algoPoints = Chaikin.deepCopy(points);
                for (int i = 0; i < 7; i++) {
                    steps.add(Chaikin.deepCopy(algoPoints));
                    algoPoints = Chaikin.chaikinStep(algoPoints);
                }
                currentStep = 0;
                lastTime = System.currentTimeMillis();
            } else {
                lessThanOnePoint = true;
            }
            repaint();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (!entered) {
            points.add(new Point(e.getX(), e.getY()));
            lessThanOnePoint = false;
            repaint();
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}
    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}
