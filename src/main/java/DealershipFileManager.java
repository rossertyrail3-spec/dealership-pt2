import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DealershipFileManager {
    private String fileName = "inventory.csv";

    public Dealership getDealership() throws FileNotFoundException {
        Dealership dealership = null;

        try {
            Scanner fileScanner = new Scanner(new File(fileName));

            String firstLine = fileScanner.nextLine();
            String[] dealershipinfo = firstLine.split("\\|");

            dealership = new Dealership(dealershipinfo[0], dealershipinfo[1], dealershipinfo[2]);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] vehicleInfo = line.split("\\|");

                int vin = Integer.parseInt(vehicleInfo[0]);
                int year = Integer.parseInt(vehicleInfo[1]);
                String make = vehicleInfo[2];
                String model = vehicleInfo[3];
                String vehicleType = vehicleInfo[4];
                String color = vehicleInfo[5];
                int odometer = Integer.parseInt(vehicleInfo[6]);
                double price = Double.parseDouble(vehicleInfo[7]);

                Vehicle vehicle = new Vehicle(vin, year, make, model, vehicleType, color, odometer, price);
                dealership.addVehicle(vehicle);
            }

            fileScanner.close();


        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }

        return dealership;
    }


}
