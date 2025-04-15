package model.strategy;

import model.shapes.*;
import java.util.*;
import java.awt.Color;

/**
 * Générateur de formes pour le niveau facile.
 * Produit un petit nombre de formes simples et colorées.
 */
public class EasyShapeGenerator implements ShapeGenerator {
    private final Color[] COLORS = {
        Color.BLUE, Color.RED, Color.YELLOW, Color.GREEN,
        Color.ORANGE, new Color(128, 0, 128), Color.BLACK
    };
    private final Random rand = new Random();

    /**
     * Génère entre 4 et 6 formes de type rectangle, cercle ou triangle.
     * Les formes sont colorées et placées avec une légère organisation spatiale.
     * @return une liste de formes simples
     */
    @Override
    public List<Shape> generateShapes() {
        List<Shape> shapes = new ArrayList<>();
        int shapeCount = 4 + rand.nextInt(3); // 4 à 6

        int canvasWidth = 600;
        int canvasHeight = 400;
        int padding = 50;
        int cellWidth = canvasWidth / 3;
        int cellHeight = canvasHeight / 2;

        for (int i = 0; i < shapeCount; i++) {
            int col = i % 3;
            int row = i / 3;

            int x = padding + col * cellWidth + rand.nextInt(cellWidth - 100);
            int y = padding + row * cellHeight + rand.nextInt(cellHeight - 100);
            int w = 40 + rand.nextInt(60);
            int h = 40 + rand.nextInt(60);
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
