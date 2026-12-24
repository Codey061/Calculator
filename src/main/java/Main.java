import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true) {
            try {
                pl("Pick a number");
                byte digits = sc.nextByte();
                Factorial.setInstance(digits);
                break;
            } catch (Exception e) {
                System.out.print(e.getMessage());
                pl(" - Please try again");
            }
        }

        Basic base = new Basic();
        Exponential powers = new Exponential();
        Trig trig = new Trig();

        pl("Pick another number");
        double num = sc.nextDouble();
        pl("ln(" + num + ") = " + powers.ln(num));
    }
    private static void pl(String str){System.out.println(str);}
}
