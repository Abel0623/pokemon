public class WaterGun extends Skill {

    public WaterGun() {
        super("Water Gun");
    }

    @Override
    public int sebzes(int szint) {
        return szint * 5;
    }
}