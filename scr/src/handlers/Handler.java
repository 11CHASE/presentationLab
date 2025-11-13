package handlers;

import domain.Action;

/**
 * -----------------------------------------------------------------------------
 * Interface Name: DefaultResponsibility
 * Description: responsibility interface
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public abstract class Handler {
    protected Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    public void handle(Action action) {
        process(action);
        if (next != null && !action.cancelled) {
            next.handle(action);
        }
    }

    protected abstract void process(Action action);
}
