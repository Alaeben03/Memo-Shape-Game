package model.shapes;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Classe abstraite représentant une forme géométrique.
 * Fournit les propriétés communes comme la position, la taille et la couleur,
 * ainsi que des méthodes utilitaires de dessin et manipulation.
 */
public abstract class Shape {
    protected int x, y, width, height;
    protected Color color = Color.BLACK;

    /**
     * Constructeur d'une forme avec position et dimensions.
     * @param x position horizontale
     * @param y position verticale
     * @param width largeur de la forme
     * @param height hauteur de la forme
     */
    public Shape(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Méthode abstraite à implémenter pour dessiner la forme.
     * @param g contexte graphique
     */
    public abstract void draw(Graphics g);

    /**
     * Vérifie si un point donné est à l'intérieur de la forme.
     * Par défaut, teste dans le rectangle englobant.
     * @param px abscisse du point
     * @param py ordonnée du point
     * @return true si le point est dans les limites
     */
    public boolean isInside(int px, int py) {
        return px >= x && px <= x + width && py >= y && py <= y + height;
    }

    /**
     * Déplace la forme à une nouvelle position.
     * @param newX nouvelle position x
     * @param newY nouvelle position y
     */
    public void setPosition(int newX, int newY) {
        this.x = newX;
        this.y = newY;
    }

    /**
     * Redimensionne la forme.
     * @param width nouvelle largeur
     * @param height nouvelle hauteur
     */
    public void resizeTo(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Modifie la couleur de la forme.
     * @param color nouvelle couleur
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Récupère la couleur actuelle de la forme.
     * @return couleur
     */
    public Color getColor() {
        return color;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
