public class VineWhip extends Skill {

    public VineWhip() {
        super("Vine Whip");
    }

    @Override
    public int sebzes(int szint) {
        return szint * 5;
    }
}