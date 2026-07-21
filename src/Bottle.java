public class Bottle {
    private double amt;
    final double capacity;
    public Bottle(double capacity) {
        this.capacity = capacity;
        this.amt = capacity;
    }
    public double updateAmount(double removal) {
        double threshold = amt * 0.25;

        if (this.amt - removal < threshold) {
            amt = capacity;
        }
        else {
            amt -= removal;
        }
        return amt;
    }
}
