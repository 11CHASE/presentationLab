/*
 * Course: SWE2410-121
 * Fall 2025-2026
 * File header contains class BattleController
 * Name: mcnultyc
 * Created 11/2/2025
 */
package controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.application.Platform;
import javafx.geometry.Bounds;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import java.util.HashMap;
import java.util.Map;

/**
 * Course SWE2410-121
 * Fall 2025-2026
 * Class BattleController Purpose: FXML Controller
 *
 * @author mcnultyc
 * @version created on 11/2/2025 9:32 PM
 */
public class BattleController {
    @FXML
    private ImageView flyingEnemy;
    @FXML
    private ImageView swordEnemy;
    @FXML
    private ImageView swordHero;
    @FXML
    private ImageView magicHero;
    @FXML
    private ImageView turnIndicator;
    @FXML
    private ImageView slashIcon;
    @FXML
    private ImageView stabIcon;
    @FXML
    private ImageView shieldIcon;
    @FXML
    private AnchorPane abilityInfoPane;
    @FXML
    private Label abilityTitle;
    @FXML
    private Label abilityDesc;

    private Image wingUpImg;
    private Image wingDownImg;

    private Image swordPos1Img;
    private Image swordPos2Img;

    private Image heroSwordPos1Img;
    private Image heroSwordPos2Img;

    private Image heroMagicPos1Img;
    private Image heroMagicPos2Img;

    private final Map<ImageView, AbilityInfo> abilityByIcon = new HashMap<>();

    private record AbilityInfo(String title, String desc) {}

    private Timeline flapLoop;
    private boolean wingUp = true;
    private boolean swordFrame1 = true;
    private double baseLayoutY;
    private double phase = 0.0;
    private boolean heroSwordFrame1 = true;
    private boolean heroMagicFrame1 = true;
    private boolean swordHeroTurn = true;

    /**
     *
     */
    @FXML
    public void initialize() {
        wingUpImg   = new Image(getClass().getResource("/images/Flying Enemy Pos1.png").toExternalForm());
        wingDownImg = new Image(getClass().getResource("/images/Flying Enemy Pos2.png").toExternalForm());
        swordPos1Img = new Image(getClass().getResource("/images/Sword Enemy Pos1.png").toExternalForm());
        swordPos2Img = new Image(getClass().getResource("/images/Sword Enemy Pos2.png").toExternalForm());
        heroSwordPos1Img = new Image(getClass().getResource("/images/Sword Hero Pos1.png").toExternalForm());
        heroSwordPos2Img = new Image(getClass().getResource("/images/Sword Hero Pos2.png").toExternalForm());
        heroMagicPos1Img = new Image(getClass().getResource("/images/Magic Hero Pos1.png").toExternalForm());
        heroMagicPos2Img = new Image(getClass().getResource("/images/Magic Hero Pos2.png").toExternalForm());

        if (flyingEnemy.getImage() == null) {
            flyingEnemy.setImage(wingUpImg);
        }
        if (swordEnemy.getImage() == null) {
            swordEnemy.setImage(swordPos1Img);
        }
        if (swordHero.getImage() == null) {
            swordHero.setImage(heroSwordPos1Img);
        }
        if (magicHero.getImage() == null) {
            magicHero.setImage(heroMagicPos1Img);
        }

        baseLayoutY = flyingEnemy.getLayoutY();

        startFlapAnimation();
        Platform.runLater(() -> positionIndicatorUnder(swordHero));

        assignAbilitiesForCurrentTurn();
        wireAbilityHoverHandlers(slashIcon);
        wireAbilityHoverHandlers(stabIcon);
        wireAbilityHoverHandlers(shieldIcon);
    }

    @FXML
    public void onSwitchTurns() {
        swordHeroTurn = !swordHeroTurn;
        if (swordHeroTurn) {
            positionIndicatorUnder(swordHero);
            slashIcon.setImage(new Image(getClass().getResource("/images/icons/Slash Icon.PNG").toExternalForm()));
            stabIcon.setImage(new Image(getClass().getResource("/images/icons/Stab Icon.png").toExternalForm()));
            shieldIcon.setImage(new Image(getClass().getResource("/images/icons/Shield Icon.PNG").toExternalForm()));
        } else {
            positionIndicatorUnder(magicHero);
            slashIcon.setImage(new Image(getClass().getResource("/images/icons/Fire Icon.PNG").toExternalForm()));
            stabIcon.setImage(new Image(getClass().getResource("/images/icons/Bolt Icon.PNG").toExternalForm()));
            shieldIcon.setImage(new Image(getClass().getResource("/images/icons/Heal Icon.PNG").toExternalForm()));
        }
        assignAbilitiesForCurrentTurn();
    }

