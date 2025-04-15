package view;

import javax.swing.*;
import java.awt.*;
import model.game.Game;
import model.strategy.*;

/**
 * Menu principal du jeu permettant de configurer une nouvelle partie.
 * L'utilisateur choisit la difficulté, la stratégie de score et peut sélectionner un thème visuel.
 */
public class MainMenu extends JFrame {
    private JComboBox<String> difficultyBox;
    private JComboBox<String> strategyBox;
    private JButton startButton;

    /**
     * Crée l'interface de menu avec les options de configuration.
     */
    public MainMenu() {
        setTitle("Menu Principal");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10)); // 6 lignes maintenant

        JLabel title = new JLabel("Memo Shapes Game", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(title);

        difficultyBox = new JComboBox<>(new String[]{"Facile", "Moyen", "Difficile"});
        add(labeledPanel("Difficulté :", difficultyBox));

        strategyBox = new JComboBox<>(new String[]{"Exacte", "Approximative"});
        add(labeledPanel("Stratégie de score :", strategyBox));

        // Bouton démarrer
        startButton = new JButton("Jouer");
        startButton.addActionListener(e -> {
            Game game = new Game();

            String difficulty = (String) difficultyBox.getSelectedItem();
            ShapeGenerator generator = switch (difficulty) {
                case "Facile" -> new EasyShapeGenerator();
                case "Moyen" -> new MediumShapeGenerator();
                case "Difficile" -> new HardShapeGenerator();
                default -> new MediumShapeGenerator();
            };
            game.setShapeGenerator(generator);
            game.setTargetShapes(generator.generateShapes()); 
            String strategy = (String) strategyBox.getSelectedItem();
            ScoreStrategy scoreStrategy = strategy.equals("Exacte") ?
                new ExactMatchStrategy() : new ApproximateMatchStrategy();
            game.setScoreStrategy(scoreStrategy);

            setVisible(false);
            new GameUI(game);
        });
        add(startButton);

        // === Bouton Look & Feel
        JButton lookButton = new JButton("Choisir un thème");
        lookButton.addActionListener(e -> new LookAndFeelChooser(this));
        add(lookButton);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Crée un panneau contenant un label à gauche et un composant à droite.
     * @param labelText le texte du label
     * @param component le composant associé
     * @return un JPanel prêt à être inséré dans l'interface
     */
    private JPanel labeledPanel(String labelText, JComponent component) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel(labelText), BorderLayout.WEST);
        panel.add(component, BorderLayout.CENTER);
        return panel;
    }
}
