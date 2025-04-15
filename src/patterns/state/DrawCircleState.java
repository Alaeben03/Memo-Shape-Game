package patterns.state;

import java.awt.event.MouseEvent;
import javax.swing.*;
import model.shapes.CircleShape;
import model.game.Game;
import patterns.command.AddShapeCommand;

/**
 * État de la souris permettant de dessiner un cercle.
 * L'utilisateur définit le rayon et la couleur via des dialogues.
 */
public class DrawCircleState implements MouseState {
    private Game game;

    /**
     * Initialise l'état avec une instance du jeu.
     * @param game le modèle de jeu
     */
    public DrawCircleState(Game game) {
        this.game = game;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (game.isDrawingPhase()) {
            try {
                String radiusStr = JOptionPane.showInputDialog("Rayon du cercle :");
                if (radiusStr != null) {
                    int r = Integer.parseInt(radiusStr);
                    String[] colors = {"Bleu", "Rouge", "Jaune", "Vert", "Orange", "Violet", "Noir"};
                    String choice = (String) JOptionPane.showInputDialog(
                        null, "Choisissez une couleur :", "Couleur",
                        JOptionPane.QUESTION_MESSAGE, null, colors, colors[0]);

                    if (choice != null) {
                        CircleShape shape = new CircleShape(e.getX(), e.getY(), r * 2);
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
     * Convertit un nom de couleur en objet Color.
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
