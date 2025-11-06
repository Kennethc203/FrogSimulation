public class FrogSimulation {
    private int goalDistance;
    private int maxHops;

    public FrogSimulation(int dist, int numHops){
        goalDistance = dist;
        maxHops = numHops;
    }

    private int hopDistance(){
        return (int) ((Math.random() * 101) - 50);
    }

    public boolean simulate(){
        int hops = 0;
        int dist = 0;
        while (hops <= maxHops){
            dist += hopDistance();
            if (dist >= goalDistance) return true;
            if (dist < 0) return false;
        }
        return false;
    }

    public double runSimulations(int num){
        int success = 0;
        for (int i = 0; i < num; i++){
            if (simulate()) success += 1;
        }
        return ((double) success) / num;
    }
}
