package domain;

import java.util.ArrayList;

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
    private ArrayList<AbstractCharacter> currentTurn = new ArrayList<>();
    // arraylist filled with the 4 characters

    private int currentTurnIndex = 0;

    public TurnManager(AbstractCharacter warrior,
                       AbstractCharacter mage,
                       AbstractCharacter goblin,
                       AbstractCharacter bird){

        currentTurn.add(warrior);
        currentTurn.add(mage);
        currentTurn.add(goblin);
        currentTurn.add(bird);
    }

    public void switchTurns(){
        if (currentTurnIndex == 3){currentTurnIndex = 0;}
        else {currentTurnIndex++;}
    }

    public AbstractCharacter getCurrentTurn(){
        return currentTurn.get(currentTurnIndex);
    }

    public boolean isPlayerTurn(){
        return currentTurnIndex > 2;
    }

    public boolean isWarriorTurn(){
        return (currentTurn.get(currentTurnIndex)) instanceof WarriorPlayer;
    }

    public boolean isMageTurn(){
        return (currentTurn.get(currentTurnIndex)) instanceof MagicPlayer;
    }
}
