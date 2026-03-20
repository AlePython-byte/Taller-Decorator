package hero;

public interface Hero {
    String getName();
    int getMaxHealth();
    int getAttack();
    int getDefense();
    String getDescription();
    int modifyDamageDealt(int damage);
    int modifyDamageTaken(int damage);
    int endOfTurnEffect();
}