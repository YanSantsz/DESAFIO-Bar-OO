package Entities;

@lombok.Getter(value = lombok.AccessLevel.PUBLIC)
@lombok.Setter(value = lombok.AccessLevel.PUBLIC)
@lombok.ToString(of = {"BEER", "BARBECUE", "SOFTDRINK"})
@lombok.RequiredArgsConstructor(access = lombok.AccessLevel.PUBLIC)
public class Bill {
    private final int BEER;
    private final int BARBECUE;
    private final int SOFTDRINK;

    private int beerQty;
    private int barbecueQty;
    private int softDrinkQty;
    private char sexo;

    public double feeding() {
        return (BEER * beerQty) + (BARBECUE * barbecueQty) + (SOFTDRINK * softDrinkQty);
    }

    public double cover() {
        if (feeding() >= 30) return 0.0;

        return 4.0;
    }

    public double ticket() {
        return sexo == 'F' ? 8.0 : 10.0;
    }

    public double total() {
        return feeding() + cover() + ticket();
    }

}
