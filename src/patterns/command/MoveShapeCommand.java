package patterns.command;

import model.shapes.Shape;

/**
 * Commande représentant le déplacement d'une forme.
 * Enregistre les anciennes et nouvelles positions pour permettre annulation/rétablissement.
 */
public class MoveShapeCommand implements Command {
    private Shape shape;
    private int oldX, oldY;
    private int newX, newY;

    /**
     * Crée une commande de déplacement d'une forme.
     * @param shape la forme déplacée
     * @param oldX ancienne position X
     * @param oldY ancienne position Y
     * @param newX nouvelle position X
     * @param newY nouvelle position Y
     */
    public MoveShapeCommand(Shape shape, int oldX, int oldY, int newX, int newY) {
        this.shape = shape;
        this.oldX = oldX;
        this.oldY = oldY;
        this.newX = newX;
        this.newY = newY;
    }

    /**
     * Déplace la forme à sa nouvelle position.
     */
    public void execute() {
        shape.setPosition(newX, newY);
    }

    /**
     * Replace la forme à sa position initiale.
     */
    public void undo() {
        shape.setPosition(oldX, oldY);
    }
}
