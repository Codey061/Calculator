public final class Trig {
    private final Factorial fact;
    public Trig(){this.fact = Factorial.getInstance();}

    public double sin(double x){
        if(Double.isNaN(x))return Double.NaN;
        double prod = x;
        double sum = 0;
        for(int i = 1; i < Math.min(21, fact.size()); i+=2){
            sum += prod / fact.get(i).getFirst();
            prod *= (x * x);
        }
        if(Factorial.advanced){
            for(int i = 21; i < fact.size(); i+=2){
                sum += (prod / fact.get(i).getFirst()) / fact.get(i).get(1);
                prod *= (x * x);
            }
        }
        return sum;
    }

    public double cos(double x){
        return sin(x - (Math.PI / 2));
    }

    public double tan(double x){
        double c = cos(x);
        if(c <= 1E-12)return Double.NaN;
        return sin(x) / cos(x);
    }

    public double csc(double x){
        double s = sin(x);
        if(s <= 1E-12)return Double.NaN;
        return 1 / s;
    }

    public double sec(double x){
        double c = sin(x);
        if(c <= 1E-12)return Double.NaN;
        return 1 / c;
    }

    public double cot(double x){
        double t = tan(x);
        if(t <= 1E-12)return Double.NaN;
        return 1/t;
    }

    //TODO Arc Functions
}
