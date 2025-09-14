public class Main {
    public static void main(String[] args) {

        ComputerDirector director = new ComputerDirector();

        ComputerBuilder computerBuilder1 = new ConcreteComputerBuilder();
        Computer computer1 = director.buildGamingPC(computerBuilder1);

        ComputerBuilder computerBuilder2 = new ConcreteComputerBuilder();
        Computer computer2 = director.buildOfficePC(computerBuilder2);

        Computer computer3 = new ConcreteComputerBuilder()
                .setCPU("Intel Core i7")
                .setRAM(16)
                .setStorage("512 GB SSD")
                .setGPU("NVIDIA RTX 4050")
                .setScreenSize(15.6)
                .buildComputer();


        System.out.println(computer1);
        System.out.println(computer2);
        System.out.println(computer3);


    }
}
