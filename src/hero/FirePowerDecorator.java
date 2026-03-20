package hero;

public class FirePowerDecorator extends HeroDecorator {

    public FirePowerDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return hero.getAttack() + 5;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + " + Fire Power";
    }

    @Override
    public int modifyDamageDealt(int damage) {
        return hero.modifyDamageDealt(damage + 3);
    }
}