import java.time.LocalDateTime;

/**
 * Cargo flight subclass.
 */
public class CargoFlight extends Flight {

    private double cargoWeightLimit; // in kg

    public CargoFlight() {
        super();
        this.cargoWeightLimit = 0.0;
    }

    public CargoFlight(String flightId, String airlineName, String departureLocation,
                       String destination, LocalDateTime departureTime,
                       LocalDateTime arrivalTime, int capacity, double cargoWeightLimit) {
        super(flightId, airlineName, departureLocation, destination,
              departureTime, arrivalTime, capacity);
        this.cargoWeightLimit = cargoWeightLimit;
    }

    public double getCargoWeightLimit()              { return cargoWeightLimit; }
    public void setCargoWeightLimit(double limit)    { this.cargoWeightLimit = limit; }

    @Override
    public String getFlightType() {
        return "Cargo Flight [Max Cargo: " + cargoWeightLimit + " kg]";
    }

    @Override
    public String calculateFlightDuration() {
        return "Cargo | " + super.calculateFlightDuration();
    }

    @Override
    public String toString() {
        return "CargoFlight{cargoWeightLimit=" + cargoWeightLimit + " kg, " + super.toString() + "}";
    }
}
