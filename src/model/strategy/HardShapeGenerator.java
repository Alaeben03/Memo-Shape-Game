package model.strategy;

import model.shapes.*;
import java.util.*;
import java.awt.Color;

/**
 * Générateur de formes pour le niveau difficile.
 * Génère un grand nombre de formes avec une forte variabilité visuelle.
 */
public class HardShapeGenerator implements ShapeGenerator {
    private final Color[] COLORS = {
        Color.BLUE, Color.RED, Color.YELLOW, Color.GREEN,
        Color.ORANGE, new Color(128, 0, 128), Color.BLACK,
        new Color(100, 100, 255), new Color(255, 150, 150)
    };
    private final Random rand = new Random();

    /**
     * Génère entre 8 et 12 formes avec des couleurs variées et des tailles diversifiées.
     * Les formes sont placées de manière totalement aléatoire.
     * @return une liste de formes complexes
     */
    @Override
    public List<Shape> generateShapes() {
        List<Shape> shapes = new ArrayList<>();
        int shapeCount = 8 + rand.nextInt(5); // 8 à 12

        int canvasWidth = 600;
        int canvasHeight = 400;

        for (int i = 0; i < shapeCount; i++) {
            int x = rand.nextInt(canvasWidth - 60);
            int y = rand.nextInt(canvasHeight - 60);
            int w = 20 + rand.nextInt(80);
            int h = 20 + rand.nextInt(80);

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
     * Sélectionne une couleur aléatoire dans la palette étendue.
     * @return une couleur
     */
    private Color randomColor() {
        return COLORS[rand.nextInt(COLORS.length)];
    }
}
