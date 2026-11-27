package semester1.practice12;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Task35 {
    public static void run(){
        Set<String> blacklistedDomains =
                new HashSet<>(List.of("spam.net", "phishing.org", "casino.biz"));

        List<EmailMessage> inbox = new ArrayList<>(List.of(
                new EmailMessage("m-01", "company.com", "Звіт за тиждень", 0.10),
                new EmailMessage("m-02", "spam.net", "Виграйте мільйон", 0.95),
                new EmailMessage("m-03", "shop.ua", "Знижка 30% на все", 0.40),
                new EmailMessage("m-01", "company.com", "Звіт за тиждень", 0.10),
                new EmailMessage("m-04", "phishing.org", "Підтвердіть пароль", 0.60),
                new EmailMessage("m-05", "bank.ua", "Термінова оплата", 0.85),
                new EmailMessage("m-06", "friend.net", "Привіт, як справи?", 0.05),
                new EmailMessage("m-07", "casino.biz", "Безкоштовні оберти", 0.30),
                new EmailMessage("m-06", "friend.net", "Привіт, як справи?", 0.05)
        ));

        System.out.println("Листів у вхідних до фільтрації: " + inbox.size());

        Set<String> seenIds = new HashSet<>();
        int removedByBlacklist = 0;
        int removedBySpam = 0;
        int removedAsDuplicate = 0;

        Iterator<EmailMessage> iterator = inbox.iterator();
        while (iterator.hasNext()) {
            EmailMessage message = iterator.next();
            if (blacklistedDomains.contains(message.getSenderDomain())) {
                System.out.println("  Відфільтровано домен із чорного списку: "
                        + message.getSenderDomain() + " (" + message.getSubject() + ")");
                iterator.remove();
                removedByBlacklist++;
            } else if (message.getSpamScore() >= 0.8) {
                System.out.println("  Відфільтровано високий спам-рейтинг: "
                        + message.getSubject() + " (" + message.getSpamScore() + ")");
                iterator.remove();
                removedBySpam++;
            } else if (!seenIds.add(message.getId())) {
                System.out.println("  Відфільтровано дублікат листа: " + message.getId()
                        + " (" + message.getSubject() + ")");
                iterator.remove();
                removedAsDuplicate++;
            }
        }

        System.out.println("\nВідфільтровано за чорним списком доменів: " + removedByBlacklist);
        System.out.println("Відфільтровано за спам-рейтингом: " + removedBySpam);
        System.out.println("Відфільтровано як дублікати: " + removedAsDuplicate);
        System.out.println("Доставлено листів: " + inbox.size());
        System.out.println("Листи, що дійшли до скриньки: " + inbox);
    }
}

final class EmailMessage {
    private final String id;
    private final String senderDomain;
    private final String subject;
    private final double spamScore;

    EmailMessage(String id, String senderDomain, String subject, double spamScore) {
        this.id = id;
        this.senderDomain = senderDomain;
        this.subject = subject;
        this.spamScore = spamScore;
    }

    public String getId() {
        return id;
    }

    public String getSenderDomain() {
        return senderDomain;
    }

    public String getSubject() {
        return subject;
    }

    public double getSpamScore() {
        return spamScore;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EmailMessage other = (EmailMessage) obj;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + senderDomain + ": " + subject
                + " (спам: " + spamScore + ")";
    }
}
