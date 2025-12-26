package beans;

import javax.management.NotificationBroadcasterSupport;

public class Click extends NotificationBroadcasterSupport implements ClickMBean {
    private long lastClickTime = -1;
    private double avgInterval = 0;
    private int clickCount = 0;
    //private long seqNum = 0;

    @Override
    public void recordClick() {
        long now = System.currentTimeMillis();
        if (lastClickTime != -1) {
            long interval = now - lastClickTime;
            clickCount++;
            avgInterval = avgInterval + (interval - avgInterval) / clickCount;
        }
        lastClickTime = now;
    }

    @Override
    public double getAverageClickInterval() {
        return avgInterval;
    }
}


