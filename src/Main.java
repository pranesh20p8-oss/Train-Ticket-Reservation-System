import train.Train;
import train.TrainService;

public class Main {

    public static void main(String[] args) {

        TrainService service = new TrainService();

        Train train1 = new Train(
                1,
                "12601",
                "Chennai Express",
                "Chennai",
                "Mumbai",
                "06:00",
                "20:00",
                100
        );

        // Add train
        service.addTrain(train1);

        // View all trains
        System.out.println("\n--- All Trains ---");
        service.viewAllTrains();

        // Search train
        System.out.println("\n--- Search Train ---");
        Train found = service.searchTrain("12601");

        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Train not found.");
        }

        // Update seats
        System.out.println("\n--- Update Seats ---");
        if (service.updateSeats("12601", 80)) {
            System.out.println("Seats updated successfully.");
        }

        service.viewAllTrains();

        // Delete train
        System.out.println("\n--- Delete Train ---");
        if (service.deleteTrain("12601")) {
            System.out.println("Train deleted successfully.");
        }

        service.viewAllTrains();
    }
}