    /**
     * Center the turnIndicator under the given hero.
     */
    private void positionIndicatorUnder(ImageView hero) {
        Bounds b = hero.getBoundsInParent();
        double indicatorW = turnIndicator.getFitWidth() > 0 ? turnIndicator.getFitWidth() : (turnIndicator.getImage() != null ? turnIndicator.getImage().getWidth() : turnIndicator.getBoundsInLocal().getWidth());

        double x = b.getMinX() + b.getWidth() / 2.0 - indicatorW / 2.0;
        double y = b.getMaxY() - 40;

        turnIndicator.setLayoutX(x);
        turnIndicator.setLayoutY(y);
    }

    /**
     * Assigns the ability name/description for each of the three icon slots based on whose turn it is.
     */
    private void assignAbilitiesForCurrentTurn() {
        if (swordHeroTurn) {
            abilityByIcon.put(slashIcon, new AbilityInfo(" Slash", " Slashes the enemy, dealing 8 damage."));
            abilityByIcon.put(stabIcon,  new AbilityInfo(" Stab",  " Stabs the enemy, dealing 4 damage."));
            abilityByIcon.put(shieldIcon,new AbilityInfo(" Shield"," Goes into a defensive stance, reducing the damage received by half until next turn."));
        } else {
            abilityByIcon.put(slashIcon, new AbilityInfo(" Fireball", " Throws a fireball at the enemy, dealing 2 damage and applying a burn effect."));
            abilityByIcon.put(stabIcon,  new AbilityInfo(" Bolt",     " Shoots a bolt of lightning at the enemy, dealing 6 damage."));
            abilityByIcon.put(shieldIcon,new AbilityInfo(" Heal",     " Heals self or ally for 10 health."));
        }
    }

    /**
     * Wires hover handlers for an icon to show/hide and position the semi-transparent info panel.
     */
    private void wireAbilityHoverHandlers(ImageView icon) {
        icon.setOnMouseEntered(e -> {
            AbilityInfo info = abilityByIcon.get(icon);
            if (info == null) return;
            abilityTitle.setText(info.title());
            abilityDesc.setText(info.desc());
            abilityInfoPane.setVisible(true);
            positionAbilityPaneNear(icon, e.getSceneX(), e.getSceneY());
        });

        icon.setOnMouseMoved(e -> {
            if (!abilityInfoPane.isVisible()) return;
            positionAbilityPaneNear(icon, e.getSceneX(), e.getSceneY());
        });

        icon.setOnMouseExited(e -> {
            abilityInfoPane.setVisible(false);
        });
    }

    /**
     * Positions the info panel near the icon (and mouse), clamping a bit into the scene.
     */
    private void positionAbilityPaneNear(ImageView icon, double sceneX, double sceneY) {
        Bounds b = icon.getBoundsInParent();
        double x = b.getMaxX();
        double y = b.getMinY() + 25;
        abilityInfoPane.setLayoutX(x);
        abilityInfoPane.setLayoutY(y);
    }

    /**
     *
     */
    private void startFlapAnimation() {
        final double fps = 60.0;
        final double toggleHz = 10.0;
        final double bobHz = 2.0;
        final double bobAmpPx = 8.0;

        final double swordToggleHz = 4.0;
        final double heroToggleHz  = 3.0;

        flapLoop = new Timeline(new KeyFrame(Duration.millis(1000.0 / fps), e -> {
            double t = (System.nanoTime() / 1e9);
            if (((int)(t * toggleHz)) % 2 == 0) {
                if (!wingUp) { wingUp = true;  flyingEnemy.setImage(wingUpImg); }
            } else {
                if (wingUp)  { wingUp = false; flyingEnemy.setImage(wingDownImg); }
            }

            phase += (2 * Math.PI) * (bobHz / fps);
            double offset = Math.sin(phase) * bobAmpPx;
            flyingEnemy.setLayoutY(baseLayoutY + offset);

            if (((int)(t * swordToggleHz)) % 2 == 0) {
                if (!swordFrame1) { swordFrame1 = true;  swordEnemy.setImage(swordPos1Img); }
            } else {
                if (swordFrame1)  { swordFrame1 = false; swordEnemy.setImage(swordPos2Img); }
            }

            if (((int)(t * heroToggleHz)) % 2 == 0) {
                if (!heroSwordFrame1) { heroSwordFrame1 = true;  swordHero.setImage(heroSwordPos1Img); }
                if (!heroMagicFrame1) { heroMagicFrame1 = true;  magicHero.setImage(heroMagicPos1Img); }
            } else {
                if (heroSwordFrame1)  { heroSwordFrame1 = false; swordHero.setImage(heroSwordPos2Img); }
                if (heroMagicFrame1)  { heroMagicFrame1 = false; magicHero.setImage(heroMagicPos2Img); }
            }
        }));
        flapLoop.setCycleCount(Timeline.INDEFINITE);
        flapLoop.play();
    }

    /**
     *
     */
    private void stopFlapAnimation() {
        if (flapLoop != null) flapLoop.stop();
    }
}