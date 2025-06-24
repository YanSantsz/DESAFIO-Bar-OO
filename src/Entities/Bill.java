package Entities;

public class Bill {
    public static int beer = 5;
    public static int barbecue = 7;
    public static int softDrink = 3;


    public static int beerQty;
    public static int barbecueQty;
    public static int softDrinkQty;
    public static char sexo;

    public static double feeding() {
        return beer * beerQty + barbecue * barbecueQty + softDrink * softDrinkQty;

    }

    public static double cover() {
        if (feeding() < 30) {
            return 4.0;
        } else {
            return 0.0;
        }
    }

    public static double ticket() {
        if (sexo == 'F') {
            return 8.0;
        } else {
            return 10.0;
        }
    }

    public static double total() {
        return feeding() + cover() + ticket();
    }

}
