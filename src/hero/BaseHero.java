package hero;

public class BaseHero implements Hero {
    private final String name;

    public BaseHero(String name) {
        if (name == null || name.trim().isEmpty()) {
            this.name = "Ares";
        } else {
            this.name = name.trim();
        }
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getMaxHealth() {
        return 100;
    }

    @Override
    public int getAttack() {
        return 12;
    }

    @Override
    public int getDefense() {
        return 5;
    }

    @Override
    public String getDescription() {
        return "Base Hero";
    }

    @Override
    public int modifyDamageDealt(int damage) {
        return damage;
    }

    @Override
    public int modifyDamageTaken(int damage) {
        return damage;
    }

    @Override
    public int endOfTurnEffect() {
        return 0;
    }
}