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
        Handler  chain = new StunnedHandler(); // check if attacker is stunned
        chain   .setNext(new BuffHandler()) // check if attacker has attack buff
                .setNext(new ShieldHandler())
                .setNext(new ApplyDamageHandler())
                .setNext(new CriticalHandler())
                .setNext(new StunHandler())
                .setNext(new DeathHandler());
        return chain;
    }

    public Handler createShieldChain(){
        Handler chain = new StunnedHandler();
        chain.  setNext(new ShieldHandler());
        return chain;
    }

    public Handler createHealChain() {
        Handler  chain = new StunnedHandler();
        chain   .setNext(new HealHandler());
        return chain;
    }
}

