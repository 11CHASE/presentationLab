/*
 * Course: SWE2410-121
 * Fall 2025-2026
 * File header contains class BattleController
 * Name: mcnultyc
 * Created 11/2/2025
 */
package controller;

import javafx.animation.*;
import javafx.geometry.Bounds;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.application.Platform;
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
    private Image heroSwordDashImg;
    private Image heroSwordSlashPos1Img;
    private Image heroSwordSlashPos2Img;
    private Image heroSwordStabbingImg;
    private Image heroSwordShieldingImg;
    private boolean swordHeroShielding = false;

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
    private double swordHeroBaseX;
    private double swordHeroBaseY;
    private boolean goblinDead = false;
    private boolean swordHeroInAttack = false;
    private double swordHeroOriginalViewOrder = 0.0;
    private static final double STAB_SCALE = 1.6;
    private static final double STAB_CONTACT_SHIFT = 40;

    /**
     *
     */
    @FXML
    public void initialize() {
        wingUpImg   = new Image(getClass().getResource("/images/FlyingEnemy/Flying Enemy Pos1.png").toExternalForm());
        wingDownImg = new Image(getClass().getResource("/images/FlyingEnemy/Flying Enemy Pos2.png").toExternalForm());
        swordPos1Img = new Image(getClass().getResource("/images/SwordEnemy/Sword Enemy Pos1.png").toExternalForm());
        swordPos2Img = new Image(getClass().getResource("/images/SwordEnemy/Sword Enemy Pos2.png").toExternalForm());
        heroSwordPos1Img = new Image(getClass().getResource("/images/SwordHero/Sword Hero Pos1.png").toExternalForm());
        heroSwordPos2Img = new Image(getClass().getResource("/images/SwordHero/Sword Hero Pos2.png").toExternalForm());
        heroMagicPos1Img = new Image(getClass().getResource("/images/MagicHero/Magic Hero Pos1.png").toExternalForm());
        heroMagicPos2Img = new Image(getClass().getResource("/images/MagicHero/Magic Hero Pos2.png").toExternalForm());
        heroSwordDashImg = new Image(getClass().getResource("/images/SwordHero/Sword Hero Dashing.png").toExternalForm());
        heroSwordSlashPos1Img = new Image(getClass().getResource("/images/SwordHero/Sword Hero Slash Pos1.png").toExternalForm());
        heroSwordSlashPos2Img = new Image(getClass().getResource("/images/SwordHero/Sword Hero Slash Pos2.png").toExternalForm());
        heroSwordStabbingImg = new Image(getClass().getResource("/images/SwordHero/Sword Hero Stabbing.png").toExternalForm());
        heroSwordShieldingImg = new Image(getClass().getResource("/images/SwordHero/Sword Hero Shielding.png").toExternalForm());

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
        Platform.runLater(() -> {
            swordHeroBaseX = swordHero.getLayoutX();
            swordHeroBaseY = swordHero.getLayoutY();
        });

        slashIcon.setOnMouseClicked(e -> {
            if (swordHeroTurn) {
                playSwordSlashAnimation();
            }
        });

        stabIcon.setOnMouseClicked(e -> {
            if (swordHeroTurn) playSwordStabAnimation();
        });

        shieldIcon.setOnMouseClicked(e -> {
            if (swordHeroTurn) activateSwordShield();
        });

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
            if (swordHeroShielding) {
                swordHeroShielding = false;
                swordHero.setImage(heroSwordPos1Img);
            }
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
     * Positions the info panel near the icon.
     */
    private void positionAbilityPaneNear(ImageView icon, double sceneX, double sceneY) {
        Bounds b = icon.getBoundsInParent();
        double x = b.getMaxX();
        double y = b.getMinY() + 25;
        abilityInfoPane.setLayoutX(x);
        abilityInfoPane.setLayoutY(y);
    }

    @FXML
    public void onKillGoblin() {
        goblinDead = true;
        if (swordEnemy != null) {
            swordEnemy.setVisible(false);
            swordEnemy.setManaged(false);
        }
    }

    private void playSwordSlashAnimation() {
        abilityInfoPane.setVisible(false);
        swordHeroInAttack = true;

        Bounds goblinB = swordEnemy.getBoundsInParent();
        Bounds heroB   = swordHero.getBoundsInParent();

        double margin = -50;
        double targetX = goblinB.getMinX() - heroB.getWidth() - margin;
        double targetY = swordHero.getLayoutY();

        swordHero.setImage(heroSwordDashImg);
        swordHeroOriginalViewOrder = swordHero.getViewOrder();
        swordHero.setViewOrder(-1.0);
        TranslateTransition dash = new TranslateTransition(Duration.millis(600), swordHero);
        dash.setFromX(0);
        dash.setToX(targetX - swordHeroBaseX);
        dash.setFromY(0);
        dash.setToY(0);

        PauseTransition holdSlash1 = new PauseTransition(Duration.millis(300));
        dash.setOnFinished(ev -> {
            swordHero.setImage(heroSwordSlashPos1Img);
            holdSlash1.play();
        });

        PauseTransition holdSlash2 = new PauseTransition(Duration.millis(400));
        holdSlash1.setOnFinished(ev -> {
            swordHero.setImage(heroSwordSlashPos2Img);
            playEnemyHitShake();
            holdSlash2.play();
        });

        PauseTransition snapBack = new PauseTransition(Duration.millis(600));
        holdSlash2.setOnFinished(ev -> {
            swordHero.setImage(heroSwordPos1Img);
            swordHero.setTranslateX(0);
            swordHero.setTranslateY(0);
            swordHero.setLayoutX(swordHeroBaseX);
            swordHero.setLayoutY(swordHeroBaseY);
            swordHero.setViewOrder(swordHeroOriginalViewOrder);
            swordHeroInAttack = false;

            if (goblinDead) {
                showTemporaryMessage("Out of Range",
                        "The Sword Hero could not reach the Flying Enemy.");
            }
        });

        dash.play();
    }

    private void playSwordStabAnimation() {
        if (swordHeroInAttack) return;
        abilityInfoPane.setVisible(false);
        swordHeroInAttack = true;

        double originalView = swordHero.getViewOrder();
        swordHero.setViewOrder(-1.0);

        Bounds goblinB = swordEnemy.getBoundsInParent();
        Bounds heroB   = swordHero.getBoundsInParent();
        double margin = -0.0;
        double targetX = goblinB.getMinX() - heroB.getWidth() - margin;

        swordHero.setImage(heroSwordDashImg);
        TranslateTransition dash = new TranslateTransition(Duration.millis(600), swordHero);
        dash.setInterpolator(Interpolator.EASE_BOTH);
        dash.setFromX(0);
        dash.setToX(targetX - swordHeroBaseX);
        dash.setFromY(0);
        dash.setToY(0);

        PauseTransition holdStab = new PauseTransition(Duration.millis(400));
        dash.setOnFinished(ev -> {
            swordHero.setImage(heroSwordStabbingImg);
            swordHero.setScaleX(STAB_SCALE);
            swordHero.setScaleY(STAB_SCALE);
            swordHero.setTranslateX(swordHero.getTranslateX() + STAB_CONTACT_SHIFT);
            playEnemyHitShake();
            holdStab.play();
        });

        holdStab.setOnFinished(ev -> {
            swordHero.setImage(heroSwordPos1Img);
            swordHero.setTranslateX(0);
            swordHero.setTranslateY(0);
            swordHero.setLayoutX(swordHeroBaseX);
            swordHero.setLayoutY(swordHeroBaseY);
            swordHero.setScaleX(1.0);
            swordHero.setScaleY(1.0);

            swordHero.setViewOrder(originalView);
            swordHeroInAttack = false;

            if (goblinDead) {
                showTemporaryMessage("Out of Range",
                    "The Sword Hero could not reach the Flying Enemy.");
            }
        });

        dash.play();
    }

    private void activateSwordShield() {
        abilityInfoPane.setVisible(false);

        swordHeroShielding = true;
        swordHeroInAttack = false;
        swordHero.setImage(heroSwordShieldingImg);
    }

    private void playEnemyHitShake() {
        if (!swordEnemy.isVisible()) return;

        TranslateTransition t1 = new TranslateTransition(Duration.millis(40), swordEnemy);
        t1.setFromX(0);  t1.setToX(8);

        TranslateTransition t2 = new TranslateTransition(Duration.millis(40), swordEnemy);
        t2.setFromX(8);  t2.setToX(-6);

        TranslateTransition t3 = new TranslateTransition(Duration.millis(40), swordEnemy);
        t3.setFromX(-6); t3.setToX(0);

        t1.setOnFinished(e -> t2.play());
        t2.setOnFinished(e -> t3.play());
        t1.play();
    }

    private void showTemporaryMessage(String title, String msg) {
        abilityTitle.setText(title);
        abilityDesc.setText(msg);
        abilityInfoPane.setVisible(true);

        double x = (abilityInfoPane.getParent().getLayoutBounds().getWidth()  - abilityInfoPane.getPrefWidth()) / 2.0;
        double y = (abilityInfoPane.getParent().getLayoutBounds().getHeight() - 100.0);
        abilityInfoPane.setLayoutX(x);
        abilityInfoPane.setLayoutY(y);

        PauseTransition hide = new PauseTransition(Duration.millis(2500));
        hide.setOnFinished(e -> abilityInfoPane.setVisible(false));
        hide.play();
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

            if (!swordHeroInAttack && !swordHeroShielding) {
                if (((int) (t * heroToggleHz)) % 2 == 0) {
                    if (!heroSwordFrame1) {
                        heroSwordFrame1 = true;
                        swordHero.setImage(heroSwordPos1Img);
                    }
                    if (!heroMagicFrame1) {
                        heroMagicFrame1 = true;
                        magicHero.setImage(heroMagicPos1Img);
                    }
                } else {
                    if (heroSwordFrame1) {
                        heroSwordFrame1 = false;
                        swordHero.setImage(heroSwordPos2Img);
                    }
                    if (heroMagicFrame1) {
                        heroMagicFrame1 = false;
                        magicHero.setImage(heroMagicPos2Img);
                    }
                }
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

    // kill method for each character
    // health bar set method for each character
    // end turn button
    // way to select enemy to attack
}