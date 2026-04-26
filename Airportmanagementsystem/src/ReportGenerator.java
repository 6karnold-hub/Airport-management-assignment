import java.util.List;

/**
 * Generates various reports for the airport system.
 */
public class ReportGenerator {

    /** Generate a daily flights report */
    public String generateDailyFlightsReport(List<Flight> flights) {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════╗\n");
        sb.append("║        DAILY FLIGHTS REPORT          ║\n");
        sb.append("╠══════════════════════════════════════╣\n");
        if (flights == null || flights.isEmpty()) {
            sb.append("║  No flights scheduled today.         ║\n");
        } else {
            for (Flight f : flights) {
                sb.append(String.format("║ %-38s║\n", f.getFlightId() + " | " + f.getDepartureLocation() + " → " + f.getDestination()));
                sb.append(String.format("║   Type: %-31s║\n", f.getFlightType()));
                sb.append(String.format("║   Departs: %-29s║\n", f.getDepartureTime()));
                sb.append(String.format("║   Seats: %d/%d available%-18s║\n",
                        f.getAvailableSeats(), f.getCapacity(), ""));
                sb.append("║──────────────────────────────────────║\n");
            }
        }
        sb.append("╚══════════════════════════════════════╝");
        return sb.toString();
    }

    /** Generate a passenger statistics report */
    public String generatePassengerStatisticsReport(List<Passenger> passengers) {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════╗\n");
        sb.append("║     PASSENGER STATISTICS REPORT      ║\n");
        sb.append("╠══════════════════════════════════════╣\n");
        sb.append(String.format("║ Total Passengers: %-20d║\n",
                passengers == null ? 0 : passengers.size()));
        if (passengers != null) {
            for (Passenger p : passengers) {
                sb.append(String.format("║  - %-35s║\n", p.getFullName() + " (" + p.getNationality() + ")"));
            }
        }
        sb.append("╚══════════════════════════════════════╝");
        return sb.toString();
    }

    /** Generate a revenue report from a list of payments */
    public String generateRevenueReport(List<Payment> payments) {
        double total = 0;
        int completed = 0;
        if (payments != null) {
            for (Payment p : payments) {
                if ("COMPLETED".equalsIgnoreCase(p.getPaymentStatus())) {
                    total += p.getAmount();
                    completed++;
                }
            }
        }
        return "╔══════════════════════════════════════╗\n" +
               "║          REVENUE REPORT              ║\n" +
               "╠══════════════════════════════════════╣\n" +
               String.format("║ Completed Payments : %-17d║\n", completed) +
               String.format("║ Total Revenue      : $%-16.2f║\n", total) +
               "╚══════════════════════════════════════╝";
    }

    /** Generate a delays report */
    public String generateDelaysReport(List<Flight> delayedFlights) {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════╗\n");
        sb.append("║           DELAYS REPORT              ║\n");
        sb.append("╠══════════════════════════════════════╣\n");
        if (delayedFlights == null || delayedFlights.isEmpty()) {
            sb.append("║  No delays reported.                 ║\n");
        } else {
            for (Flight f : delayedFlights) {
                sb.append(String.format("║ DELAYED: %-29s║\n", f.getFlightId()));
            }
        }
        sb.append("╚══════════════════════════════════════╝");
        return sb.toString();
    }
}
