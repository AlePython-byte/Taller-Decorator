package ui;

import hero.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class GameFrame extends JFrame {

    private final JTextField nameField;
    private final JCheckBox swordBox;
    private final JCheckBox armorBox;
    private final JCheckBox shieldBox;
    private final JCheckBox fireBox;
    private final JCheckBox lightningBox;
    private final JCheckBox blessingBox;

    private final GamePanel gamePanel;
    private final EquipmentPanel equipmentPanel;

    public GameFrame() {
        setTitle("Decorator RPG 2D");
        setSize(1400, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        gamePanel = new GamePanel();
        equipmentPanel = new EquipmentPanel();

        JPanel sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(260, 760));
        sidePanel.setBackground(new Color(245, 247, 250));
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel title = new JLabel("Hero Builder");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel nameLabel = new JLabel("Hero Name");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        nameField = new JTextField("Ares");
        nameField.setMaximumSize(new Dimension(220, 32));
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel equipmentLabel = new JLabel("Equipment, Powers and Buffs");
        equipmentLabel.setFont(new Font("Arial", Font.BOLD, 14));
        equipmentLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        swordBox = new JCheckBox("Steel Sword");
        armorBox = new JCheckBox("Guardian Armor");
        shieldBox = new JCheckBox("Magic Shield");
        fireBox = new JCheckBox("Fire Power");
        lightningBox = new JCheckBox("Lightning Power");
        blessingBox = new JCheckBox("Blessing Buff");

        styleCheckBox(swordBox);
        styleCheckBox(armorBox);
        styleCheckBox(shieldBox);
        styleCheckBox(fireBox);
        styleCheckBox(lightningBox);
        styleCheckBox(blessingBox);

        JButton applyButton = new JButton("Apply Build");
        JButton battleButton = new JButton("Start Battle");
        JButton resetButton = new JButton("Reset");

        styleButton(applyButton, new Color(52, 152, 219));
        styleButton(battleButton, new Color(46, 204, 113));
        styleButton(resetButton, new Color(155, 89, 182));

        applyButton.addActionListener(e -> applyBuild());
        battleButton.addActionListener(e -> startBattle());
        resetButton.addActionListener(e -> resetPreview());

        sidePanel.add(title);
        sidePanel.add(Box.createVerticalStrut(20));
        sidePanel.add(nameLabel);
        sidePanel.add(Box.createVerticalStrut(6));
        sidePanel.add(nameField);
        sidePanel.add(Box.createVerticalStrut(18));
        sidePanel.add(equipmentLabel);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(swordBox);
        sidePanel.add(armorBox);
        sidePanel.add(shieldBox);
        sidePanel.add(fireBox);
        sidePanel.add(lightningBox);
        sidePanel.add(blessingBox);
        sidePanel.add(Box.createVerticalStrut(20));
        sidePanel.add(applyButton);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(battleButton);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(resetButton);

        add(sidePanel, BorderLayout.WEST);
        add(gamePanel, BorderLayout.CENTER);
        add(equipmentPanel, BorderLayout.EAST);

        Hero initialHero = buildHero();
        gamePanel.resetScene(initialHero);
        equipmentPanel.setHero(initialHero);
    }

    private void applyBuild() {
        Hero hero = buildHero();
        gamePanel.resetScene(hero);
        equipmentPanel.setHero(hero);
    }

    private void startBattle() {
        Hero hero = buildHero();
        gamePanel.startBattle(hero);
        equipmentPanel.setHero(hero);
    }

    private void resetPreview() {
        Hero hero = buildHero();
        gamePanel.resetScene(hero);
        equipmentPanel.setHero(hero);
    }

    private void styleCheckBox(JCheckBox checkBox) {
        checkBox.setBackground(new Color(245, 247, 250));
        checkBox.setFont(new Font("Arial", Font.PLAIN, 14));
        checkBox.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setMaximumSize(new Dimension(220, 38));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private Hero buildHero() {
        Hero hero = new BaseHero(nameField.getText());

        if (swordBox.isSelected()) {
            hero = new SwordDecorator(hero);
        }
        if (armorBox.isSelected()) {
            hero = new ArmorDecorator(hero);
        }
        if (shieldBox.isSelected()) {
            hero = new ShieldDecorator(hero);
        }
        if (fireBox.isSelected()) {
            hero = new FirePowerDecorator(hero);
        }
        if (lightningBox.isSelected()) {
            hero = new LightningPowerDecorator(hero);
        }
        if (blessingBox.isSelected()) {
            hero = new BlessingBuffDecorator(hero);
        }

        return hero;
    }
}