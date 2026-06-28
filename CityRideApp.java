import java.util.ArrayList;
import java.util.Scanner;

public class CityRideApp {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Journey> journeys = new ArrayList<Journey>();

    static RiderProfile profile = null;
    static FareConfig config = new FareConfig();
    static FileManager files = new FileManager();
    static ReportManager reports = new ReportManager();

    static int nextId = 1;

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 3) {

            System.out.println();
            System.out.println("CITYRIDE LITE");
            System.out.println("1. Rider");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                riderMenu();
            }

            if (choice == 2) {
                adminMenu();
            }

            if (choice == 3) {
                System.out.print("Save before exit? yes/no: ");
                String answer = input.nextLine();

                if (answer.equalsIgnoreCase("yes")) {
                    if (profile != null) {
                        files.saveProfile(profile);
                    }

                    files.saveJourneys(journeys);
                    reports.saveReport(journeys, profile);
                }

                System.out.println("Program closed.");
            }
        }
    }

    public static void riderMenu() {

        int choice = 0;

        while (choice != 10) {

            System.out.println();
            System.out.println("RIDER MENU");
            System.out.println("1. Create profile");
            System.out.println("2. View profile");
            System.out.println("3. Add journey");
            System.out.println("4. View journeys");
            System.out.println("5. Edit journey");
            System.out.println("6. Delete journey");
            System.out.println("7. Save profile");
            System.out.println("8. Save journeys CSV");
            System.out.println("9. Show report");
            System.out.println("10. Back");
            System.out.print("Choose: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                createProfile();
            }

            if (choice == 2) {
                viewProfile();
            }

            if (choice == 3) {
                addJourney();
            }

            if (choice == 4) {
                viewJourneys();
            }

            if (choice == 5) {
                editJourney();
            }

            if (choice == 6) {
                deleteJourney();
            }

            if (choice == 7) {
                if (profile == null) {
                    System.out.println("No profile to save.");
                } else {
                    files.saveProfile(profile);
                }
            }

            if (choice == 8) {
                files.saveJourneys(journeys);
            }

            if (choice == 9) {
                reports.showReport(journeys);
            }
        }
    }

    public static void adminMenu() {

        System.out.print("Enter admin password: ");
        String password = input.nextLine();

        if (!password.equals("admin123")) {
            System.out.println("Wrong password.");
            return;
        }

        int choice = 0;

        while (choice != 6) {

            System.out.println();
            System.out.println("ADMIN MENU");
            System.out.println("1. View config");
            System.out.println("2. Change adult cap");
            System.out.println("3. Change student cap");
            System.out.println("4. Change child cap");
            System.out.println("5. Change senior cap");
            System.out.println("6. Back");
            System.out.print("Choose: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                config.showConfig();
            }

            if (choice == 2) {
                System.out.print("New adult cap: ");
                config.adultCap = input.nextDouble();
                input.nextLine();
                calculateAgain();
            }

            if (choice == 3) {
                System.out.print("New student cap: ");
                config.studentCap = input.nextDouble();
                input.nextLine();
                calculateAgain();
            }

            if (choice == 4) {
                System.out.print("New child cap: ");
                config.childCap = input.nextDouble();
                input.nextLine();
                calculateAgain();
            }

            if (choice == 5) {
                System.out.print("New senior cap: ");
                config.seniorCap = input.nextDouble();
                input.nextLine();
                calculateAgain();
            }
        }
    }

    public static void createProfile() {

        System.out.print("Name: ");
        String name = input.nextLine();

        System.out.print("Passenger type adult/student/child/senior: ");
        String type = input.nextLine();

        System.out.print("Payment card/cash/mobile: ");
        String payment = input.nextLine();

        profile = new RiderProfile(name, type, payment);

        System.out.println("Profile created.");
    }

    public static void viewProfile() {

        if (profile == null) {
            System.out.println("No profile.");
        } else {
            profile.showProfile();
        }
    }

    public static void addJourney() {

        if (profile == null) {
            System.out.println("Create profile first.");
            return;
        }

        System.out.print("Date and time example 2026-06-28 09:30: ");
        String dateTime = input.nextLine();

        System.out.print("From zone: ");
        int fromZone = input.nextInt();
        input.nextLine();

        System.out.print("To zone: ");
        int toZone = input.nextInt();
        input.nextLine();

        System.out.print("Time band peak/offpeak: ");
        String timeBand = input.nextLine();

        Journey j = new Journey(nextId, dateTime, fromZone, toZone, timeBand, profile.passengerType);

        journeys.add(j);
        nextId++;

        calculateAgain();

        System.out.println("Journey added.");
    }

    public static void viewJourneys() {

        if (journeys.size() == 0) {
            System.out.println("No journeys.");
        }

        for (int i = 0; i < journeys.size(); i++) {
            journeys.get(i).showJourney();
        }
    }

    public static void editJourney() {

        System.out.print("Enter journey ID: ");
        int id = input.nextInt();
        input.nextLine();

        for (int i = 0; i < journeys.size(); i++) {

            Journey j = journeys.get(i);

            if (j.id == id) {

                System.out.print("New date and time: ");
                j.dateTime = input.nextLine();

                System.out.print("New from zone: ");
                j.fromZone = input.nextInt();
                input.nextLine();

                System.out.print("New to zone: ");
                j.toZone = input.nextInt();
                input.nextLine();

                System.out.print("New time band peak/offpeak: ");
                j.timeBand = input.nextLine();

                calculateAgain();

                System.out.println("Journey changed.");
                return;
            }
        }

        System.out.println("Journey ID not found.");
    }

    public static void deleteJourney() {

        System.out.print("Enter journey ID: ");
        int id = input.nextInt();
        input.nextLine();

        for (int i = 0; i < journeys.size(); i++) {

            if (journeys.get(i).id == id) {
                journeys.remove(i);
                calculateAgain();
                System.out.println("Journey deleted.");
                return;
            }
        }

        System.out.println("Journey ID not found.");
    }

    public static void calculateAgain() {

        double total = 0;

        for (int i = 0; i < journeys.size(); i++) {

            Journey j = journeys.get(i);

            int zones;

            if (j.fromZone > j.toZone) {
                zones = j.fromZone - j.toZone + 1;
            } else {
                zones = j.toZone - j.fromZone + 1;
            }

            double base = config.getBaseFare(zones, j.timeBand);
            double discount = config.getDiscount(j.passengerType);
            double discountMoney = base * discount;
            double price = base - discountMoney;
            double cap = config.getCap(j.passengerType);

            j.zonesCrossed = zones;
            j.baseFare = base;
            j.discountApplied = discountMoney;

            if (total + price > cap) {
                j.chargedFare = cap - total;
                j.capApplied = true;

                if (j.chargedFare < 0) {
                    j.chargedFare = 0;
                }
            } else {
                j.chargedFare = price;
                j.capApplied = false;
            }

            total = total + j.chargedFare;
        }
    }
}


