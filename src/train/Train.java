package train;

public class Train {

    private int trainId;
    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int availableSeats;

    public Train(int trainId, String trainNumber, String trainName,
                 String source, String destination,
                 String departureTime, String arrivalTime,
                 int availableSeats) {

        this.trainId = trainId;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.availableSeats = availableSeats;
    }

    public int getTrainId() {
        return trainId;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    @Override
    public String toString() {
        return "Train ID: " + trainId +
                ", Train Number: " + trainNumber +
                ", Train Name: " + trainName +
                ", From: " + source +
                ", To: " + destination +
                ", Departure: " + departureTime +
                ", Arrival: " + arrivalTime +
                ", Available Seats: " + availableSeats;
    }
}
