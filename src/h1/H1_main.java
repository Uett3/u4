package h1;

public class H1_main {

    public static void main(String[] args) {
        int zone = 1;
        double price = 100_000_000;

        price = 0;
        switch (zone){

            case 5:
                price += 0.7;
            case 4:
                price += 0;

            case 3:
                price += 0.5;

            case 2:
                price += 0.35;

            case 1:
                price += 2;
                break;

            default:
                price = 4;

        }

        //System.out.print(price);
    }
}
