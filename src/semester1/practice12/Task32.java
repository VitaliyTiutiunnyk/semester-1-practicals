package semester1.practice12;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Task32 {
    public static void run(){
        SmartHomeHub hub = new SmartHomeHub();
        hub.addSensor(new TempSensor("T-01", true, 21.5));
        hub.addSensor(new MotionSensor("M-01", false));
        hub.addSensor(new SmokeSensor("S-01", true));
        hub.addSensor(new TempSensor("T-02", false, 18.0));
        hub.addSensor(new MotionSensor("M-02", true));
        hub.addSensor(new SmokeSensor("S-02", true));

        System.out.println("Датчики, підключені до хабу:");
        for (AbstractSensor sensor : hub) {
            System.out.println("  " + sensor);
        }

        int removed = hub.removeOfflineSensors();
        System.out.println("\nПісля відключення неактивних датчиків (видалено: " + removed + "):");
        for (AbstractSensor sensor : hub) {
            System.out.println("  " + sensor);
        }

        System.out.println("\nКалібрування датчиків, які підтримують цю операцію:");
        hub.calibrateAllSupported();
    }
}

abstract class AbstractSensor {
    private final String sensorId;
    private boolean active;

    AbstractSensor(String sensorId, boolean active) {
        this.sensorId = sensorId;
        this.active = active;
    }

    public String getSensorId() {
        return sensorId;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public abstract String getSensorType();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractSensor other = (AbstractSensor) obj;
        return Objects.equals(sensorId, other.sensorId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(sensorId);
    }

    @Override
    public String toString() {
        return getSensorType() + " [" + sensorId + "], активний: " + active;
    }
}

interface Calibratable {
    void calibrate();
}

class TempSensor extends AbstractSensor implements Calibratable {
    private final double temperature;

    TempSensor(String sensorId, boolean active, double temperature) {
        super(sensorId, active);
        this.temperature = temperature;
    }

    @Override
    public String getSensorType() {
        return "Датчик температури";
    }

    @Override
    public void calibrate() {
        System.out.println("  Відкалібровано " + getSensorId()
                + " (температура: " + temperature + " °C)");
    }
}

class MotionSensor extends AbstractSensor {
    MotionSensor(String sensorId, boolean active) {
        super(sensorId, active);
    }

    @Override
    public String getSensorType() {
        return "Датчик руху";
    }
}

class SmokeSensor extends AbstractSensor implements Calibratable {
    SmokeSensor(String sensorId, boolean active) {
        super(sensorId, active);
    }

    @Override
    public String getSensorType() {
        return "Датчик диму";
    }

    @Override
    public void calibrate() {
        System.out.println("  Відкалібровано " + getSensorId()
                + " (перевірка чутливості до диму)");
    }
}

class SmartHomeHub implements Iterable<AbstractSensor> {
    private final Set<AbstractSensor> sensors = new LinkedHashSet<>();

    public void addSensor(AbstractSensor sensor) {
        sensors.add(sensor);
    }

    public int removeOfflineSensors() {
        int removed = 0;
        Iterator<AbstractSensor> iterator = sensors.iterator();
        while (iterator.hasNext()) {
            if (!iterator.next().isActive()) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    public void calibrateAllSupported() {
        for (AbstractSensor sensor : sensors) {
            if (sensor instanceof Calibratable calibratable) {
                calibratable.calibrate();
            }
        }
    }

    @Override
    public Iterator<AbstractSensor> iterator() {
        return Collections.unmodifiableSet(sensors).iterator();
    }
}
