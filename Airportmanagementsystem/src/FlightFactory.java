import java.time.LocalDateTime;

/**
 * Factory class for creating Flight objects dynamically.
 * Demonstrates: Factory Pattern, Polymorphism
 */
public class FlightFactory {

    /**
     * Creates a Flight object based on the specified type.
     *
     * @param type             DOMESTIC / INTERNATIONAL / CARGO / CHARTER / EMERGENCY
     * @param flightId         Validated flight ID
     * @param airlineName      Airline name
     * @param departureLocation Departure city/airport
     * @param destination      Destination city/airport
     * @param departureTime    Departure date/time
     * @param arrivalTime      Arrival date/time
     * @param capacity         Seat/cargo capacity
     * @param extraParam       Type-specific extra parameter (region, visa, weight, client, level)
     * @return A Flight subclass instance
     */
    public static Flight createFlight(String type, String flightId, String airlineName,
                                      String departureLocation, String destination,
                                      LocalDateTime departureTime, LocalDateTime arrivalTime,
                                      int capacity, String extraParam) {

        return switch (type.toUpperCase()) {
            case "DOMESTIC" ->
                new DomesticFlight(flightId, airlineName, departureLocation, destination,
                                   departureTime, arrivalTime, capacity, extraParam);

            case "INTERNATIONAL" ->
                new InternationalFlight(flightId, airlineName, departureLocation, destination,
                                        departureTime, arrivalTime, capacity,
                                        true, extraParam.isEmpty() ? "NONE" : extraParam);

            case "CARGO" -> {
                double weightLimit = 0;
                try { weightLimit = Double.parseDouble(extraParam); } catch (Exception ignored) {}
                yield new CargoFlight(flightId, airlineName, departureLocation, destination,
                                      departureTime, arrivalTime, capacity, weightLimit);
            }

            case "CHARTER" ->
                new CharterFlight(flightId, airlineName, departureLocation, destination,
                                  departureTime, arrivalTime, capacity, extraParam);

            case "EMERGENCY" -> {
                int level = 1;
                try { level = Integer.parseInt(extraParam); } catch (Exception ignored) {}
                yield new EmergencyFlight(flightId, airlineName, departureLocation, destination,
                                          departureTime, arrivalTime, capacity, level);
            }

            default ->
                new Flight(flightId, airlineName, departureLocation, destination,
                           departureTime, arrivalTime, capacity);
        };
    }
}
