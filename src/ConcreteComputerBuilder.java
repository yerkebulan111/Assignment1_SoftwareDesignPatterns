public class ConcreteComputerBuilder implements ComputerBuilder {
    private String CPU;
    private int RAM;
    private String Storage;
    private String GPU;
    private String OS;
    private double screenSize;


    public ComputerBuilder setCPU(String CPU) {
        this.CPU = CPU;
        return this;
    }

    public ComputerBuilder setRAM(int RAM) {
        this.RAM = RAM;
        return this;
    }

    public ComputerBuilder setStorage(String Storage) {
        this.Storage = Storage;
        return this;
    }

    public ComputerBuilder setGPU(String GPU) {
        this.GPU = GPU;
        return this;
    }

    public ComputerBuilder setOS(String OS) {
        this.OS = OS;
        return this;
    }

    public ComputerBuilder setScreenSize(double screenSize) {
        this.screenSize = screenSize;
        return this;
    }

    public Computer buildComputer() {
        return new Computer(CPU, RAM, Storage, GPU, OS, screenSize);
    }
}
