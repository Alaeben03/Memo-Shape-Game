package patterns.state;

import java.awt.event.MouseEvent;
import javax.swing.*;
import model.shapes.RectangleShape;
import model.game.Game;
import patterns.command.AddShapeCommand;

/**
 * État de la souris permettant de dessiner un rectangle.
 * L'utilisateur choisit la taille et la couleur via des dialogues.
 */
public class DrawRectangleState implements MouseState {
    private Game game;

    /**
     * Initialise l'état avec une instance du jeu.
     * @param game le modèle de jeu
     */
    public DrawRectangleState(Game game) {
        this.game = game;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (game.isDrawingPhase()) {
            try {
                String wStr = JOptionPane.showInputDialog("Largeur du rectangle :");
                String hStr = JOptionPane.showInputDialog("Hauteur du rectangle :");
                if (wStr != null && hStr != null) {
                    int w = Integer.parseInt(wStr);
                    int h = Integer.parseInt(hStr);
                    String[] colors = {"Bleu", "Rouge", "Jaune", "Vert", "Orange", "Violet", "Noir"};
                    String choice = (String) JOptionPane.showInputDialog(
                        null, "Choisissez une couleur :", "Couleur",
                        JOptionPane.QUESTION_MESSAGE, null, colors, colors[0]);

                    if (choice != null) {
                        RectangleShape shape = new RectangleShape(e.getX(), e.getY(), w, h);
                        shape.setColor(getColorFromChoice(choice));
                        game.getMouseHandler().getUndoRedoManager()
                            .executeCommand(new AddShapeCommand(game, shape));
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Entrée invalide.");
            }
        }
    }

    /**
     * Convertit le nom de couleur en objet Color.
     */
    private java.awt.Color getColorFromChoice(String choice) {
        return switch (choice) {
            case "Rouge" -> java.awt.Color.RED;
            case "Jaune" -> java.awt.Color.YELLOW;
            case "Vert" -> java.awt.Color.GREEN;
            case "Orange" -> java.awt.Color.ORANGE;
            case "Violet" -> new java.awt.Color(128, 0, 128);
            case "Noir" -> java.awt.Color.BLACK;
            default -> java.awt.Color.BLUE;
        };
    }

    public void mouseDragged(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
}
