package de.tum.cit.fop.exception;

public class MissingCPUException extends BootFailedException {
    public MissingCPUException() {
        super("Could not identify the CPU.");
    }
}
