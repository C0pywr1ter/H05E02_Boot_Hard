package de.tum.cit.fop.exception;

public class MissingGPUException extends BootFailedException {
    public MissingGPUException( ) {
        super("Could not identify the GPU.");
    }
}
