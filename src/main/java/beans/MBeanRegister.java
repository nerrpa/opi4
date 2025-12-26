package beans;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

import javax.management.*;
import java.lang.management.ManagementFactory;

@ApplicationScoped
public class MBeanRegister {

    private Points pointsBean;
    private Click clickBean;

    @PostConstruct
    public void init() {
        try {
            MBeanServer server = ManagementFactory.getPlatformMBeanServer();

            pointsBean = new Points();
            clickBean = new Click();

            ObjectName pointsName = new ObjectName("Lab4:type=PointsMBean");
            ObjectName clickName  = new ObjectName("Lab4:type=ClickMBean");

            if (!server.isRegistered(pointsName)) {
                server.registerMBean(pointsBean, pointsName);
            }
            if (!server.isRegistered(clickName)) {
                server.registerMBean(clickBean, clickName);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Points getPointsBean() {
        return pointsBean;
    }

    public Click getClickBean() {
        return clickBean;
    }
}


