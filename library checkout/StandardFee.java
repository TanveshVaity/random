public class StandardFee implements FeePolicy {

    public double fee(int daysLate) {
        return 5 * daysLate;
    }
}