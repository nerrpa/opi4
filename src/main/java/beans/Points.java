package beans;

import javax.management.MBeanNotificationInfo;
import javax.management.Notification;
import javax.management.NotificationBroadcasterSupport;

public class Points extends NotificationBroadcasterSupport implements PointsMBean {

    private int total = 0;
    private int notInArea = 0;
    private long seqNum = 1;

    @Override
    public synchronized void addPoint(
            double x,
            double y,
            boolean isInsideArea,
            boolean isOutsidePlot
    ) {
        total++;

        if (isOutsidePlot) {
            Notification notification = new Notification(
                    "PointOutsidePlot",
                    this,
                    seqNum++,
                    System.currentTimeMillis(),
                    "Точка (" + x + ", " + y + ") вышла за пределы отображаемой координатной плоскости"
            );
            sendNotification(notification);
            return;
        }

        if (!isInsideArea) {
            notInArea++;
        }
    }

    @Override
    public synchronized int getTotalPoints() {
        return total;
    }

    @Override
    public synchronized int getPointsOutOfArea() {
        return notInArea;
    }

    @Override
    public MBeanNotificationInfo[] getNotificationInfo() {
        return new MBeanNotificationInfo[] {
                new MBeanNotificationInfo(
                        new String[] { "PointOutsidePlot" },
                        Notification.class.getName(),
                        "Уведомление при выходе точки за пределы отображаемой области"
                )
        };
    }
}


