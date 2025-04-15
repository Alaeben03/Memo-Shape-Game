package model.shapes;

import java.awt.Graphics;

/**
 * Représente une forme circulaire.
 */
public class CircleShape extends Shape {

    /**
     * Crée un cercle à la position (x, y) avec un diamètre donné.
     * @param x position horizontale
     * @param y position verticale
     * @param diameter diamètre du cercle
     */
    public CircleShape(int x, int y, int diameter) {
        super(x, y, diameter, diameter);
    }

    /**
     * Dessine le cercle sur le contexte graphique.
     * @param g contexte graphique
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, width, height);
    }
}
