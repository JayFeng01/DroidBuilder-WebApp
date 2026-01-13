package jay.COMPONENTS;

public class Specification {
    private double length;
    private double width;
    private double weight;
    private double cost;
    
    public Specification(double length, double width, double weight, double cost) {
        this.length = length;
        this.width = width;
        this.weight = weight;
        this.cost = cost;
    }
    
    public double getLength() {
        return length;
    }
    
    public double getWidth() {
        return width;
    }
    
    public double getWeight() {
        return weight;
    }
    
    public double getCost() {
        return cost;
    }
}
