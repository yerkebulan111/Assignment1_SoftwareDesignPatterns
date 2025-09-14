public class ComputerDirector {

    public Computer buildGamingPC(ComputerBuilder builder) {
        builder.setCPU("Intel Core i9")
                .setRAM(32)
                .setStorage("1 TB SSD")
                .setGPU("NVIDIA RTX 4090")
                .setOS("Windows 11")
                .setScreenSize(27);
        return builder.buildComputer();
    }

    public Computer buildOfficePC(ComputerBuilder builder) {
        builder.setCPU("Intel Core i5")
                .setRAM(8)
                .setStorage("512 GB SSD")
                .setGPU("Integrated Graphics")
                .setOS("Windows 11")
                .setScreenSize(21);
        return builder.buildComputer();
    }


}
