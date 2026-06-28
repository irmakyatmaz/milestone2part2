import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    public void saveProfile(RiderProfile profile) {

        try {

            PrintWriter writer = new PrintWriter("profile.json");

            writer.println("{");
            writer.println("\"name\":\"" + profile.name + "\",");
            writer.println("\"passengerType\":\"" + profile.passengerType + "\",");
            writer.println("\"payment\":\"" + profile.payment + "\"");
            writer.println("}");

            writer.close();

            System.out.println("Profile saved.");

        } catch (Exception e) {

            System.out.println("Cannot save profile.");

        }

    }

    public void saveJourneys(ArrayList<Journey> journeys) {

        try {

            PrintWriter writer = new PrintWriter("journeys.csv");

            writer.println("id,dateTime,fromZone,toZone,timeBand,passengerType,zonesCrossed,baseFare,discountApplied,chargedFare,capApplied");

            for (int i = 0; i < journeys.size(); i++) {

                writer.println(journeys.get(i).makeCsvLine());

            }

            writer.close();

            System.out.println("Journeys saved.");

        } catch (Exception e) {

            System.out.println("Cannot save journeys.");

        }

    }

    public ArrayList<Journey> loadJourneys() {

        ArrayList<Journey> list = new ArrayList<Journey>();

        try {

            File file = new File("journeys.csv");

            Scanner reader = new Scanner(file);

            if (reader.hasNextLine()) {
                reader.nextLine();
            }

            while (reader.hasNextLine()) {

                String line = reader.nextLine();

                String[] data = line.split(",");

                Journey j = new Journey(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        Integer.parseInt(data[3]),
                        data[4],
                        data[5]
                );

                list.add(j);

            }

            reader.close();

            System.out.println("Journeys loaded.");

        } catch (Exception e) {

            System.out.println("Cannot load journeys.");

        }

        return list;

    }

}
