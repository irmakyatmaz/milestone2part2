public class Journey {

    int id;
    String dateTime;
    int fromZone;
    int toZone;
    String timeBand;
    String passengerType;

    int zonesCrossed;
    double baseFare;
    double discountApplied;
    double chargedFare;
    boolean capApplied;

    public Journey(int id, String dateTime, int fromZone, int toZone, String timeBand, String passengerType) {

        this.id = id;
        this.dateTime = dateTime;
        this.fromZone = fromZone;
        this.toZone = toZone;
        this.timeBand = timeBand;
        this.passengerType = passengerType;
    }


    public void showJourney() {

        System.out.println();
        System.out.println("Journey ID: " + id);
        System.out.println("Date/time: " + dateTime);
        System.out.println("From zone: " + fromZone);
        System.out.println("To zone: " + toZone);
        System.out.println("Time band: " + timeBand);
        System.out.println("Passenger type: " + passengerType);
        System.out.println("Zones crossed: " + zonesCrossed);
        System.out.println("Base fare: " + baseFare);
        System.out.println("Discount applied: " + discountApplied);
        System.out.println("Charged fare: " + chargedFare);
        System.out.println("Cap applied: " + capApplied);
    }

    public String makeCsvLine() {

        return id + "," + dateTime + "," + fromZone + "," + toZone + "," + timeBand + "," +
                passengerType + "," + zonesCrossed + "," + baseFare + "," + discountApplied + "," +
                chargedFare + "," + capApplied;
    }
}