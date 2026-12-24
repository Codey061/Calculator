import androidx.annotation.FloatRange;

public final class Exponential {
    private final Factorial facts;
    public Exponential(){this.facts = Factorial.getInstance();}


    /**
     * Uses the Mclorin series for e^x to estimate e^x
     * @param x x
     * @return e raised to that power (e^x)
     */
    public double exp(double x){
        double prod = 1;
        double sum = 0;
        for(int i = 0; i < Math.min(21, facts.size()); i++){
            sum += prod / facts.get(i).getFirst();
            prod *= x;
        }
        if(Factorial.advanced)return sum;
        for(int i = 21; i < facts.size(); i++){
            sum += (prod / facts.get(i).getFirst()) / facts.get(i).get(1);
            prod *= x;
        }
        return sum;
    }

    /**
     *Newton Rasphon method to approximate ln(x)
     * using e^y - x = 0
     * @param x x
     * @return the natural log of x ln(x)
     */
    public double ln(@FloatRange(from = 1E-12, fromInclusive = false) double x){
        if(Double.isNaN(x) || x <= 1E-12)return Double.NaN;
        if(x == Double.POSITIVE_INFINITY)return x;
        if(x == 1)return 0;
        double y = (x > 1) ? 1 : -1;
        for(int i = 0; i < 10000; i++){
            double temp = y;
            y -= 1 - (x / exp(y));
            if(Math.abs(y-temp) < 1E-15)break;
        }
        return y;
    }

    public double power(double base, double pow){
        if(pow == 0)return 1;
        if(pow == Double.POSITIVE_INFINITY)return Double.POSITIVE_INFINITY;
        if(pow == Double.NEGATIVE_INFINITY)return 0;
        if(Double.isNaN(base) || Double.isNaN(pow))return Double.NaN;
        return exp(pow * ln(base));
    }

    public double log(@FloatRange(from = 1E-12, fromInclusive = false) double base, @FloatRange(from = 1E-12, fromInclusive = false) double x){
        if(base == 1)return Double.NaN;
        return ln(x) / ln(base);
    }
}
