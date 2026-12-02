public class StudentFee implements FeePolicy {

    public double fee(int daysLate) {
        double fee = 2 * daysLate;
        if (fee > 50) {
            return 50;
        }
        return fee;
    }
}