package semester1.practice12;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Task37 {
    public static void run(){
        Set<AbstractFlight> schedule = new LinkedHashSet<>();
        schedule.add(new DomesticFlight("PS-101", 45, "Львів"));
        schedule.add(new InternationalCharterFlight("PS-202", 200, "Туреччина"));
        schedule.add(new DomesticFlight("PS-303", 190, "Одеса"));
        schedule.add(new InternationalCharterFlight("PS-404", 30, "Польща"));
        schedule.add(new InternationalCharterFlight("PS-505", 15, "Туреччина"));
        schedule.add(new DomesticFlight("PS-606", 120, "Харків"));

        System.out.println("Розклад до скасування:");
        for (AbstractFlight flight : schedule) {
            System.out.println("  " + flight);
        }

        System.out.println();

        int cancelled = 0;
        Iterator<AbstractFlight> iterator = schedule.iterator();
        while (iterator.hasNext()) {
            AbstractFlight flight = iterator.next();
            if (flight.getDelayMinutes() > 180) {
                System.out.println("Скасовано рейс " + flight.getFlightCode()
                        + " (затримка " + flight.getDelayMinutes() + " хв)");
                iterator.remove();
                cancelled++;
            }
        }
        System.out.println("\nСкасовано рейсів із затримкою понад 180 хв: " + cancelled);

        TreeSet<String> countries = new TreeSet<>();
        for (AbstractFlight flight : schedule) {
            if (flight instanceof InternationalFlight international) {
                countries.add(international.getDestinationCountry());
            }
        }
        System.out.println("Країни призначення активних міжнародних рейсів: " + countries);
    }
}

abstract class AbstractFlight {
    private final String flightCode;
    private final int delayMinutes;

    AbstractFlight(String flightCode, int delayMinutes) {
        this.flightCode = flightCode;
        this.delayMinutes = delayMinutes;
    }

    public String getFlightCode() {
        return flightCode;
    }

    public int getDelayMinutes() {
        return delayMinutes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractFlight other = (AbstractFlight) obj;
        return Objects.equals(flightCode, other.flightCode);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(flightCode);
    }

    @Override
    public String toString() {
        return flightCode + " | затримка: " + delayMinutes + " хв";
    }
}

interface InternationalFlight {
    String getDestinationCountry();
}

class DomesticFlight extends AbstractFlight {
    private final String city;

    DomesticFlight(String flightCode, int delayMinutes, String city) {
        super(flightCode, delayMinutes);
        this.city = city;
    }

    @Override
    public String toString() {
        return super.toString() + " | внутрішній рейс до " + city;
    }
}

class InternationalCharterFlight extends AbstractFlight implements InternationalFlight {
    private final String destinationCountry;

    InternationalCharterFlight(String flightCode, int delayMinutes, String destinationCountry) {
        super(flightCode, delayMinutes);
        this.destinationCountry = destinationCountry;
    }

    @Override
    public String getDestinationCountry() {
        return destinationCountry;
    }

    @Override
    public String toString() {
        return super.toString() + " | міжнародний чартер до " + destinationCountry;
    }
}
