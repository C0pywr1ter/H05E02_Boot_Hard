package de.tum.cit.fop;

import de.tum.cit.fop.component.*;
import de.tum.cit.fop.exception.*;

/**
 * @param motherboard Represents the MotherBoard component.
 * @param cpu         Represents the CPU component.
 * @param gpu         Represents the GPU component.
 * @param psu         Represents the PSU component.
 * @param ram         Represents the RAM component.
 */
public record PC(Motherboard motherboard, CPU cpu, GPU gpu, PSU psu, RAM ram) {
    public PC {
       if(cpu == null){
           throw new MissingCPUException();
       }
        if(gpu == null){
            throw new MissingGPUException();
        }
        if(ram == null){
            throw new MissingRAMException();
        }
    }

    public double calculateTotalPrice() {

        return ram.price() + gpu.price() + cpu().price() + motherboard.price() + psu.price();
    }

    private boolean isPSUCompatibleWithGPU() {
        if(psu.connectorTypes().contains(gpu.connectorType())){
            return true;
        }
        return false;
    }

    private boolean isRAMCompatibleWithMotherboard() {
        if(motherboard.supportedRAMTechnology().equals(ram.technology())){
            return true;
        }
        return false;
    }

    private boolean isGPUCompatibleWithMotherboard() {
        if(motherboard.supportedGPUInterface().equals(gpu.requiredMotherboardInterface()))return true;
        return false;
    }

    private boolean isCPUCompatibleWithMotherboard() {
        if(motherboard.supportedCPUSocket().equals(cpu.socket()))return true;
        return false;
    }

    private boolean isEnoughPower() {
        if(cpu.powerConsumption() + gpu().powerConsumption() + ram().powerConsumption() + motherboard.powerConsumption()
                <= psu().wattage())return true;
        return false;
    }

    private String boot() {
        if(!isEnoughPower()){
            throw new NotEnoughPowerException();
        }
        if(!isPSUCompatibleWithGPU()){
            System.out.println("Connector type not found, the supported PSU connector types are: "
                    + psu.connectorTypes() + "\nBut GPU connector type is: " + gpu.connectorType());
            throw new MissingConnectorException();
        }
        if(!isRAMCompatibleWithMotherboard()){
            System.out.println("Detected incompatible devices, the supported RAM technology is: "
                    + motherboard.supportedRAMTechnology() + "\nBut actual is: " + ram.technology());
            throw new UnsupportedDeviceException();
        }
        if(!isGPUCompatibleWithMotherboard()){
            System.out.println("Detected incompatible devices, the supported GPU interface is: "
                    + motherboard.supportedGPUInterface() + "\nBut actual is: " + gpu.requiredMotherboardInterface());
            throw new UnsupportedDeviceException();
        }
        if(!isCPUCompatibleWithMotherboard()){
            System.out.println("Detected incompatible devices, the supported CPU socket is: "
                    + motherboard.supportedCPUSocket() + "\nBut actual is: " + cpu.socket());
            throw new UnsupportedDeviceException();
        }
        return "SUCCESS";
    }

    public void start() {
        try{
            boot();
        }
        catch (BootFailedException e){
            System.out.println("Boot status: bootString");
            System.out.println("Could not start the computer, because " + e.getClass() + "was thrown.");
            System.out.println("Failure reason: " + e.getMessage());
        }
        System.out.println("Boot status: bootString");
        System.out.println("The computer started successfully.");
    }

    public static void main(String[] args) {
        // Use for testing.
    }
}
