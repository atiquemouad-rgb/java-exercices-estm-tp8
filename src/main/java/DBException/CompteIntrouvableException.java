package DBException;

public class CompteIntrouvableException extends OperationRefuseeException {
    public CompteIntrouvableException(String message) {
        super(message);
    }
}
