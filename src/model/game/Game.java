package model.game;

import java.util.ArrayList;
import java.util.List;
import model.shapes.Shape;
import controller.MouseHandler;
import model.strategy.ScoreStrategy;
import model.strategy.ShapeGenerator;

/**
 * Modèle principal du jeu de mémoire de formes.
 * Gère les formes cibles et utilisateur, les phases du jeu, et le score.
 */
public class Game {
    private List<Shape> targetShapes = new ArrayList<>();
    private List<Shape> userShapes = new ArrayList<>();
    private boolean isDrawingPhase = false;
    private boolean isFinished = false;
    private int score = 0;
    private boolean twoPlayerMode = false;
    private MouseHandler mouseHandler;
    private ScoreStrategy scoreStrategy;
    private ShapeGenerator shapeGenerator;

    /**
     * Définit les formes cibles à mémoriser pour cette partie.
     * @param shapes la liste des formes cibles
     */
    public void setTargetShapes(List<Shape> shapes) {
        this.targetShapes.clear();
        this.targetShapes.addAll(shapes);
    }

    /**
     * Ajoute une forme dessinée par l'utilisateur à la partie.
     * @param shape la forme à ajouter
     */
    public void addUserShape(Shape shape) {
        userShapes.add(shape);
    }

    /**
     * Réinitialise le jeu en effaçant toutes les données.
     */
    public void clearAll() {
        targetShapes.clear();
        userShapes.clear();
        isDrawingPhase = false;
        isFinished = false;
        score = 0;
    }

    /**
     * Démarre la phase de dessin du jeu.
     */
    public void startDrawingPhase() {
        isDrawingPhase = true;
        isFinished = false;
    }

    /**
     * Termine la partie et calcule le score selon la stratégie définie.
     */
    public void finishGame() {
        if (scoreStrategy != null) {
            score = scoreStrategy.calculateScore(targetShapes, userShapes);
        } else {
            score = 0;
        }
        isFinished = true;
    }

    /**
     * Indique si le jeu est en phase de dessin.
     * @return true si la phase de dessin est active
     */
    public boolean isDrawingPhase() {
        return isDrawingPhase;
    }

    /**
     * Indique si la partie est terminée.
     * @return true si la partie est finie
     */
    public boolean isFinished() {
        return isFinished;
    }

    /**
     * Retourne le score de la partie.
     * @return le score actuel
     */
    public int getScore() {
        return score;
    }

    /**
     * Retourne les formes cibles de la partie.
     * @return la liste des formes à mémoriser
     */
    public List<Shape> getTargetShapes() {
        return targetShapes;
    }

    /**
     * Retourne les formes dessinées par l'utilisateur.
     * @return la liste des formes utilisateur
     */
    public List<Shape> getUserShapes() {
        return userShapes;
    }

    /**
     * Définit le gestionnaire de souris associé à la partie.
     * @param handler le MouseHandler à utiliser
     */
    public void setMouseHandler(MouseHandler handler) {
        this.mouseHandler = handler;
    }

    /**
     * Retourne le gestionnaire de souris actuel.
     * @return le MouseHandler associé
     */
    public MouseHandler getMouseHandler() {
        return mouseHandler;
    }

    /**
     * Définit la stratégie de score à utiliser.
     * @param strategy la stratégie de score
     */
    public void setScoreStrategy(ScoreStrategy strategy) {
        this.scoreStrategy = strategy;
    }

    /**
     * Retourne la stratégie de score utilisée.
     * @return la stratégie de score
     */
    public ScoreStrategy getScoreStrategy() {
        return scoreStrategy;
    }

    /**
     * Définit le générateur de formes pour cette partie.
     * @param generator le générateur à utiliser
     */
    public void setShapeGenerator(ShapeGenerator generator) {
        this.shapeGenerator = generator;
    }

    /**
     * Retourne le générateur de formes actuel.
     * @return le ShapeGenerator utilisé
     */
    public ShapeGenerator getShapeGenerator() {
        return shapeGenerator;
    }

    /**
     * Active ou désactive le mode deux joueurs.
     * @param twoPlayers true pour activer, false pour désactiver
     */
    public void setTwoPlayerMode(boolean twoPlayers) {
        this.twoPlayerMode = twoPlayers;
    }

    /**
     * Vérifie si le mode deux joueurs est activé.
     * @return true si le mode deux joueurs est actif
     */
    public boolean isTwoPlayerMode() {
        return twoPlayerMode;
    }
}
