package patterns.state;

import java.awt.event.MouseEvent;
import javax.swing.*;
import model.shapes.Shape;
import model.shapes.RectangleShape;
import model.shapes.CircleShape;
import model.game.Game;

/**
 * État de la souris pour redimensionner une forme via un dialogue.
 * Ne permet pas le redimensionnement interactif (à la souris).
 */
public class ResizeShapeState implements MouseState {
    private Game game;

    /**
     * Initialise l'état avec une instance du jeu.
     */
    public ResizeShapeState(Game game) {
        this.game = game;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (int i = 0; i < game.getUserShapes().size(); i++) {
            Shape shape = game.getUserShapes().get(i);
            if (shape.isInside(e.getX(), e.getY())) {
                try {
                    if (shape instanceof RectangleShape) {
                        String wStr = JOptionPane.showInputDialog("Nouvelle largeur :");
                        String hStr = JOptionPane.showInputDialog("Nouvelle hauteur :");
                        if (wStr != null && hStr != null) {
                            int w = Integer.parseInt(wStr);
                            int h = Integer.parseInt(hStr);
                            shape = new RectangleShape(shape.getX(), shape.getY(), w, h);
                            game.getUserShapes().set(i, shape);
                        }
                    } else if (shape instanceof CircleShape) {
                        String rStr = JOptionPane.showInputDialog("Nouveau rayon :");
                        if (rStr != null) {
                            int r = Integer.parseInt(rStr);
                            shape = new CircleShape(shape.getX(), shape.getY(), r * 2);
                            game.getUserShapes().set(i, shape);
                        }
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Entrée invalide.");
                }
                break;
            }
        }
    }

    public void mouseDragged(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
}
