/**
 * Interface for entities that can be tracked.
 */
public interface Trackable {
    String trackStatus();
    void updateLocation(String newLocation);
    String getCurrentLocation();
}
