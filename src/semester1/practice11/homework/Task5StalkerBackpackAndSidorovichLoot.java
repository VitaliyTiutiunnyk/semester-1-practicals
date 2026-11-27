package semester1.practice11.homework;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class Task5StalkerBackpackAndSidorovichLoot {
    public static final double MAX_SAFE_RADIATION = 50.0;
    public static final int RARE_ARTIFACT_MIN_PRICE = 15_000;

    public static void main(String[] args){
        var backpack = new ArrayList<Artifact>();
        backpack.add(new Artifact("Бенгальський вогонь", 9500, 14.5));
        backpack.add(new Artifact("Фоняча Пустушка", 0, 92.0));
        backpack.add(new Artifact("Крівник", 18500, 26.0));
        backpack.add(new Artifact("Аномальний Шлак", 1200, 135.4));
        backpack.add(new Artifact("Виверт", 11000, 18));
        backpack.add(new Artifact("Іржава Пустушка", 500, 78.5));
        backpack.add(new Artifact("Компас", 45000, 32));

        System.out.println("================ ☢️ S.T.A.L.K.E.R. 2: РЕЙД ДИКИМ СХОДОМ ЗОНИ ТА ЛАВКА СИДОРОВИЧА ☢️ ================");
        System.out.println("Сталкер: Скіф | Маршрут: Дикий Схід Зони -> Бункер Сидоровича | Допустима норма радіації: "
                + MAX_SAFE_RADIATION + " мкЗв/год");
        System.out.println();
        System.out.println("[1. ВМІСТ РЮКЗАКА ПІСЛЯ ВИЛАЗКИ (ДО ЧИСТКИ — " + backpack.size()
                + " об'єктів у ArrayList)]:");
        for (int i = 0; i < backpack.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + backpack.get(i));
        }
        double totalRadiation = 0;
        for (Artifact artifact : backpack) {
            totalRadiation += artifact.getRadiationLevel();
        }
        System.out.println("-".repeat(99));
        System.out.println("Всього знахідок у рюкзаку: " + backpack.size() + " шт. | Сумарний фон рюкзака: "
                + totalRadiation + " мкЗв/год (⚠️ НЕБЕЗПЕЧНИЙ РІВЕНЬ!)");

        System.out.println();
        System.out.println("[2. ДЕЗАКТИВАЦІЯ ТА ВІДСІЮВАННЯ ПУСТУШОК ЧЕРЕЗ ITERATOR]:");
        demonstrateFailFastOnBackpack(new ArrayList<>(backpack));
        System.out.println("  -> Запускаємо безпечне очищення рюкзака через Iterator<Artifact> та iterator.remove()...");
        int removedDuds = purgeRadioactiveDudsWithIterator(backpack, MAX_SAFE_RADIATION);
        System.out.println("  ✅ Очищення завершено! Вилучено радіоактивних пустушок: " + removedDuds + " шт.");

        double safeRadiation = 0;
        for (Artifact artifact : backpack) {
            safeRadiation += artifact.getRadiationLevel();
        }
        System.out.println("  Залишилося чистих артефактів у рюкзаку: " + backpack.size()
                + " шт. | Безпечний фон: " + safeRadiation + " мкЗв/год");

        System.out.println();
        System.out.println("[3. КОНТЕЙНЕРИ АРТЕФАКТІВ ТА РАНЖУВАННЯ ЗНАХІДОК ДЛЯ СИДОРОВИЧА]:");
        ArrayList<Artifact> leadSpecialContainer = new ArrayList<>();
        ArrayList<Artifact> standardBeltContainer = new ArrayList<>();
        distributeAndRankForSidorovich(backpack, leadSpecialContainer, standardBeltContainer);

        System.out.println();
        findTopArtifactAndPrintReceipt(backpack);
        System.out.println("=".repeat(99));
    }

    public static void demonstrateFailFastOnBackpack(List<Artifact> backpack) {
        try {
            for (Artifact artifact : backpack) {
                if (artifact.isRadioactiveDud(MAX_SAFE_RADIATION)) {
                    backpack.remove(artifact);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("  ⚡ [Перевірка КПК]: Спроба прямого backpack.remove() у циклі for-each перехоплена -> ConcurrentModificationException!");
        }
    }

    public static int purgeRadioactiveDudsWithIterator(List<Artifact> backpack, double maxRadiation) {
        Iterator<Artifact> iterator = backpack.iterator();
        int removedDuds = 0;

        while (iterator.hasNext()) {
            Artifact current = iterator.next();
            if (current.getRadiationLevel() > maxRadiation || current.getCostKarbovanets() <= 0) {
                System.out.println("  ☢️ [Iterator.remove] Викинуто небезпечну пустушку: '"
                        + current.getName() + "' (Радіація: " + current.getRadiationLevel()
                        + " мкЗв/год > " + maxRadiation + ")");
                iterator.remove();
                removedDuds++;
            }
        }
        return removedDuds;
    }

    public static void distributeAndRankForSidorovich(List<Artifact> cleanLoot,
                                                      List<Artifact> leadContainer,
                                                      List<Artifact> standardPouch) {
        for (Artifact artifact : cleanLoot) {
            if (artifact.getCostKarbovanets() >= RARE_ARTIFACT_MIN_PRICE) {
                leadContainer.add(artifact);
            } else {
                standardPouch.add(artifact);
            }
        }

        sortByPriceDescending(cleanLoot);
        sortByPriceDescending(leadContainer);
        sortByPriceDescending(standardPouch);

        System.out.println("  🛡️ Свинцевий спецконтейнер (>= 15 000 крб, " + leadContainer.size()
                + " шт.): " + describeContainer(leadContainer));
        System.out.println("  🎒 Стандартний контейнер   (<  15 000 крб, " + standardPouch.size()
                + " шт.): " + describeContainer(standardPouch));
    }

    public static void findTopArtifactAndPrintReceipt(List<Artifact> cleanLoot) {
        System.out.println("  📋 Фінальний чек та ранжований список хабару у Сидоровича:");
        for (int i = 0; i < cleanLoot.size(); i++) {
            Artifact artifact = cleanLoot.get(i);
            System.out.println("    " + placeLabel(i) + " #" + (i + 1) + ". "
                    + padName(artifact.getName()) + " — "
                    + padPrice(artifact.getCostKarbovanets()) + " крб (Фон: "
                    + artifact.getRadiationLevel() + " мкЗв/год)");
        }

        int totalCost = 0;
        int maxCost = Integer.MIN_VALUE;
        Artifact topArtifact = null;

        for (Artifact artifact : cleanLoot) {
            totalCost += artifact.getCostKarbovanets();
            if (artifact.getCostKarbovanets() > maxCost) {
                maxCost = artifact.getCostKarbovanets();
                topArtifact = artifact;
            }
        }

        System.out.println("-".repeat(99));
        System.out.println("  👑 Найдорожчий артефакт рейду: '" + topArtifact.getName()
                + "' (" + formatKarbovanets(maxCost) + " крб)");
        System.out.println("  💰 ПІДСУМКОВА ВАРТІСТЬ ЧИСТОГО ХАБАРУ: "
                + formatKarbovanets(totalCost) + " крб");
        System.out.println("  💬 Сидорович: «Непоганий улов із Дикого Сходу, Скіфе! Добре, що радіоактивні пустушки відсіяв — тримай свої "
                + formatKarbovanets(totalCost) + " карбованців!»");
    }

    private static void sortByPriceDescending(List<Artifact> artifacts) {
        for (int i = 0; i < artifacts.size() - 1; i++) {
            for (int j = 0; j < artifacts.size() - 1 - i; j++) {
                if (artifacts.get(j).getCostKarbovanets()
                        < artifacts.get(j + 1).getCostKarbovanets()) {
                    Artifact temp = artifacts.get(j);
                    artifacts.set(j, artifacts.get(j + 1));
                    artifacts.set(j + 1, temp);
                }
            }
        }
    }

    private static String describeContainer(List<Artifact> artifacts) {
        StringBuilder builder = new StringBuilder("[");
        for (int i = 0; i < artifacts.size(); i++) {
            if (i > 0) {
                builder.append(", ");
            }
            Artifact artifact = artifacts.get(i);
            builder.append("'").append(artifact.getName()).append("' (")
                    .append(formatKarbovanets(artifact.getCostKarbovanets())).append(" крб)");
        }
        return builder.append("]").toString();
    }

    private static String placeLabel(int index) {
        if (index == 0) {
            return "🥇";
        }
        if (index == 1) {
            return "🥈";
        }
        if (index == 2) {
            return "🥉";
        }
        return "  ";
    }

    private static String padName(String name) {
        return String.format(Locale.US, "'%-18s'", name);
    }

    private static String padPrice(int price) {
        return String.format(Locale.US, "%6s", formatKarbovanets(price));
    }

    private static String formatKarbovanets(int amount) {
        return String.format(Locale.US, "%,d", amount).replace(',', ' ');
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
        String cost = String.format(Locale.US, "%,d", costKarbovanets).replace(',', ' ');
        return String.format(Locale.US, "[Артефакт: '%-18s' | Ціна: %6s крб | Радіація: %5.1f мкЗв/год]",
                name, cost, radiationLevel);
    }
}
