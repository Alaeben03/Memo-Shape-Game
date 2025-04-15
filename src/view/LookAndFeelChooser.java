package view;

import javax.swing.*;
import java.awt.*;
import java.util.Map;
import patterns.factory.LookAndFeelManager;
import patterns.factory.LookAndFeelFactory;

/**
 * Fenêtre permettant à l'utilisateur de choisir un thème visuel (Look & Feel).
 */
public class LookAndFeelChooser extends JFrame {
    private ButtonGroup radioGroup;
    private Map<String, LookAndFeelFactory> lookMap;

    /**
     * Crée une fenêtre pour sélectionner un Look & Feel et l'appliquer.
     * @param targetFrameToUpdate la fenêtre à rafraîchir visuellement
     */
    public LookAndFeelChooser(JFrame targetFrameToUpdate) {
        setTitle("Choisir un thème");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel label = new JLabel("Choisissez un style :", SwingConstants.CENTER);
        add(label, BorderLayout.NORTH);

        lookMap = LookAndFeelManager.getAvailableLookAndFeels();
        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));

        radioGroup = new ButtonGroup();
        for (String name : lookMap.keySet()) {
            JRadioButton radio = new JRadioButton(name);
            radio.setActionCommand(name);
            radioGroup.add(radio);
            radioPanel.add(radio);
        }

        // Sélectionne par défaut le premier bouton
        if (radioPanel.getComponentCount() > 0) {
            ((JRadioButton) radioPanel.getComponent(0)).setSelected(true);
        }

        add(radioPanel, BorderLayout.CENTER);

        JButton applyButton = new JButton("Appliquer");
        applyButton.addActionListener(e -> {
            String selected = radioGroup.getSelection().getActionCommand();
            LookAndFeelManager.apply(selected);
            if (targetFrameToUpdate != null) {
                SwingUtilities.updateComponentTreeUI(targetFrameToUpdate);
            }
            SwingUtilities.updateComponentTreeUI(this);
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(applyButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
