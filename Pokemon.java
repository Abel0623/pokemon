public abstract class Pokemon {

    protected String nev;
    protected int szint;
    protected int hp;
    protected Skill skill;

    public Pokemon(String nev, int szint, int hp, Skill skill) {
        this.nev = nev;
        this.szint = szint;
        this.hp = hp;
        this.skill = skill;
    }

    public void tamadas() {
        int dmg = skill.sebzes(szint);
        System.out.println(nev + " a " + skill.getNev() + " skillt használta " + "     Sebzés: " + dmg);
    }

    public int getSebzes() {
        return skill.sebzes(szint);
    }

    @Override
    public String toString() {
        return nev + " | Szint: " + szint + " | HP: " + hp
                + " | Skill: " + skill.getNev();
    }
}