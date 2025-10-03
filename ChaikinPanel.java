import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ChaikinPanel extends JPanel implements KeyListener, MouseListener {
    private List<Point> controlPoints = new ArrayList<>();
    private List<Point> workingPoints = new ArrayList<>();
    private int step = 0;

    public ChaikinPanel() {
        addMouseListener(this);
        addKeyListener(this);
        setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.RED);
        for (Point p : controlPoints) {
            g.fillOval(p.x - 4, p.y - 4, 8, 8);
        }

        g.setColor(Color.BLUE);
        for (int i = 0; i < workingPoints.size() - 1; i++) {
            Point a = workingPoints.get(i);
            Point b = workingPoints.get(i + 1);
            g.drawLine(a.x, a.y, b.x, b.y);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (controlPoints.size() < 2) return; 

            if (step == 0) {
                workingPoints = Chaikin.deepCopy(controlPoints);
            }
            if (step < 7) {
                workingPoints = Chaikin.chaikinStep(workingPoints);
                step++;
                repaint();
            } else {
                step = 0;
                workingPoints.clear();
                repaint();
            }
        } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        controlPoints.add(new Point(e.getX(), e.getY()));
        repaint();
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}
    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}
