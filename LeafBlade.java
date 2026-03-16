public class LeafBlade extends Skill {

    public LeafBlade() {
        super("Leaf Blade");
    }

    @Override
    public int sebzes(int szint) {
        return szint * 4;
    }
}