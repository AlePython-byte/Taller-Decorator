package ui;

import hero.BaseHero;
import hero.Hero;
import javax.swing.JPanel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class EquipmentPanel extends JPanel {
    private Hero hero;

    public EquipmentPanel() {
        this.hero = new BaseHero("Ares");
    }

    public void setHero(Hero hero) {
        this.hero = hero;
        repaint();
    }
}