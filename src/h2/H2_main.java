package h2;

public class H2_main {
    public static void main(String[] args) {

        boolean x = true;
        boolean y = false;

        boolean a = false;
        boolean b = false;
        boolean c = false;
        int input = 10;


        if (input == 11 || input == 10 ){
            x = true;
        } else {x = false;}

        if (input == 11 || input == 1 ){
            y = true;
        } else {y = false;}

        boolean e1 = x == true;
        boolean e2 = y == true;
        boolean e3 = x != y;

        a = false;
        if (e1 && e2){
            a = true;
        }
        b = false;
        if (e1 || e3){
            b = true;
        }

        if (x && y){
            c = false;
        }
        if (!x && !y){
            c = true;
        }
        if (x && !y){
            c = true;
        }
        if (!x && y){
            c = false;
        }
        /*
        System.out.print(x);
        System.out.print(y);
        System.out.print(a);
        System.out.print(b);
        System.out.print(c);

         */
    }
}
