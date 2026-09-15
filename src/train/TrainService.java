package train;

import java.util.ArrayList;
import java.util.List;

public class TrainService {

    private List<Train> trains = new ArrayList<>();

    // Add a new train
    public void addTrain(Train train) {
        trains.add(train);
        System.out.println("Train added successfully.");
    }

    // Display all trains
    public void viewAllTrains() {
        if (trains.isEmpty()) {
            System.out.println("No trains available.");
            return;
        }

        for (Train train : trains) {
            System.out.println(train);
        }
    }

    // Search train by train number
    public Train searchTrain(String trainNumber) {
        for (Train train : trains) {
            if (train.getTrainNumber().equalsIgnoreCase(trainNumber)) {
                return train;
            }
        }

        return null;
    }

    // Update available seats
    public boolean updateSeats(String trainNumber, int newSeats) {
        Train train = searchTrain(trainNumber);

        if (train != null) {
            train.setAvailableSeats(newSeats);
            return true;
        }

        return false;
    }

    // Delete a train
    public boolean deleteTrain(String trainNumber) {
        Train train = searchTrain(trainNumber);

        if (train != null) {
            trains.remove(train);
            return true;
        }

        return false;
    }
}