package hero;

public class ArmorDecorator extends HeroDecorator {

    public ArmorDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getMaxHealth() {
        return hero.getMaxHealth() + 25;
    }

    @Override
    public int getDefense() {
        return hero.getDefense() + 6;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + " + Guardian Armor";
    }

    @Override
    public int modifyDamageTaken(int damage) {
        int reduced = hero.modifyDamageTaken(damage) - 2;
        return Math.max(1, reduced);
    }
}