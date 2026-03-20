package hero;

public class SwordDecorator extends HeroDecorator {

    public SwordDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return hero.getAttack() + 7;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + " + Steel Sword";
    }

    @Override
    public int modifyDamageDealt(int damage) {
        return hero.modifyDamageDealt(damage + 2);
    }
}