public class FireBall extends Skill {

    public FireBall() {
        super("Fire Ball");
    }

    @Override
    public int sebzes(int szint) {
        return szint * 7;
    }
}