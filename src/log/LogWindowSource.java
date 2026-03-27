import java.lang.ref.WeakReference;
import java.util.*;

public class LogWindowSource
{
    private final int m_iQueueLength;


    private final LinkedList<LogEntry> m_messages = new LinkedList<>();

    private final ArrayList<WeakReference<LogChangeListener>> m_listeners = new ArrayList<>();

    public LogWindowSource(int iQueueLength)
    {
        m_iQueueLength = iQueueLength;
    }

    public void registerListener(LogChangeListener listener)
    {
        synchronized (m_listeners)
        {
            m_listeners.add(new WeakReference<>(listener));
        }
    }

    public void unregisterListener(LogChangeListener listener)
    {
        synchronized (m_listeners)
        {
            m_listeners.removeIf(ref -> {
                LogChangeListener l = ref.get();
                return l == null || l == listener;
            });
        }
    }

    public void append(LogLevel logLevel, String strMessage)
    {
        LogEntry entry = new LogEntry(logLevel, strMessage);

        synchronized (m_messages)
        {
            m_messages.addLast(entry);

            // ограничение размера
            if (m_messages.size() > m_iQueueLength)
            {
                m_messages.removeFirst();
            }
        }

        notifyListeners();
    }

    private void notifyListeners()
    {
        synchronized (m_listeners)
        {
            Iterator<WeakReference<LogChangeListener>> it = m_listeners.iterator();

            while (it.hasNext())
            {
                LogChangeListener listener = it.next().get();

                if (listener == null)
                {
                    // удаляем "мертвые" ссылки
                    it.remove();
                }
                else
                {
                    listener.onLogChanged();
                }
            }
        }
    }

    public int size()
    {
        synchronized (m_messages)
        {
            return m_messages.size();
        }
    }

    public Iterable<LogEntry> all()
    {
        synchronized (m_messages)
        {
            return new ArrayList<>(m_messages);
        }
    }

    public Iterable<LogEntry> range(int startFrom, int count)
    {
        synchronized (m_messages)
        {
            if (startFrom < 0 || startFrom >= m_messages.size())
            {
                return Collections.emptyList();
            }

            int to = Math.min(startFrom + count, m_messages.size());
            return new ArrayList<>(m_messages.subList(startFrom, to));
        }
    }
}