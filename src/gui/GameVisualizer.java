import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JPanel;

public class GameVisualizer extends JPanel
{
    private final Timer timer = new Timer(true);
    private final RobotModel model;

    public GameVisualizer(RobotModel model)
    {
        this.model = model;

        timer.schedule(new TimerTask()
        {
            @Override
            public void run()
            {
                model.update();
                repaint();
            }
        }, 0, 20);

        addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent e)
            {
                model.setTarget(e.getX(), e.getY());
            }
        });
    }

    @Override
    public void paint(Graphics g)
    {
        super.paint(g);
        Graphics2D g2d = (Graphics2D) g;

        drawRobot(g2d);
    }

    private void drawRobot(Graphics2D g)
    {
        int x = (int) model.getX();
        int y = (int) model.getY();

        AffineTransform t = AffineTransform.getRotateInstance(
                model.getDirection(), x, y);

        g.setTransform(t);

        g.setColor(Color.MAGENTA);
        g.fillOval(x - 15, y - 5, 30, 10);

        g.setColor(Color.BLACK);
        g.drawOval(x - 15, y - 5, 30, 10);
    }
}