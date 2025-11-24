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
                .setNext(new ShieldHandler()) // check if defender has shield
                .setNext(new CriticalHandler()) // apply crit multiplier if rng decides so
                .setNext(new OnFireHandler())
                .setNext(new ApplyDamageHandler()) // apply damage
                .setNext(new DeathHandler()); // apply death if necessary
        return chain;
    }

    public Handler createStunAttackChain(){
        Handler  chain = new StunnedHandler(); // check if attacker is stunned
        chain   .setNext(new BuffHandler()) // check if attacker has attack buff
                .setNext(new ShieldHandler()) // check if defender has shield
                .setNext(new CriticalHandler()) // apply crit multiplier if rng decides so
                .setNext(new ApplyDamageHandler()) // apply damage
                .setNext(new StunHandler()) // apply stun if necessary
                .setNext(new DeathHandler()); // apply death if necessary
        return chain;
    }

    public Handler createFireAttackChain(){
        Handler  chain = new StunnedHandler(); // check if attacker is stunned
        chain   .setNext(new BuffHandler()) // check if attacker has attack buff
                .setNext(new ShieldHandler()) // check if defender has shield
                .setNext(new CriticalHandler()) // apply crit multiplier if rng decides so
                .setNext(new ApplyDamageHandler()) // apply damage
                .setNext(new SetOnFireHandler())
                .setNext(new DeathHandler()); // apply death if necessary
        return chain;
    }

    public Handler createBuffHandler(){
        Handler  chain = new StunnedHandler();
        chain   .setNext(new BuffHandler());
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

