
class Subscription {
    String name;
    int days;
    int rate;
    String plan;

    Subscription(String name) {
        this.name = name;
        days = 7;
        rate = 100;
        plan = "Basic";
    }

    Subscription(String name, int days) {
        this.name = name;
        this.days = days;
        rate = 90;
        plan = "Basic";
    }

    Subscription(String name, int days, String plan) {
        this.name = name;
        this.days = days;
        this.plan = plan;

        if (plan.equalsIgnoreCase("Basic")) {
            rate = 80;
        } else {
            rate = 120;
        }
    }

    double calculateAmount() {
        double amount = days * rate;

        if (days > 15) {
            amount = amount - (amount * 10 / 100);
        }

        return amount;
    }
} // Subscription class close

public class SmartFood {
    public static void main(String[] args) {

        Subscription s1 = new Subscription("Hema");
        Subscription s2 = new Subscription("Priya", 10);
        Subscription s3 = new Subscription("Dheeksha", 20, "Premium");

        double a1 = s1.calculateAmount();
        double a2 = s2.calculateAmount();
        double a3 = s3.calculateAmount();

        System.out.println("Hema: " + a1);
        System.out.println("Priya: " + a2);
        System.out.println("Dheeksha: " + a3);

        if (a1 > a2 && a1 > a3) {
            System.out.println("Highest Payer: Hema");
        } else if (a2 > a3) {
            System.out.println("Highest Payer: Priya");
        } else {
            System.out.println("Highest Payer: Dheeksha");
        }
    }
}
