package handlers;

/**
 * -----------------------------------------------------------------------------
 * Class Name: ActionChainFactory
 * Description: composes chain for each action
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public class ActionChainFactory {

    public Handler createAttackChain() {
        Handler  chain = new StunHandler();
        chain
                .setNext(new BuffHandler())
                .setNext(new ShieldHandler())
                .setNext(new ApplyDamageHandler())
                .setNext(new DeathHandler());

        return chain;
    }

    public Handler HealChain() {
        Handler  chain = new StunHandler();
        chain
                .setNext(new HealHandler());
        return chain;
    }

    public Handler createEnemyAIChain() {
        Handler  chain = new StunHandler();
        chain
                .setNext(new BuffHandler())
                .setNext(new EnemyDecisionHandler())
                .setNext(new ShieldHandler())
                .setNext(new ApplyDamageHandler())
                .setNext(new DeathHandler());

        return chain;
    }
}

