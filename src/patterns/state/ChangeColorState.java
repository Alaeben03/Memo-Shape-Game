package patterns.state;

import java.awt.Color;
import java.awt.event.MouseEvent;
import javax.swing.*;
import model.game.Game;
import model.shapes.Shape;

/**
 * État de la souris pour changer la couleur d'une forme.
 * L'utilisateur clique sur une forme et sélectionne une nouvelle couleur.
 */
public class ChangeColorState implements MouseState {
    private Game game;

    /**
     * Initialise l'état avec le jeu en cours.
     * @param game le modèle de jeu
     */
    public ChangeColorState(Game game) {
        this.game = game;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (Shape shape : game.getUserShapes()) {
            if (shape.isInside(e.getX(), e.getY())) {
                String[] colors = {"Bleu", "Rouge", "Jaune", "Vert", "Orange", "Violet", "Noir"};
                String choice = (String) JOptionPane.showInputDialog(
                    null,
                    "Choisissez une nouvelle couleur :",
                    "Changer couleur",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    colors,
                    colors[0]
                );

                if (choice != null) {
                    shape.setColor(getColorFromChoice(choice));
                }
                break;
            }
        }
    }

    /**
     * Convertit le nom de la couleur choisie en objet Color.
     */
    private Color getColorFromChoice(String choice) {
        return switch (choice) {
            case "Rouge" -> Color.RED;
            case "Jaune" -> Color.YELLOW;
            case "Vert" -> Color.GREEN;
            case "Orange" -> Color.ORANGE;
            case "Violet" -> new Color(128, 0, 128);
            case "Noir" -> Color.BLACK;
            default -> Color.BLUE;
        };
    }

    public void mouseDragged(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
}
