public abstract class Skill {

    protected String nev;

    public Skill(String nev) {
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    public abstract int sebzes(int szint);

    @Override
    public String toString() {
        return nev;
    }
}