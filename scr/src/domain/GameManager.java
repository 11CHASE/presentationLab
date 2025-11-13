package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: GameManager
 * Description: Managing the game
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 11/4/25
 * -----------------------------------------------------------------------------
 */
public class GameManager {
    private WarriorPlayer warrior;
    private MagicPlayer mage;
    private GoblinEnemy goblin;
    private FlyingEnemy bird;

    private TurnManager turnManager;

    public GameManager(WarriorPlayer warrior,
                       MagicPlayer mage,
                       GoblinEnemy goblin,
                       FlyingEnemy bird){
        this.warrior = warrior;
        this.mage = mage;
        this.goblin = goblin;
        this.bird = bird;

        turnManager = new TurnManager(
                warrior,
                mage,
                goblin,
                bird);
    }

    public void takeTurn(){

    }

    public boolean isWarriorTurn(){
        return turnManager.isWarriorTurn();
    }

    public boolean isMageTurn(){
        return turnManager.isWarriorTurn();
    }

    public void switchTurns(){
        turnManager.switchTurns();
    }

    public void endTurn(){}


}
