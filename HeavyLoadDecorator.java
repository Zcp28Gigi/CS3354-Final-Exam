public class HeavyLoadDecorator extends ShippingDecorator {
    public HeavyLoadDecorator(ShippingStrategy decoratedShipping) {
        super(decoratedShipping);
    }

    @Override
    public double calculate(double weight, double distance) {
        return super.calculate(weight, distance) + 15.0; // Adding a fixed surcharge for heavy loads
    }

}
