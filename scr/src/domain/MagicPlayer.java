package domain;

/**
 * -----------------------------------------------------------------------------
 * Class Name: Player
 * Description: handle player actions
 *
 * @author German Garrido-Lestache Belinchon
 * garrido-lestachebeli
 * @version 1.0
 * @since 10/29/25
 * -----------------------------------------------------------------------------
 */
public class MagicPlayer extends AbstractPlayer{
    private final Image IMAGE = Image.MAGE;
    private final int healAmount = 10;

    public MagicPlayer(){
        super();
    }

    public void fireball(){
        
    }

    public void bolt(){

    }

    public void heal(){

    }

    @Override
    Image getImage() {
        return IMAGE;
    }

    public int getHealAmount() {
        return healAmount;
    }
}
