package cartservice.cartservice.Exception_Handler;



public class CustomException extends RuntimeException{
    private final int status;
    // Constructor with status and message
    public CustomException(int status, String message) {
        super(message);  // RuntimeException message
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

}
