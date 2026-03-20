package hero;

public class ShieldDecorator extends HeroDecorator {

    public ShieldDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getDefense() {
        return hero.getDefense() + 4;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + " + Magic Shield";
    }

    @Override
    public int modifyDamageTaken(int damage) {
        int reduced = hero.modifyDamageTaken(damage) - 2;
        return Math.max(1, reduced);
    }
}
