public class FlameBurst extends Skill {

    public FlameBurst() {
        super("Flame Burst");
    }

    @Override
    public int sebzes(int szint) {
        return szint * 6;
    }
}