package hero;

public class LightningPowerDecorator extends HeroDecorator {

    public LightningPowerDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return hero.getAttack() + 4;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + " + Lightning Power";
    }

    @Override
    public int modifyDamageDealt(int damage) {
        return hero.modifyDamageDealt(damage + 2);
    }
}