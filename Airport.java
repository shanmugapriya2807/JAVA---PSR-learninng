
class Passenger {
    String name;
    int weight;
    String travelClass;

    Passenger(String name) {
        this.name = name;
        weight = 15;
        travelClass = "Economy";
    }

    Passenger(String name, int weight) {
        this.name = name;
        this.weight = weight;
        travelClass = "Economy";
    }

    Passenger(String name, int weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
    }

    void calculateFee() {
        int freeWeight;
        int rate;

        if (travelClass.equalsIgnoreCase("Economy")) {
            freeWeight = 15;
            rate = 200;
        } else {
            freeWeight = 25;
            rate = 100;
        }

        int extra = weight - freeWeight;

        if (extra > 0) {
            System.out.println(name + ": " + (extra * rate));
        } else {
            System.out.println(name + ": 0");
        }
    }
} // Passenger class close

public class Airport {

    public static void main(String[] args) {

        Passenger p1 = new Passenger("HEMA");
        Passenger p2 = new Passenger("PRIYA", 20);
        Passenger p3 = new Passenger("DHEEKSHA", 30, "Business");

        p1.calculateFee();
        p2.calculateFee();
        p3.calculateFee();
    }
} // Airport class close
