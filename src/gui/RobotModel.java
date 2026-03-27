import java.util.ArrayList;

public class RobotModel
{
    private double x = 100;
    private double y = 100;
    private double direction = 0;

    private int targetX = 150;
    private int targetY = 100;

    private final double maxVelocity = 0.1;
    private final double maxAngularVelocity = 0.005;

    private final ArrayList<RobotListener> listeners = new ArrayList<>();

    public void addListener(RobotListener l)
    {
        listeners.add(l);
    }

    private void notifyListeners()
    {
        for (RobotListener l : listeners)
        {
            l.onRobotMoved(x, y, direction);
        }
    }

    public void setTarget(int x, int y)
    {
        targetX = x;
        targetY = y;
    }

    public void update()
    {
        double dist = distance(x, y, targetX, targetY);
        if (dist < 1)
            return;

        double angleToTarget = angleTo(x, y, targetX, targetY);
        double angleDiff = normalize(angleToTarget - direction);

        double angularVelocity = maxAngularVelocity * Math.signum(angleDiff);

        if (Math.abs(angleDiff) < 0.1)
            angularVelocity = 0;

        move(maxVelocity, angularVelocity, 10);

        notifyListeners();
    }

    private void move(double velocity, double angularVelocity, double duration)
    {
        x += velocity * duration * Math.cos(direction);
        y += velocity * duration * Math.sin(direction);
        direction = normalize(direction + angularVelocity * duration);
    }

    private double distance(double x1, double y1, double x2, double y2)
    {
        double dx = x1 - x2;
        double dy = y1 - y2;
        return Math.sqrt(dx*dx + dy*dy);
    }

    private double angleTo(double fromX, double fromY, double toX, double toY)
    {
        return Math.atan2(toY - fromY, toX - fromX);
    }

    private double normalize(double angle)
    {
        while (angle < -Math.PI) angle += 2*Math.PI;
        while (angle > Math.PI) angle -= 2*Math.PI;
        return angle;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getDirection() { return direction; }
}