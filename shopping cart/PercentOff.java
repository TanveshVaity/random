public class PercentOff implements DiscountPolicy{
    public double apply(double subTotal){
        double discount = subTotal * 0.1;
        if(discount > 200){
            return subTotal - 200;
        }
        return subTotal - discount;
    }
}
