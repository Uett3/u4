package h2;

public class H2_main {
    public static void main(String[] args) {

        boolean x = true;
        boolean y = false;

        boolean a = false;
        boolean b = false;
        boolean c = false;
        int input = 10;


        x = (input == 10 || input == 11);
        y = (input ==  1 || input == 11);

        boolean e1 = x;
        boolean e2 = y;
        boolean e3 = x != y;

        a = false;
        if (e1 && e2){
            a = true;
        }
        b = false;
        if (e1 || e3){
            b = true;
        }
        c = !y;

        /*
        System.out.print(x);
        System.out.print(y);
        System.out.print(a);
        System.out.print(b);
        System.out.print(c);

         */
    }
}
