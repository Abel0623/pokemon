public class HydroPump extends Skill {

    public HydroPump() {
        super("Hydro Pump");
    }

    @Override
    public int sebzes(int szint) {
        return szint * 8;
    }
}