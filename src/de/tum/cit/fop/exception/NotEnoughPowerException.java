package de.tum.cit.fop.exception;

public class NotEnoughPowerException extends BootFailedException {
    public NotEnoughPowerException(String message) {
        super(message);
    }

    public NotEnoughPowerException( ) {
        super("Insufficient power to start the system.");
    }
}
