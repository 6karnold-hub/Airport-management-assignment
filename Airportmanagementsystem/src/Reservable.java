/**
 * Interface for entities that support reservations.
 */
public interface Reservable {
    Reservation createReservation(Passenger passenger, Flight flight);
    boolean cancelReservation(String reservationId);
    boolean modifyReservation(String reservationId, String field, String newValue);
}
