package patterns.state;

import java.awt.event.MouseEvent;
import model.shapes.Shape;
import model.game.Game;
import patterns.command.MoveShapeCommand;

/**
 * État de la souris pour déplacer une forme existante.
 */
public class MoveShapeState implements MouseState {
    private Game game;
    private Shape selected;
    private int offsetX, offsetY;
    private int startX, startY;

    /**
     * Crée un état de déplacement lié à une instance de jeu.
     */
    public MoveShapeState(Game game) {
        this.game = game;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (Shape shape : game.getUserShapes()) {
            if (shape.isInside(e.getX(), e.getY())) {
                selected = shape;
                startX = shape.getX();
                startY = shape.getY();
                offsetX = e.getX() - startX;
                offsetY = e.getY() - startY;
                break;
            }
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (selected != null) {
            int newX = e.getX() - offsetX;
            int newY = e.getY() - offsetY;
            selected.setPosition(newX, newY);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (selected != null) {
            int endX = selected.getX();
            int endY = selected.getY();
            game.getMouseHandler().getUndoRedoManager()
                .executeCommand(new MoveShapeCommand(selected, startX, startY, endX, endY));
            selected = null;
        }
    }
}
