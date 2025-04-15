package model.shapes;

import java.awt.Graphics;

/**
 * Représente une forme rectangulaire.
 */
public class RectangleShape extends Shape {

    /**
     * Crée un rectangle aux coordonnées (x, y) avec largeur et hauteur données.
     * @param x position horizontale
     * @param y position verticale
     * @param width largeur du rectangle
     * @param height hauteur du rectangle
     */
    public RectangleShape(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    /**
     * Dessine le rectangle dans le contexte graphique.
     * @param g contexte graphique
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }
}
