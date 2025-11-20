package de.tum.cit.fop.exception;

public class NotEnoughPowerException extends RuntimeException {
    public NotEnoughPowerException( ) {
        super("Insufficient power to start the system.");
    }
}
