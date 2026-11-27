package semester1.practice12;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Task39 {
    public static void run(){
        List<RpgHero> party = new ArrayList<>(List.of(
                new Warrior("Арнольд", 120),
                new Mage("Мерлін", 80),
                new Ranger("Леголас", 95),
                new Mage("Тінь", 40)
        ));

        System.out.println("Загін на початок бою:");
        for (RpgHero hero : party) {
            System.out.println("  " + hero);
        }

        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("\nХід " + turn + ":");
            Iterator<RpgHero> iterator = party.iterator();
            while (iterator.hasNext()) {
                RpgHero hero = iterator.next();

                hero.addBuff("HASTE");
                hero.addBuff("HASTE");
                System.out.println("  " + hero.getName() + " отримує баф HASTE, активні бафи: "
                        + hero.getActiveBuffs());

                if (hero instanceof Poisonable poisonable && poisonable.isPoisoned()) {
                    poisonable.tickPoison();
                    System.out.println("  " + hero.getName() + " втрачає HP від отрути, тепер HP: "
                            + hero.getHp());
                }

                if (hero instanceof Regenerating regenerating) {
                    regenerating.healTurn();
                }

                if (hero.getHp() <= 0) {
                    System.out.println("  " + hero.getName() + " вибуває з бою");
                    iterator.remove();
                }
            }
            System.out.println("  Героїв у загоні після ходу: " + party.size());
        }

        System.out.println("\nЗагін після трьох ходів:");
        for (RpgHero hero : party) {
            System.out.println("  " + hero);
        }
    }
}

abstract class RpgHero {
    private final String name;
    protected int hp;
    private final Set<String> activeBuffs = new HashSet<>();

    RpgHero(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public void addBuff(String buff) {
        activeBuffs.add(buff);
    }

    public Set<String> getActiveBuffs() {
        return new HashSet<>(activeBuffs);
    }

    public abstract String getHeroClass();

    @Override
    public String toString() {
        return getHeroClass() + " " + name + " (HP: " + hp + ", бафи: " + activeBuffs + ")";
    }
}

interface Poisonable {
    boolean isPoisoned();

    void tickPoison();
}

interface Regenerating {
    void healTurn();
}

class Warrior extends RpgHero {
    Warrior(String name, int hp) {
        super(name, hp);
    }

    @Override
    public String getHeroClass() {
        return "Воїн";
    }
}

class Mage extends RpgHero implements Poisonable {
    private int poisonTicks = 2;

    Mage(String name, int hp) {
        super(name, hp);
    }

    @Override
    public String getHeroClass() {
        return "Маг";
    }

    @Override
    public boolean isPoisoned() {
        return poisonTicks > 0;
    }

    @Override
    public void tickPoison() {
        hp -= 25;
        poisonTicks--;
    }
}

class Ranger extends RpgHero implements Regenerating {
    Ranger(String name, int hp) {
        super(name, hp);
    }

    @Override
    public String getHeroClass() {
        return "Лучник";
    }

    @Override
    public void healTurn() {
        hp += 10;
        System.out.println("  " + getName() + " регенерує 10 HP, тепер HP: " + hp);
    }
}
