package battle;

public class BattleEvent {
    private final String message;
    private final boolean heroAttacked;
    private final boolean battleFinished;
    private final String winner;

    public BattleEvent(String message, boolean heroAttacked, boolean battleFinished, String winner) {
        this.message = message;
        this.heroAttacked = heroAttacked;
        this.battleFinished = battleFinished;
        this.winner = winner;
    }

    public String getMessage() {
        return message;
    }

    public boolean isHeroAttacked() {
        return heroAttacked;
    }

    public boolean isBattleFinished() {
        return battleFinished;
    }

    public String getWinner() {
        return winner ;
    }
}