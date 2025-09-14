public interface ComputerBuilder {
    ComputerBuilder setCPU(String CPU);
    ComputerBuilder setRAM(int RAM);
    ComputerBuilder setStorage(String Storage);
    ComputerBuilder setGPU(String GPU);
    ComputerBuilder setOS(String OS);
    ComputerBuilder setScreenSize(double ScreenSize);
    Computer buildComputer();
}
