package semester1.practice12;
import java.util.*;
import java.util.Objects;

public class Task28 {
    public static void run(){
        Set<FinancialAsset> portfolio = new HashSet<>();
        portfolio.add(new GovernmentBond("BOND1", 10000));
        portfolio.add(new TechStock("NVDA", 5000));
        portfolio.add(new TechStock("AMD", 3000));
        portfolio.add(new TechStock("NVDA", 7000));
        System.out.println("Portfolio size: " + portfolio.size());
        portfolio.removeIf(asset -> asset.annualYieldPercent() < 5.0);
        double totalProfit = 0;
        for (FinancialAsset asset : portfolio) {
            totalProfit += asset.calculateAnnualProfit();
        }
        System.out.println("Annual portfolio profit: " + totalProfit);

    }
}
abstract class FinancialAsset {
    private final String ticker;
    protected double investedAmount;

    public FinancialAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = investedAmount;
    }

    public String getTicker() {
        return ticker;
    }

    public abstract double annualYieldPercent();

    public final double calculateAnnualProfit() {
        return investedAmount * annualYieldPercent() / 100;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticker);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        FinancialAsset asset = (FinancialAsset) obj;
        return Objects.equals(ticker, asset.ticker);
    }
}
class GovernmentBond extends FinancialAsset {

    public GovernmentBond(String ticker, double investedAmount) {
        super(ticker, investedAmount);
    }

    @Override
    public double annualYieldPercent() {
        return 4.0;
    }
}
class TechStock extends FinancialAsset {

    public TechStock(String ticker, double investedAmount) {
        super(ticker, investedAmount);
    }

    @Override
    public double annualYieldPercent() {
        return 12.0;
    }
}
