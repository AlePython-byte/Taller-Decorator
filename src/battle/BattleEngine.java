package battle;

import hero.Hero;

import java.util.Random;

public class BattleEngine {
    private final Hero hero;
    private final Enemy enemy;
    private final Random random;

    private int heroCurrentHealth;
    private int enemyCurrentHealth;
    private boolean heroTurn;
    private boolean finished;
    private String winner;

    public BattleEngine(Hero hero) {
        this.hero = hero;
        this.enemy = createRandomEnemy();
        this.random = new Random();
        this.heroCurrentHealth = hero.getMaxHealth();
        this.enemyCurrentHealth = enemy.getMaxHealth();
        this.heroTurn = true;
        this.finished = false;
        this.winner = "";
    }

    private Enemy createRandomEnemy() {
        Enemy[] enemies = {
                new Enemy("Alvaro Uribe", 70, 12, 4),
                new Enemy("Petro", 95, 15, 6),
                new Enemy("Abelardo", 110, 17, 8),
                new Enemy("Paloma", 130, 14, 10)
        };
        Random chooser = new Random();
        return enemies[chooser.nextInt(enemies.length)];
    }

    public BattleEvent nextTurn() {
        if (finished) {
            return new BattleEvent("The battle is already over.", true, true, winner);
        }

        if (heroTurn) {
            int baseDamage = Math.max(1, hero.getAttack() + random.nextInt(6) - enemy.getDefense() / 2);
            int finalDamage = Math.max(1, hero.modifyDamageDealt(baseDamage));
            enemyCurrentHealth -= finalDamage;

            if (enemyCurrentHealth <= 0) {
                enemyCurrentHealth = 0;
                finished = true;
                winner = hero.getName();
                return new BattleEvent(
                        hero.getName() + " attacks " + enemy.getName() + " for " + finalDamage + " damage.",
                        true,
                        true,
                        winner
                );
            }

            heroTurn = false;
            return new BattleEvent(
                    hero.getName() + " attacks " + enemy.getName() + " for " + finalDamage + " damage.",
                    true,
                    false,
                    ""
            );
        } else {
            int baseDamage = Math.max(1, enemy.getAttack() + random.nextInt(6) - hero.getDefense() / 2);
            int finalDamage = Math.max(1, hero.modifyDamageTaken(baseDamage));
            heroCurrentHealth -= finalDamage;

            String message = enemy.getName() + " attacks " + hero.getName() + " for " + finalDamage + " damage.";

            if (heroCurrentHealth > 0) {
                int effect = hero.endOfTurnEffect();
                if (effect > 0) {
                    heroCurrentHealth = Math.min(hero.getMaxHealth(), heroCurrentHealth + effect);
                    message += " " + hero.getName() + " recovers " + effect + " health.";
                }
            }

            if (heroCurrentHealth <= 0) {
                heroCurrentHealth = 0;
                finished = true;
                winner = enemy.getName();
                return new BattleEvent(message, false, true, winner);
            }

            heroTurn = true;
            return new BattleEvent(message, false, false, "");
        }
    }

    public Hero getHero() {
        return hero;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public int getHeroCurrentHealth() {
        return heroCurrentHealth;
    }

    public int getEnemyCurrentHealth() {
        return enemyCurrentHealth;
    }

    public boolean isFinished() {
        return finished;
    }

    public String getWinner() {
        return winner;
    }
}