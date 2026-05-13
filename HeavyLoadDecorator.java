public class HeavyLoadDecorator extends ShippingDecorator {

    // Create the Concrete Decorator: Create a class HeavyLoadDecorator that extends your abstract
    // decorator.

    // In the calculate method, call the wrapped strategy’s calculation and then add 15.0 to the
    // result.
    public HeavyLoadDecorator(ShippingStrategy decoratedShipping) {
        super(decoratedShipping);
    }

    @Override
    public double calculate(double weight, double distance) {
        return super.calculate(weight, distance) + 15.0; // Adding a fixed surcharge for heavy loads
    }

}
