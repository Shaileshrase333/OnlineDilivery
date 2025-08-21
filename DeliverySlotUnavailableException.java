package ExceptionHandling16July.OnlineDilivery;

public class DeliverySlotUnavailableException extends Exception{
    DeliverySlotUnavailableException(String msg) {
        super(msg);
    }
}
