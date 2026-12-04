public class NoDiscount implements DiscountPolicy{
    public double apply(double subTotal){
        return subTotal;
    }
}
