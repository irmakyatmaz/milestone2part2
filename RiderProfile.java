public class RiderProfile {

    String name;
    String passengerType;
    String payment;

    public RiderProfile(String name, String passengerType, String payment) {

        this.name = name;
        this.passengerType = passengerType;
        this.payment = payment;
    }

    public void showProfile() {

        System.out.println();
        System.out.println("RIDER PROFILE");
        System.out.println("Name: " + name);
        System.out.println("Passenger type: " + passengerType);
        System.out.println("Payment: " + payment);
    }
}
