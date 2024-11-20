package de.tum.cit.fop;

import de.tum.cit.fop.component.*;

/**
 * @param motherboard Represents the MotherBoard component.
 * @param cpu         Represents the CPU component.
 * @param gpu         Represents the GPU component.
 * @param psu         Represents the PSU component.
 * @param ram         Represents the RAM component.
 */
public record PC(Motherboard motherboard, CPU cpu, GPU gpu, PSU psu, RAM ram) {
    public PC {
        // TODO 2.2: Implement compact constructor

    }

    public double calculateTotalPrice() {
        // TODO 2.3: Implement the method
        return -1;
    }

    private boolean isPSUCompatibleWithGPU() {
        // TODO 2.4: Implement the method
        return false;
    }

    private boolean isRAMCompatibleWithMotherboard() {
        // TODO 2.5: Implement the method
        return false;
    }

    private boolean isGPUCompatibleWithMotherboard() {
        // TODO 2.6: Implement the method
        return false;
    }

    private boolean isCPUCompatibleWithMotherboard() {
        // TODO 2.7: Implement the method
        return false;
    }

    private boolean isEnoughPower() {
        // TODO 2.8: Implement the method
        return false;
    }

    private String boot() {
        // TODO 2.9: Implement the method and make sure to throw exceptions according to validity checks.
        return null;
    }

    public void start() {
        // TODO 2.10: Implement the method and make sure to handle the exceptions properly.
    }

    public static void main(String[] args) {
        // Use for testing.
    }
}
