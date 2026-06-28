public class FareConfig {

    double adultCap = 12;
    double studentCap = 8;
    double childCap = 5;
    double seniorCap = 6;

    double adultDiscount = 0;
    double studentDiscount = 0.30;
    double childDiscount = 0.50;
    double seniorDiscount = 0.40;

    public double getBaseFare(int zones, String timeBand) {

        double fare = 2;

        if (timeBand.equalsIgnoreCase("peak")) {
            fare = fare + 1;
        }

        fare = fare + zones;

        return fare;
    }

    public double getDiscount(String passengerType) {

        if (passengerType.equalsIgnoreCase("student")) {
            return studentDiscount;
        }

        if (passengerType.equalsIgnoreCase("child")) {
            return childDiscount;
        }

        if (passengerType.equalsIgnoreCase("senior")) {
            return seniorDiscount;
        }

        return adultDiscount;
    }

    public double getCap(String passengerType) {

        if (passengerType.equalsIgnoreCase("student")) {
            return studentCap;
        }

        if (passengerType.equalsIgnoreCase("child")) {
            return childCap;
        }

        if (passengerType.equalsIgnoreCase("senior")) {
            return seniorCap;
        }

        return adultCap;
    }

    public void showConfig() {

        System.out.println();
        System.out.println("CONFIG");
        System.out.println("Adult cap: " + adultCap);
        System.out.println("Student cap: " + studentCap);
        System.out.println("Child cap: " + childCap);
        System.out.println("Senior cap: " + seniorCap);
        System.out.println("Student discount: " + studentDiscount);
        System.out.println("Child discount: " + childDiscount);
        System.out.println("Senior discount: " + seniorDiscount);
    }
}
