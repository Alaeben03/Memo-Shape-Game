package patterns.command;

import model.shapes.Shape;
import model.game.Game;

/**
 * Commande représentant la suppression d'une forme.
 * Permet de supprimer une forme du jeu et de l'annuler si besoin.
 */
public class DeleteShapeCommand implements Command {
    private Game game;
    private Shape shape;

    /**
     * Crée une commande pour supprimer une forme du jeu.
     * @param game le modèle de jeu
     * @param shape la forme à supprimer
     */
    public DeleteShapeCommand(Game game, Shape shape) {
        this.game = game;
        this.shape = shape;
    }

    /**
     * Supprime la forme du jeu.
     */
    public void execute() {
        game.getUserShapes().remove(shape);
    }

    /**
     * Réajoute la forme supprimée, annulant l'action.
     */
    public void undo() {
        game.addUserShape(shape);
    }
}
