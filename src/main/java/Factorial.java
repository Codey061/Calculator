import java.util.ArrayList;
import java.util.List;

public final class Factorial {
    private final ArrayList<List<Long>> factorials;
    private static Factorial instance;
    public static boolean advanced = false;
    private Factorial(byte digits){
        if(digits > 33)throw new IllegalArgumentException("Digits can only go up to 33");
        factorials = new ArrayList<>(digits + 1);
        factorials.add(List.of(1L));
        advanced = digits > 20;
        if(advanced)advancedSetup(digits);
        else basicSetup(digits);

    }
    private void basicSetup(byte digits){for(int i = 1; i <= digits; i++){factorials.add(List.of(i * factorials.get(i-1).getFirst()));}}
    private void advancedSetup(byte digits){
        for(int i = 1; i <= 20; i++){factorials.add(i, List.of(i * factorials.get(i-1).getFirst()));}
        long prod = 1;
        for(int i = 20; i < digits; i++){
            prod *= i;
            factorials.add(List.of(
                factorials.get(20).getFirst(), prod
            ));
        }
    }

    public static void setInstance(byte digits) {
        instance = (instance == null ? new Factorial(digits) : instance);
    }

    public static Factorial getInstance(){
        return instance;
    }

    public List<Long> get(int i){return factorials.get(i);}

    public int size(){return factorials.size();}
}
