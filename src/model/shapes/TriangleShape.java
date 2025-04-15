package model.shapes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;

/**
 * Représente une forme triangulaire dessinée dans un rectangle donné.
 */
public class TriangleShape extends Shape {

    /**
     * Crée un triangle inscrit dans un rectangle donné.
     * @param x position horizontale
     * @param y position verticale
     * @param width largeur du triangle (rectangle englobant)
     * @param height hauteur du triangle (rectangle englobant)
     */
    public TriangleShape(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    /**
     * Dessine le triangle sur le contexte graphique.
     * @param g contexte graphique
     */
    @Override
    public void draw(Graphics g) {
        int[] xPoints = { x + width / 2, x, x + width };
        int[] yPoints = { y, y + height, y + height };

        Polygon triangle = new Polygon(xPoints, yPoints, 3);

        g.setColor(color);
        g.fillPolygon(triangle);
    }

    /**
     * Détermine si un point est à l'intérieur du triangle.
     * @param px abscisse du point
     * @param py ordonnée du point
     * @return true si le point est dans le triangle
     */
    @Override
    public boolean isInside(int px, int py) {
        int[] xPoints = { x + width / 2, x, x + width };
        int[] yPoints = { y, y + height, y + height };
        Polygon triangle = new Polygon(xPoints, yPoints, 3);
        return triangle.contains(px, py);
    }
}
