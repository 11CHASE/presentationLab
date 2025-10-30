package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: TurnManager
 * Description: handles each players turn
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public class TurnManager {
    private boolean isPlayerTurn;

    public TurnManager(){
        isPlayerTurn = true;
    }

    public void switchTurns(){
        if(isPlayerTurn){isPlayerTurn=false;}
        if(!isPlayerTurn){isPlayerTurn=true;}
    }

    public boolean isPlayerTurn(){
        return isPlayerTurn;
    }
}
