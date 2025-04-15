package patterns.state;

import java.awt.event.MouseEvent;
import model.shapes.Shape;
import model.game.Game;
import patterns.command.DeleteShapeCommand;

/**
 * État de la souris pour supprimer une forme du dessin.
 * Un clic sur une forme déclenche sa suppression via une commande.
 */
public class DeleteShapeState implements MouseState {
    private Game game;

    /**
     * Initialise l'état avec une instance du jeu.
     * @param game le modèle de jeu
     */
    public DeleteShapeState(Game game) {
        this.game = game;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (Shape shape : game.getUserShapes()) {
            if (shape.isInside(e.getX(), e.getY())) {
                game.getMouseHandler().getUndoRedoManager()
                    .executeCommand(new DeleteShapeCommand(game, shape));
                break;
            }
        }
    }

    public void mouseDragged(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
}
