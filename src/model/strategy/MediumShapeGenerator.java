package model.strategy;

import model.shapes.*;
import java.util.*;
import java.awt.Color;

/**
 * Générateur de formes pour le niveau moyen.
 * Produit un nombre modéré de formes avec un peu plus de variabilité.
 */
public class MediumShapeGenerator implements ShapeGenerator {
    private final Color[] COLORS = {
        Color.BLUE, Color.RED, Color.YELLOW, Color.GREEN,
        Color.ORANGE, new Color(128, 0, 128), Color.BLACK
    };
    private final Random rand = new Random();

    /**
     * Génère entre 6 et 8 formes de différents types, tailles et couleurs.
     * Les formes sont réparties aléatoirement sur la zone de dessin.
     * @return une liste de formes de difficulté moyenne
     */
    @Override
    public List<Shape> generateShapes() {
        List<Shape> shapes = new ArrayList<>();
        int shapeCount = 6 + rand.nextInt(3); // 6 à 8

        int canvasWidth = 600;
        int canvasHeight = 400;

        for (int i = 0; i < shapeCount; i++) {
            int x = rand.nextInt(canvasWidth - 100);
            int y = rand.nextInt(canvasHeight - 100);
            int w = 30 + rand.nextInt(70);
            int h = 30 + rand.nextInt(70);
            Color color = randomColor();

            Shape shape = switch (rand.nextInt(3)) {
                case 0 -> new RectangleShape(x, y, w, h);
                case 1 -> new CircleShape(x, y, Math.min(w, h));
                default -> new TriangleShape(x, y, w, h);
            };

            shape.setColor(color);
            shapes.add(shape);
        }

        return shapes;
    }

    /**
     * Sélectionne une couleur aléatoire dans la palette prédéfinie.
     * @return une couleur
     */
    private Color randomColor() {
        return COLORS[rand.nextInt(COLORS.length)];
    }
}
