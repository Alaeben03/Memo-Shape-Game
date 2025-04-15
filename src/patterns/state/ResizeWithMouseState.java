package patterns.state;

import java.awt.event.MouseEvent;
import model.shapes.Shape;
import model.game.Game;

/**
 * État de la souris permettant un redimensionnement interactif à la souris.
 * L'utilisateur redimensionne une forme depuis son coin inférieur droit.
 */
public class ResizeWithMouseState implements MouseState {
    private Game game;
    private Shape selected;
    private int startX, startY;

    /**
     * Crée un état de redimensionnement interactif.
     */
    public ResizeWithMouseState(Game game) {
        this.game = game;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (Shape shape : game.getUserShapes()) {
            if (isOnBottomRightCorner(shape, e.getX(), e.getY())) {
                selected = shape;
                startX = e.getX();
                startY = e.getY();
                break;
            }
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (selected != null) {
            int newWidth = Math.max(10, e.getX() - selected.getX());
            int newHeight = Math.max(10, e.getY() - selected.getY());
            selected.resizeTo(newWidth, newHeight);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        selected = null;
    }

    /**
     * Vérifie si l'utilisateur a cliqué dans le coin inférieur droit de la forme.
     */
    private boolean isOnBottomRightCorner(Shape shape, int x, int y) {
        int cornerSize = 10;
        int sx = shape.getX() + shape.getWidth();
        int sy = shape.getY() + shape.getHeight();
        return x >= sx - cornerSize && x <= sx && y >= sy - cornerSize && y <= sy;
    }
}
