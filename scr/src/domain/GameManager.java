package domain;

import handlers.ActionChainFactory;
import handlers.Handler;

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

    private ActionChainFactory factory = new ActionChainFactory();

    private boolean isPlayerTurn;
    private boolean mageTakenTurn;
    private boolean warriorTakenTurn;

    private TurnManager turnManager;


    public GameManager(WarriorPlayer warrior,
                       MagicPlayer mage,
                       GoblinEnemy goblin,
                       FlyingEnemy bird) {
        this.warrior = warrior;
        this.mage = mage;
        this.goblin = goblin;
        this.bird = bird;

        isPlayerTurn = true;
    }

    public void warriorSlash(AbstractEnemy selectedEnemy) {
        if (warriorTakenTurn || !isPlayerTurn) {
            return;
        }

        Action slash = new Action(warrior, selectedEnemy);
        slash.setBaseDamage(warrior.getSlashDamage());

        Handler chain = factory.createAttackChain();
        chain.handle(slash);
    }

    public void warriorStab() {
        if (warriorTakenTurn || !isPlayerTurn) {
            return;
        }

    }

    public void warriorBlock() {
        if (warriorTakenTurn || !isPlayerTurn) {
            return;
        }

    }

    public void mageFireball() {
        if (mageTakenTurn || !isPlayerTurn) {
            return;
        }

    }

    public void mageHeal() {
        if (mageTakenTurn || !isPlayerTurn) {
            return;
        }

    }

    public void mageBolt() {
        if (mageTakenTurn || !isPlayerTurn) {
            return;
        }

    }


    public void switchTurns() {
        if (isPlayerTurn && warriorTakenTurn && mageTakenTurn) {
            isPlayerTurn = false;
        }
        if (!isPlayerTurn) {
            isPlayerTurn = true;
            warriorTakenTurn = false;
            mageTakenTurn = false;
        }
    }
}
