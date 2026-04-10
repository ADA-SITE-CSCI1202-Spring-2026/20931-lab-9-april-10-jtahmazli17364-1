public class question2<T extends Number> {

    private T num;

    public NumericFunctions(T num) {
        this.num = num;
    }

    
    public double reciprocal() {
        return 1.0 / num.doubleValue();
    }

    
    public double fractionalPart() {
        double value = num.doubleValue();
        return value - Math.floor(value);
    }

    
    public boolean absEqual(question2<?> other) {
        double val1 = Math.abs(this.num.doubleValue());
        double val2 = Math.abs(other.num.doubleValue());
        return val1 == val2;
    }
}