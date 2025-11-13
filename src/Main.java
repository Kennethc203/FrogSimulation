public class Main {
    public static void main(String[] args){
        FrogSimulation froggy = new FrogSimulation(1000, 50);
        System.out.println(froggy.simulate());
        System.out.println(froggy.runSimulations(200));
        froggy = new FrogSimulation(24, 5);
        for (int i = 0; i < 5; i++){
            System.out.println(froggy.simulate());
        }
        froggy = new FrogSimulation(1000, 50);
        System.out.println(froggy.runSimulations(1000));
    }
}
