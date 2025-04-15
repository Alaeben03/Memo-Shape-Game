package controller;

import model.game.Game;
import model.shapes.Shape;

/**
 * Contrôleur du jeu permettant d'interagir avec le modèle Game.
 * Fournit des méthodes pour ajouter des formes, réinitialiser ou terminer la partie.
 */
public class GameController {
    /** Instance du jeu à contrôler. */
    private Game game;

    /**
     * Crée un GameController lié à une instance spécifique de jeu.
     * @param game le modèle de jeu à contrôler
     */
    public GameController(Game game) {
        this.game = game;
    }

    /**
     * Ajoute une forme dessinée par l'utilisateur au modèle de jeu.
     * @param shape la forme à ajouter
     */
    public void addShape(Shape shape) {
        game.addUserShape(shape);
    }

    /**
     * Réinitialise le jeu en supprimant toutes les formes.
     */
    public void resetGame() {
        game.clearAll();
    }

    /**
     * Termine la partie et déclenche le calcul du score.
     */
    public void finishGame() {
        game.finishGame();
    }
}
