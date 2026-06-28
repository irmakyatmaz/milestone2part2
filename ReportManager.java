import java.io.PrintWriter;
import java.util.ArrayList;

public class ReportManager {

    public void showReport(ArrayList<Journey> journeys) {

        double total = 0;
        int peak = 0;
        int offPeak = 0;

        for (int i = 0; i < journeys.size(); i++) {

            Journey j = journeys.get(i);

            total = total + j.chargedFare;

            if (j.timeBand.equalsIgnoreCase("peak")) {
                peak++;
            } else {
                offPeak++;
            }
        }

        System.out.println();
        System.out.println("END OF DAY REPORT");
        System.out.println("Journeys: " + journeys.size());
        System.out.println("Total cost: " + total);

        if (journeys.size() > 0) {
            System.out.println("Average cost: " + total / journeys.size());
        } else {
            System.out.println("Average cost: 0");
        }

        System.out.println("Peak journeys: " + peak);
        System.out.println("Off peak journeys: " + offPeak);
    }

    public void saveReport(ArrayList<Journey> journeys, RiderProfile profile) {

        try {

            PrintWriter writer = new PrintWriter("summary.txt");

            double total = 0;

            writer.println("END OF DAY REPORT");
            writer.println();

            if (profile != null) {
                writer.println("Name: " + profile.name);
                writer.println("Passenger type: " + profile.passengerType);
                writer.println("Payment: " + profile.payment);
                writer.println();
            }

            for (int i = 0; i < journeys.size(); i++) {
                total = total + journeys.get(i).chargedFare;
                writer.println(journeys.get(i).makeCsvLine());
            }

            writer.println();
            writer.println("Journeys: " + journeys.size());
            writer.println("Total cost: " + total);

            if (journeys.size() > 0) {
                writer.println("Average cost: " + total / journeys.size());
            } else {
                writer.println("Average cost: 0");
            }

            writer.close();

            System.out.println("Report saved.");

        } catch (Exception e) {

            System.out.println("Cannot save report.");

        }
    }
}

