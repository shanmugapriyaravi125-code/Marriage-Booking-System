package exception;

public class ApplicantNotFoundException extends Exception {
    public ApplicantNotFoundException() {
    }

    public ApplicantNotFoundException(String message) {
        super(message);
        System.out.println(message);
    }
}
