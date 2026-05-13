abstract class ShippingDecorator implements ShippingStrategy {
    // Create an abstract class ShippingDecorator that implements ShippingStrategy. It should hold a
    // private reference to a ShippingStrategy (the object it is wrapping).
    private ShippingStrategy decoratedShipping;

    public ShippingDecorator(ShippingStrategy decoratedShipping) {
        this.decoratedShipping = decoratedShipping;
    }

    @Override
    public double calculate(double weight, double distance) {
        return decoratedShipping.calculate(weight, distance);
    }
}
