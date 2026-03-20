package hero;

public abstract class HeroDecorator implements Hero {
    protected final Hero hero;

    public HeroDecorator(Hero hero) {
        this.hero = hero;
    }

    @Override
    public String getName() {
        return hero.getName();
    }

    @Override
    public int getMaxHealth() {
        return hero.getMaxHealth();
    }

    @Override
    public int getAttack() {
        return hero.getAttack();
    }

    @Override
    public int getDefense() {
        return hero.getDefense();
    }

    @Override
    public String getDescription() {
        return hero.getDescription();
    }

    @Override
    public int modifyDamageDealt(int damage) {
        return hero.modifyDamageDealt(damage);
    }

    @Override
    public int modifyDamageTaken(int damage) {
        return hero.modifyDamageTaken(damage);
    }

    @Override
    public int endOfTurnEffect() {
        return hero.endOfTurnEffect();
    }
}