package semester1.practice11.homework;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class Task5StalkerBackpackAndSidorovichLoot {
    public static final double MAX_SAFE_RADIATION = 50.0;
    public static void demonstrateFailFastOnBackpack(List<Artifact> backpack) {
        try {
            for (Artifact artifact : backpack) {
                if (artifact.isRadioactiveDud(MAX_SAFE_RADIATION)) {
                    backpack.remove(artifact);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("⚡ [Перевірка КПК]: ConcurrentModificationException!");
        }
    }
        public static int purgeRadioactiveDudsWithIterator(List<Artifact> backpack, double maxSafeRadiation) {
            int removedCount = 0;

            Iterator<Artifact> iterator = backpack.iterator();

            while (iterator.hasNext()) {
                Artifact artifact = iterator.next();

                if (artifact.isRadioactiveDud(maxSafeRadiation)) {
                    iterator.remove();
                    removedCount++;
                }
            }

            return removedCount;
        }
    public static void main(String[] args){

        var backpack = new ArrayList<Artifact>();
        backpack.add(new Artifact("Бенгальський вогонь", 9500, 14.5));
        backpack.add(new Artifact("Фоняча Пустушка", 0, 92.0));
        backpack.add(new Artifact("Крівник", 18500, 26.0));
        backpack.add(new Artifact("Аномальний Шлак", 1200, 135.4));
        backpack.add(new Artifact("Виверт", 11000, 18));
        backpack.add(new Artifact("Іржава Пустушка", 500, 78.5));
        backpack.add(new Artifact("Компас", 45000, 32));

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         ☢️ S.T.A.L.K.E.R. 2 — КПК СКІФА ☢️                       ║");
        System.out.println("║                   РЕЙД: ДИКИЙ СХІД ЗОНИ → БУНКЕР СИДОРОВИЧА                     ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════╝");
        System.out.println("  Допустима норма радіації: " + MAX_SAFE_RADIATION + " мкЗв/год");

// 1. Рюкзак
        System.out.println("\n" + "═".repeat(85));
        System.out.println("  [1] ☢️ ІНВЕНТАР ПІСЛЯ ВИЛАЗКИ");
        System.out.println("═".repeat(85));

        for (int i = 0; i < backpack.size(); i++) {
            System.out.printf("  %2d | %s%n", i + 1, backpack.get(i));
        }

        double totalRadiation = 0;
        for (Artifact artifact : backpack) {
            totalRadiation += artifact.getRadiationLevel();
        }

        System.out.println("─".repeat(85));
        System.out.printf("  Знахідок: %d | Сумарний фон: %.1f мкЗв/год%n",
                backpack.size(), totalRadiation);

// 2. Перевірка помилки
        System.out.println("\n" + "═".repeat(85));
        System.out.println("  [2] ⚡ ПЕРЕВІРКА НЕБЕЗПЕКИ FOR-EACH");
        System.out.println("═".repeat(85));

        demonstrateFailFastOnBackpack(new ArrayList<>(backpack));

// 3. Очищення
        System.out.println("\n" + "═".repeat(85));
        System.out.println("  [3] 🧹 ОЧИЩЕННЯ РЮКЗАКА ЧЕРЕЗ ITERATOR");
        System.out.println("═".repeat(85));

        int removedCount = purgeRadioactiveDudsWithIterator(backpack, MAX_SAFE_RADIATION);

        System.out.println("  Видалено небезпечних артефактів: " + removedCount);
        System.out.println("  Залишилося безпечних артефактів: " + backpack.size());

// 4. Розподіл
        ArrayList<Artifact> leadContainer = new ArrayList<>();
        ArrayList<Artifact> standardBelt = new ArrayList<>();

        for (Artifact artifact : backpack) {
            if (artifact.getCostKarbovanets() >= 15000) {
                leadContainer.add(artifact);
            } else {
                standardBelt.add(artifact);
            }
        }

        System.out.println("\n" + "═".repeat(85));
        System.out.println("  [4] 📦 РОЗПОДІЛ ЗДОБИЧІ");
        System.out.println("═".repeat(85));

        System.out.println("\n  >> СВИНЦЕВИЙ КОНТЕЙНЕР:");
        for (Artifact artifact : leadContainer) {
            System.out.println("     " + artifact);
        }

        System.out.println("\n  >> ЗВИЧАЙНИЙ ПОЯС:");
        for (Artifact artifact : standardBelt) {
            System.out.println("     " + artifact);
        }

        System.out.println("─".repeat(85));
        System.out.println("  Контейнер: " + leadContainer.size()
                + " | Пояс: " + standardBelt.size());

// 5. Сортування
        ArrayList<Artifact> rankedArtifacts = new ArrayList<>();

        for (Artifact artifact : backpack) {
            rankedArtifacts.add(artifact);
        }

        for (int i = 0; i < rankedArtifacts.size(); i++) {
            for (int j = i + 1; j < rankedArtifacts.size(); j++) {
                if (rankedArtifacts.get(i).getCostKarbovanets()
                        < rankedArtifacts.get(j).getCostKarbovanets()) {

                    Artifact temp = rankedArtifacts.get(i);
                    rankedArtifacts.set(i, rankedArtifacts.get(j));
                    rankedArtifacts.set(j, temp);
                }
            }
        }

        System.out.println("\n" + "═".repeat(85));
        System.out.println("  [5] 🏆 РЕЙТИНГ АРТЕФАКТІВ ЗА ВАРТІСТЮ");
        System.out.println("═".repeat(85));

        for (int i = 0; i < rankedArtifacts.size(); i++) {
            System.out.printf("  ТОП-%d | %s%n", i + 1, rankedArtifacts.get(i));
        }

// 6. Найдорожчий
        int maxPrice = Integer.MIN_VALUE;
        Artifact mostExpensive = null;

        for (Artifact artifact : backpack) {
            if (artifact.getCostKarbovanets() > maxPrice) {
                maxPrice = artifact.getCostKarbovanets();
                mostExpensive = artifact;
            }
        }

        System.out.println("\n" + "═".repeat(85));
        System.out.println("  [6] 💎 НАЙЦІННІША ЗНАХІДКА");
        System.out.println("═".repeat(85));
        System.out.println("  " + mostExpensive);

// 7. Чек
        int totalCost = 0;

        for (Artifact artifact : backpack) {
            totalCost += artifact.getCostKarbovanets();
        }

        System.out.println("\n" + "╔" + "═".repeat(83) + "╗");
        System.out.println("║                         💰 ЧЕК СИДОРОВИЧА 💰                                  ║");
        System.out.println("╠" + "═".repeat(83) + "╣");
        System.out.printf("║  Кількість артефактів: %-58d║%n", backpack.size());
        System.out.printf("║  Загальна вартість: %,d крб%-52s║%n", totalCost, "");
        System.out.println("╚" + "═".repeat(83) + "╝");

        System.out.println("\n              ☢️ РЕЙД ЗАВЕРШЕНО. ПОВЕРНЕННЯ НА БАЗУ ☢️");


    }
}
class Artifact{
    private String name;
    private int costKarbovanets;
    private double radiationLevel;
    Artifact(String name, int costKarbovanets, double radiationLevel){
        this.name=name; this.costKarbovanets=costKarbovanets; this.radiationLevel=radiationLevel;

    }
    public String getName(){
        return name;
    }
    public double getRadiationLevel() {
        return radiationLevel;
    }
    public int getCostKarbovanets() {
        return costKarbovanets;
    }
    public boolean isRadioactiveDud(double maxSafeRadiation){
        return radiationLevel > maxSafeRadiation || costKarbovanets <= 0;
    }

    @Override
    public String toString() {
        String cost = String.format("%,d", costKarbovanets).replace(',', ' ');
        return String.format("[Артефакт: '%-18s' | Ціна: %6s крб | Радіація: %5.1f мкЗв/год]",
                name, cost, radiationLevel);
    }
}

