public class Main {
    public static void main(String[] args) {

        ComputerDirector director = new ComputerDirector();

        ComputerBuilder computerBuilder1 = new ConcreteComputerBuilder();
        Computer computer1 = director.buildGamingPC(computerBuilder1);

        ComputerBuilder computerBuilder2 = new ConcreteComputerBuilder();
        Computer computer2 = director.buildOfficePC(computerBuilder2)

        System.out.println(computer1);
        System.out.println(computer2);


    }
}
