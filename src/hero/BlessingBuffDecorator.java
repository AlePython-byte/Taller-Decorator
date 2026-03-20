package hero;

public class BlessingBuffDecorator extends HeroDecorator {

    public BlessingBuffDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getMaxHealth() {
        return hero.getMaxHealth() + 15;
    }

    @Override
    public int getDefense() {
        return hero.getDefense() + 2;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + " + Blessing Buff";
    }

    @Override
    public int endOfTurnEffect() {
        return hero.endOfTurnEffect() + 3;
    }
}
