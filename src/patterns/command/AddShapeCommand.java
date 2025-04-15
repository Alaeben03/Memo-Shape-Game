package patterns.command;

import model.game.Game;
import model.shapes.Shape;

/**
 * Commande représentant l'ajout d'une forme par l'utilisateur.
 * Permet d'ajouter une forme au jeu et de revenir en arrière si besoin.
 */
public class AddShapeCommand implements Command {
    private Game game;
    private Shape shape;

    /**
     * Crée une commande d'ajout de forme dans un jeu donné.
     * @param game le modèle de jeu
     * @param shape la forme à ajouter
     */
    public AddShapeCommand(Game game, Shape shape) {
        this.game = game;
        this.shape = shape;
    }

    /**
     * Ajoute la forme au jeu.
     */
    public void execute() {
        game.addUserShape(shape);
    }

    /**
     * Supprime la forme ajoutée, annulant l'action.
     */
    public void undo() {
        game.getUserShapes().remove(shape);
    }
}
