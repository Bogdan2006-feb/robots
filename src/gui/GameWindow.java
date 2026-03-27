import javax.swing.*;
import java.awt.*;

public class GameWindow extends JInternalFrame
{
    public GameWindow(RobotModel model)
    {
        super("Игровое поле", true, true, true, true);

        GameVisualizer visualizer = new GameVisualizer(model);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(visualizer, BorderLayout.CENTER);

        add(panel);
        setSize(400,400);
    }
}