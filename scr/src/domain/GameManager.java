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
    private MagePlayer mage;
    private GoblinEnemy goblin;
    private FlyingEnemy bird;

    private ActionChainFactory factory = new ActionChainFactory();

    private boolean isPlayerTurn;
    private boolean mageTakenTurn;
    private boolean warriorTakenTurn;

    private TurnManager turnManager;


    public GameManager(WarriorPlayer warrior,
                       MagePlayer mage,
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

    public void warriorStab(AbstractEnemy selectedEnemy) {
        if (warriorTakenTurn || !isPlayerTurn) {
            return;
        }
        Action stab = new Action(warrior, selectedEnemy);
        stab.setBaseDamage(warrior.getStabDamage());

        Handler chain = factory.createAttackChain();
        chain.handle(stab);

    }

    public void warriorBlock() {
        if (warriorTakenTurn || !isPlayerTurn) {
            return;
        }
        Action shield = new Action(warrior, warrior);
        shield.setBaseDamage(warrior.getBlock());

        Handler chain = factory.createShieldChain();
        chain.handle(shield);
    }

    public void mageFireball(AbstractEnemy selectedEnemy) {
        if (mageTakenTurn || !isPlayerTurn) {
            return;
        }
        Action fireball = new Action(mage, selectedEnemy);
        fireball.setBaseDamage(mage.getFireballDamage());

        Handler chain = factory.createAttackChain();
        chain.handle(fireball);

    }

    public void mageHeal(AbstractPlayer target) {
        if (mageTakenTurn || !isPlayerTurn) {
            return;
        }
        Action shield = new Action(mage, target);
        shield.setBaseDamage(mage.getHealAmount());

        Handler chain = factory.createHealChain();
        chain.handle(shield);

    }

    public void mageBolt(AbstractEnemy selectedEnemy) {
        if (mageTakenTurn || !isPlayerTurn) {
            return;
        }
        Action bolt = new Action(mage, selectedEnemy);
        bolt.setBaseDamage(mage.getBoltDamage());

        Handler chain = factory.createAttackChain();
        chain.handle(bolt);
    }

    public void takeEnemyTurn(){
        flyingEnemyTurn();
        goblinEnemyTurn();
    }

    public void flyingEnemyTurn(){
        int r = (int)(Math.random() * 2);  // 0, 1
        switch (r){
            case 0: // heal
                flyingEnemyHeal();
                break;
            case 1: // attack
                flyingEnemyAttack();
                break;
        }
    }

    public void flyingEnemyAttack(){
        int r = (int)(Math.random() * 2);  // 0, 1

        switch (r) {
            case 0: // attack Warrior
                Action attackWarrior = new Action(bird, warrior);
                attackWarrior.setBaseDamage(bird.getAttackDamage());

                Handler attackWarriorChain = factory.createAttackChain();
                attackWarriorChain.handle(attackWarrior);
                break;
            case 1: // attack mage
                Action attackMage = new Action(bird, mage);
                attackMage.setBaseDamage(bird.getAttackDamage());

                Handler attackMageChain = factory.createAttackChain();
                attackMageChain.handle(attackMage);
                break;
        }
    }

    public void flyingEnemyHeal(){
        int r = (int)(Math.random() * 2);  // 0, 1

        switch (r) {
            case 0: // heal self
                Action healSelf = new Action(bird, bird);

                Handler chainHealSelf = factory.createHealChain();
                chainHealSelf.handle(healSelf);
                break;
            case 1: // heal goblin
                Action healGoblin = new Action(bird, goblin);

                Handler chainHealGoblin = factory.createHealChain();
                chainHealGoblin.handle(healGoblin);
                break;
        }
    }

    public void goblinEnemyTurn(){
        int r = (int)(Math.random() * 2);  // 0, 1
        switch (r){
            case 0: // shield
                goblinEnemyShield();
                break;
            case 1: // attack
                goblinEnemyAttack();
                break;
            case 3:

        }
    }

    public void goblinEnemyAttack(){
        int r = (int)(Math.random() * 2);  // 0, 1

        switch (r) {
            case 0: // attack Warrior
                Action attackWarrior = new Action(goblin, warrior);
                attackWarrior.setBaseDamage(goblin.getAttackDamage());

                Handler attackWarriorChain = factory.createAttackChain();
                attackWarriorChain.handle(attackWarrior);
                break;
            case 1: // attack mage
                Action attackMage = new Action(goblin, mage);
                attackMage.setBaseDamage(goblin.getAttackDamage());

                Handler attackMageChain = factory.createHealChain();
                attackMageChain.handle(attackMage);
                break;
        }
    }

    public void goblinEnemyShield(){
        Action shield = new Action(goblin, goblin);
        Handler chainShield = factory.createShieldChain();
        chainShield.handle(shield);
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

    public AbstractCharacter getWarriorPlayer(){
        return warrior;
    }

    public AbstractCharacter getMagePlayer(){
        return mage;
    }
}
