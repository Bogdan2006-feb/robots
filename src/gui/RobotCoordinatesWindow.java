import javax.swing.*;
import java.awt.*;

public class RobotCoordinatesWindow extends JInternalFrame implements RobotListener
{
    private JLabel label;

    public RobotCoordinatesWindow()
    {
        super("Координаты робота", true, true, true, true);

        label = new JLabel("x=0 y=0");
        add(label, BorderLayout.CENTER);

        setSize(200,100);
    }

    @Override
    public void onRobotMoved(double x, double y, double direction)
    {
        label.setText(String.format("x=%.2f y=%.2f", x, y));
    }
}