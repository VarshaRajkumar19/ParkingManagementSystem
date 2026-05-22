package exception;

public class ParkingSlotNotAvailableException extends Exception{
    private String message;

    public ParkingSlotNotAvailableException() {
    }

    public ParkingSlotNotAvailableException(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public String toString() {
        return "ParkingSlotNotAvailableException:"+message;
    }
}
