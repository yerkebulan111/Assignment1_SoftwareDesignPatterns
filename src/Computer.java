public class Computer {
    private String CPU;
    private int RAM;
    private String Storage;
    private String GPU;
    private String OS;
    private double screenSize;


    Computer(String CPU, int RAM, String Storage, String GPU, String OS, double screenSize) {
        setCPU(CPU);
        setRAM(RAM);
        setStorage(Storage);
        setGPU(GPU);
        setOS(OS);
        setScreenSize(screenSize);
    }

    public void setCPU(String CPU) {
        this.CPU = CPU;
    }

    public String getCPU() {
        return CPU;
    }

    public void setRAM(int RAM) {
        this.RAM = RAM;
    }

    public int getRAM() {
        return RAM;
    }

    public void setStorage(String Storage) {
        this.Storage = Storage;
    }

    public String getStorage() {
        return Storage;
    }

    public void setGPU(String GPU) {
        this.GPU = GPU;
    }

    public String getGPU() {
        return GPU;
    }

    public void setOS(String OS) {
        this.OS = OS;
    }

    public String getOS() {
        return OS;
    }

    public void setScreenSize(double screenSize) {
        this.screenSize = screenSize;
    }

    public double getScreenSize() {
        return screenSize;
    }

    @Override
    public String toString() {
        return "Computer{CPU=" + CPU + ", RAM=" + RAM + ", Storage=" + Storage + ", GPU=" + GPU + ", OS=" + OS + ", screenSize=" + screenSize + "\"}";
    }
}
