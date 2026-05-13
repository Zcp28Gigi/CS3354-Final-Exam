abstract class ShippingDecorator implements ShippingStrategy {
    private ShippingStrategy decoratedShipping;

    public ShippingDecorator(ShippingStrategy decoratedShipping) {
        this.decoratedShipping = decoratedShipping;
    }

    @Override
    public double calculate(double weight, double distance) {
        return decoratedShipping.calculate(weight, distance);
    }
}
