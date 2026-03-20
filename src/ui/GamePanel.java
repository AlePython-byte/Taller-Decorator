package ui;

import battle.BattleEngine;
import battle.BattleEvent;
import battle.Enemy;
import hero.BaseHero;
import hero.Hero;

import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

public class GamePanel extends JPanel {

    private Hero previewHero;
    private BattleEngine engine;

    private final Timer timer;
    private final List<String> logLines;

    private boolean battleRunning;
    private int actionCounter;

    private int heroAttackTicks;
    private int enemyAttackTicks;
    private int heroFlashTicks;
    private int enemyFlashTicks;

    private double idlePhase;

    public GamePanel() {
        this.previewHero = new BaseHero("Don Chato");
        this.logLines = new ArrayList<>();
        this.timer = new Timer(16, e -> onTick());

        setBackground(new Color(18, 24, 38));
        resetScene(previewHero);
    }

    public void resetScene(Hero hero) {
        this.previewHero = hero;
        this.engine = null;
        this.battleRunning = false;
        this.actionCounter = 0;
        this.heroAttackTicks = 0;
        this.enemyAttackTicks = 0;
        this.heroFlashTicks = 0;
        this.enemyFlashTicks = 0;
        this.idlePhase = 0;
        this.logLines.clear();

        addLog("Build ready.");
        addLog("Press Start Battle.");
        timer.stop();
        repaint();
    }

    public void startBattle(Hero hero) {
        this.previewHero = hero;
        this.engine = new BattleEngine(hero);
        this.battleRunning = true;
        this.actionCounter = 0;
        this.heroAttackTicks = 0;
        this.enemyAttackTicks = 0;
        this.heroFlashTicks = 0;
        this.enemyFlashTicks = 0;
        this.idlePhase = 0;
        this.logLines.clear();

        addLog("Battle started against " + engine.getEnemy().getName() + ".");
        addLog("Hero build: " + hero.getDescription());
        timer.start();
        repaint();
    }

    private void onTick() {
        idlePhase += 0.08;

        if (heroAttackTicks > 0) {
            heroAttackTicks--;
        }
        if (enemyAttackTicks > 0) {
            enemyAttackTicks--;
        }
        if (heroFlashTicks > 0) {
            heroFlashTicks--;
        }
        if (enemyFlashTicks > 0) {
            enemyFlashTicks--;
        }

        if (battleRunning && engine != null) {
            actionCounter++;

            if (actionCounter >= 44 && heroAttackTicks == 0 && enemyAttackTicks == 0) {
                actionCounter = 0;

                BattleEvent event = engine.nextTurn();
                addLog(event.getMessage());

                if (event.isHeroAttacked()) {
                    heroAttackTicks = 22;
                    enemyFlashTicks = 12;
                } else {
                    enemyAttackTicks = 22;
                    heroFlashTicks = 12;
                }

                if (event.isBattleFinished()) {
                    addLog("Winner: " + event.getWinner());
                    battleRunning = false;
                }
            }
        }

        if (!battleRunning && heroAttackTicks == 0 && enemyAttackTicks == 0
                && heroFlashTicks == 0 && enemyFlashTicks == 0) {
            timer.stop();
        }

        repaint();
    }

    private void addLog(String text) {
        logLines.add(0, text);
        if (logLines.size() > 8) {
            logLines.remove(logLines.size() - 1);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Hero hero = previewHero;
        Enemy enemy;
        int heroHp;
        int enemyHp;

        if (engine != null) {
            enemy = engine.getEnemy();
            heroHp = engine.getHeroCurrentHealth();
            enemyHp = engine.getEnemyCurrentHealth();
        } else {
            enemy = new Enemy("Training Dummy", 90, 10, 3);
            heroHp = hero.getMaxHealth();
            enemyHp = enemy.getMaxHealth();
        }

        drawBackground(g2);
        drawTopCards(g2, hero, enemy, heroHp, enemyHp);
        drawArena(g2);
        drawCharacters(g2, hero, enemy);
    }

    private void drawBackground(Graphics2D g2) {
        GradientPaint sky = new GradientPaint(
                0, 0, new Color(28, 40, 69),
                0, getHeight(), new Color(11, 20, 43)
        );
        g2.setPaint(sky);
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(new Color(255, 255, 255, 30));
        g2.fillOval(getWidth() - 120, 35, 55, 55);

        g2.setColor(new Color(255, 255, 255, 18));
        g2.fillOval(70, 40, 110, 28);
        g2.fillOval(220, 70, 125, 30);
        g2.fillOval(450, 50, 130, 28);
    }

    private void drawTopCards(Graphics2D g2, Hero hero, Enemy enemy, int heroHp, int enemyHp) {
        int margin = 24;
        int gap = 70;

        int logWidth = Math.max(280, getWidth() / 3);
        int infoWidth = getWidth() - margin - margin - gap - logWidth;

        int infoX = margin;
        int infoY = 22;
        int infoH = 175;

        int logX = infoX + infoWidth + gap;
        int logY = 34;
        int logH = 230;

        drawCard(g2, infoX, infoY, infoWidth, infoH);
        drawCard(g2, logX, logY, logWidth, logH);

        drawInfoCard(g2, infoX, infoY, infoWidth, infoH, hero, enemy, heroHp, enemyHp);
        drawLogCard(g2, logX, logY, logWidth, logH);
    }

    private void drawCard(Graphics2D g2, int x, int y, int w, int h) {
        g2.setColor(new Color(255, 255, 255, 26));
        g2.fillRoundRect(x, y, w, h, 24, 24);

        g2.setColor(new Color(255, 255, 255, 40));
        g2.drawRoundRect(x, y, w, h, 24, 24);
    }

    private void drawInfoCard(Graphics2D g2, int x, int y, int w, int h, Hero hero, Enemy enemy, int heroHp, int enemyHp) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 22));
        g2.drawString("Decorator RPG Battle", x + 18, y + 32);

        g2.setFont(new Font("Arial", Font.PLAIN, 14));
        g2.drawString("Hero: " + hero.getName(), x + 18, y + 60);

        g2.drawString("ATK: " + hero.getAttack() + "   DEF: " + hero.getDefense() + "   HP: " + hero.getMaxHealth(), x + 18, y + 122);
        g2.drawString("Enemy: " + enemy.getName(), x + 18, y + 144);

        g2.setFont(new Font("Arial", Font.PLAIN, 13));
        drawWrappedText(g2, "Build: " + hero.getDescription(), x + 18, y + 84, w - 36, 18, 2);

        int barY = y + h - 28;
        drawMiniHealthBar(g2, x + 18, barY, w / 2 - 32, heroHp, hero.getMaxHealth(), new Color(57, 211, 92));
        drawMiniHealthBar(g2, x + w / 2 + 10, barY, w / 2 - 32, enemyHp, enemy.getMaxHealth(), new Color(243, 101, 101));
    }

    private void drawMiniHealthBar(Graphics2D g2, int x, int y, int width, int current, int max, Color fill) {
        g2.setColor(new Color(0, 0, 0, 70));
        g2.fillRoundRect(x, y, width, 12, 10, 10);

        int filled = (int) ((current / (double) max) * width);
        g2.setColor(fill);
        g2.fillRoundRect(x, y, filled, 12, 10, 10);

        g2.setColor(new Color(255, 255, 255, 90));
        g2.drawRoundRect(x, y, width, 12, 10, 10);
    }

    private void drawLogCard(Graphics2D g2, int x, int y, int w, int h) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("Battle Log", x + 18, y + 30);

        g2.setFont(new Font("Arial", Font.PLAIN, 13));
        int currentY = y + 58;

        for (String line : logLines) {
            List<String> wrapped = wrapText(g2, "- " + line, w - 30);
            for (String part : wrapped) {
                if (currentY > y + h - 18) {
                    return;
                }
                g2.drawString(part, x + 15, currentY);
                currentY += 18;
            }
            currentY += 3;
        }
    }

    private List<String> wrapText(Graphics2D g2, String text, int maxWidth) {
        List<String> lines = new ArrayList<>();
        FontMetrics fm = g2.getFontMetrics();

        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();

        for (String word : words) {
            String test = line.length() == 0 ? word : line + " " + word;
            if (fm.stringWidth(test) <= maxWidth) {
                line = new StringBuilder(test);
            } else {
                lines.add(line.toString());
                line = new StringBuilder(word);
            }
        }

        if (!line.isEmpty()) {
            lines.add(line.toString());
        }

        return lines;
    }

    private void drawWrappedText(Graphics2D g2, String text, int x, int y, int maxWidth, int lineHeight, int maxLines) {
        List<String> wrapped = wrapText(g2, text, maxWidth);
        int count = 0;

        for (String line : wrapped) {
            g2.drawString(line, x, y + count * lineHeight);
            count++;
            if (count >= maxLines) {
                break;
            }
        }
    }

    private void drawArena(Graphics2D g2) {
        int groundY = getHeight() - 185;

        GradientPaint grass = new GradientPaint(
                0, groundY, new Color(52, 122, 70),
                0, getHeight(), new Color(24, 72, 42)
        );
        g2.setPaint(grass);
        g2.fillRect(0, groundY, getWidth(), 185);

        g2.setColor(new Color(110, 76, 44));
        g2.fillRect(0, groundY + 40, getWidth(), 24);

        g2.setColor(new Color(0, 0, 0, 40));
        g2.fillOval(120, groundY + 85, 250, 42);
        g2.fillOval(getWidth() - 370, groundY + 85, 250, 42);
    }

    private void drawCharacters(Graphics2D g2, Hero hero, Enemy enemy) {
        int baseY = getHeight() - 350;

        int heroBaseX = 150;
        int enemyBaseX = getWidth() - 290;

        int heroOffset = computeAttackOffset(heroAttackTicks, 48);
        int enemyOffset = computeAttackOffset(enemyAttackTicks, -48);

        int heroBob = (int) (Math.sin(idlePhase) * 4);
        int enemyBob = (int) (Math.sin(idlePhase + 1.2) * 4);

        drawHero(g2, heroBaseX + heroOffset, baseY + heroBob, hero, heroFlashTicks > 0);
        drawEnemy(g2, enemyBaseX + enemyOffset, baseY + enemyBob, enemy, enemyFlashTicks > 0);

        if (heroAttackTicks > 10) {
            drawSlashEffect(g2, heroBaseX + heroOffset + 120, baseY + 80, true);
        }
        if (enemyAttackTicks > 10) {
            drawSlashEffect(g2, enemyBaseX + enemyOffset - 20, baseY + 85, false);
        }
    }

    private int computeAttackOffset(int ticks, int distance) {
        if (ticks <= 0) {
            return 0;
        }

        int total = 22;
        int elapsed = total - ticks;

        if (elapsed <= 11) {
            double progress = Math.sin((elapsed / 11.0) * (Math.PI / 2));
            return (int) (distance * progress);
        } else {
            double progress = Math.cos(((elapsed - 11) / 11.0) * (Math.PI / 2));
            return (int) (distance * progress);
        }
    }

    private void drawHero(Graphics2D g2, int x, int y, Hero hero, boolean flashing) {
        String description = hero.getDescription();

        boolean hasSword = description.contains("Steel Sword");
        boolean hasArmor = description.contains("Guardian Armor");
        boolean hasShield = description.contains("Magic Shield");
        boolean hasFire = description.contains("Fire Power");
        boolean hasLightning = description.contains("Lightning Power");
        boolean hasBlessing = description.contains("Blessing Buff");

        if (hasFire) {
            drawFireAura(g2, x + 70, y + 70);
        }
        if (hasLightning) {
            drawLightningAura(g2, x + 70, y + 70);
        }
        if (hasBlessing) {
            drawBlessingAura(g2, x + 70, y + 15);
        }

        Color skin = new Color(236, 198, 164);
        Color suit = flashing ? new Color(255, 216, 120) : new Color(56, 149, 255);
        Color cape = new Color(20, 55, 115);
        Color armor = new Color(146, 158, 176);
        Color boots = new Color(35, 40, 58);

        g2.setColor(new Color(0, 0, 0, 45));
        g2.fillOval(x + 18, y + 150, 95, 20);

        g2.setColor(cape);
        Polygon capeShape = new Polygon();
        capeShape.addPoint(x + 45, y + 52);
        capeShape.addPoint(x + 20, y + 115);
        capeShape.addPoint(x + 54, y + 132);
        capeShape.addPoint(x + 86, y + 110);
        capeShape.addPoint(x + 74, y + 54);
        g2.fillPolygon(capeShape);

        g2.setColor(skin);
        g2.fillOval(x + 44, y + 8, 34, 36);

        g2.setColor(new Color(42, 34, 34));
        g2.fillArc(x + 42, y + 5, 38, 20, 0, 180);

        g2.setColor(suit);
        g2.fillRoundRect(x + 42, y + 46, 38, 56, 14, 14);

        if (hasArmor) {
            g2.setColor(armor);
            g2.fillRoundRect(x + 36, y + 44, 50, 34, 12, 12);
            g2.setColor(new Color(230, 236, 245));
            g2.drawLine(x + 61, y + 47, x + 61, y + 75);
        }

        g2.setColor(suit);
        g2.fillRoundRect(x + 18, y + 54, 18, 44, 10, 10);
        g2.fillRoundRect(x + 86, y + 54, 18, 44, 10, 10);

        g2.setColor(skin);
        g2.fillRoundRect(x + 18, y + 92, 16, 18, 8, 8);
        g2.fillRoundRect(x + 88, y + 92, 16, 18, 8, 8);

        g2.setColor(suit);
        g2.fillRoundRect(x + 46, y + 100, 14, 46, 10, 10);
        g2.fillRoundRect(x + 63, y + 100, 14, 46, 10, 10);

        g2.setColor(boots);
        g2.fillRoundRect(x + 43, y + 142, 20, 10, 8, 8);
        g2.fillRoundRect(x + 61, y + 142, 20, 10, 8, 8);

        g2.setColor(Color.WHITE);
        g2.fillOval(x + 54, y + 20, 4, 4);
        g2.fillOval(x + 65, y + 20, 4, 4);

        if (hasSword) {
            drawSword(g2, x + 2, y + 60);
        }

        if (hasShield) {
            drawShield(g2, x + 102, y + 62, flashing);
        }

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 15));
        g2.drawString(hero.getName(), x + 28, y - 10);
    }

    private void drawEnemy(Graphics2D g2, int x, int y, Enemy enemy, boolean flashing) {
        Color skin = new Color(172, 126, 96);
        Color armor = flashing ? new Color(255, 172, 172) : new Color(191, 58, 58);
        Color dark = new Color(44, 36, 36);

        g2.setColor(new Color(0, 0, 0, 45));
        g2.fillOval(x + 18, y + 150, 95, 20);

        g2.setColor(dark);
        g2.fillOval(x + 42, y + 10, 38, 36);

        Polygon hornLeft = new Polygon();
        hornLeft.addPoint(x + 48, y + 10);
        hornLeft.addPoint(x + 38, y - 6);
        hornLeft.addPoint(x + 54, y + 8);
        g2.fillPolygon(hornLeft);

        Polygon hornRight = new Polygon();
        hornRight.addPoint(x + 76, y + 10);
        hornRight.addPoint(x + 86, y - 6);
        hornRight.addPoint(x + 70, y + 8);
        g2.fillPolygon(hornRight);

        g2.setColor(skin);
        g2.fillOval(x + 45, y + 14, 32, 30);

        g2.setColor(armor);
        g2.fillRoundRect(x + 38, y + 48, 46, 60, 14, 14);

        g2.setColor(dark);
        g2.fillRoundRect(x + 30, y + 44, 62, 24, 12, 12);

        g2.setColor(armor);
        g2.fillRoundRect(x + 16, y + 58, 18, 46, 10, 10);
        g2.fillRoundRect(x + 88, y + 58, 18, 46, 10, 10);

        g2.setColor(skin);
        g2.fillRoundRect(x + 16, y + 95, 16, 18, 8, 8);
        g2.fillRoundRect(x + 90, y + 95, 16, 18, 8, 8);

        g2.setColor(armor);
        g2.fillRoundRect(x + 42, y + 108, 16, 40, 10, 10);
        g2.fillRoundRect(x + 64, y + 108, 16, 40, 10, 10);

        g2.setColor(dark);
        g2.fillRoundRect(x + 40, y + 144, 20, 10, 8, 8);
        g2.fillRoundRect(x + 62, y + 144, 20, 10, 8, 8);

        g2.setColor(new Color(255, 90, 90));
        g2.fillOval(x + 53, y + 24, 5, 5);
        g2.fillOval(x + 65, y + 24, 5, 5);

        drawAxe(g2, x + 103, y + 62);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 15));
        g2.drawString(enemy.getName(), x + 4, y - 10);
    }

    private void drawSword(Graphics2D g2, int x, int y) {
        g2.setColor(new Color(232, 238, 245));
        g2.fillRoundRect(x + 8, y, 8, 42, 8, 8);

        g2.setColor(new Color(130, 90, 52));
        g2.fillRoundRect(x + 9, y + 40, 6, 14, 6, 6);

        g2.setColor(new Color(186, 152, 82));
        g2.fillRoundRect(x + 2, y + 36, 20, 6, 6, 6);
    }

    private void drawShield(Graphics2D g2, int x, int y, boolean flashing) {
        Color shieldColor = flashing ? new Color(195, 236, 255) : new Color(105, 178, 255);

        int[] xs = {x + 12, x + 30, x + 26, x + 12, x - 2, x - 6};
        int[] ys = {y, y + 10, y + 34, y + 48, y + 34, y + 10};

        g2.setColor(shieldColor);
        g2.fillPolygon(xs, ys, xs.length);

        g2.setColor(Color.WHITE);
        g2.drawPolygon(xs, ys, xs.length);
        g2.drawLine(x + 12, y + 4, x + 12, y + 42);
    }

    private void drawAxe(Graphics2D g2, int x, int y) {
        g2.setColor(new Color(120, 85, 55));
        g2.fillRoundRect(x, y, 8, 50, 6, 6);

        Polygon blade = new Polygon();
        blade.addPoint(x + 8, y + 4);
        blade.addPoint(x + 26, y + 12);
        blade.addPoint(x + 12, y + 28);
        blade.addPoint(x + 8, y + 20);
        g2.setColor(new Color(218, 224, 232));
        g2.fillPolygon(blade);
    }

    private void drawSlashEffect(Graphics2D g2, int x, int y, boolean heroSlash) {
        g2.setStroke(new BasicStroke(4f));
        if (heroSlash) {
            g2.setColor(new Color(255, 255, 255, 150));
            g2.drawArc(x - 10, y - 20, 52, 38, 300, 90);
            g2.setColor(new Color(120, 220, 255, 120));
            g2.drawArc(x - 4, y - 14, 40, 28, 300, 90);
        } else {
            g2.setColor(new Color(255, 160, 160, 150));
            g2.drawArc(x - 22, y - 10, 52, 38, 120, 90);
            g2.setColor(new Color(255, 210, 120, 110));
            g2.drawArc(x - 16, y - 4, 40, 28, 120, 90);
        }
    }

    private void drawFireAura(Graphics2D g2, int cx, int cy) {
        g2.setColor(new Color(255, 120, 70, 70));
        g2.fillOval(cx - 40, cy - 54, 80, 100);

        g2.setColor(new Color(255, 190, 70, 75));
        g2.fillOval(cx - 28, cy - 44, 56, 82);
    }

    private void drawLightningAura(Graphics2D g2, int cx, int cy) {
        g2.setStroke(new BasicStroke(3f));
        g2.setColor(new Color(255, 246, 130, 180));

        g2.drawLine(cx - 32, cy - 28, cx - 20, cy - 6);
        g2.drawLine(cx - 20, cy - 6, cx - 30, cy + 8);

        g2.drawLine(cx + 30, cy - 26, cx + 18, cy - 2);
        g2.drawLine(cx + 18, cy - 2, cx + 28, cy + 10);
    }

    private void drawBlessingAura(Graphics2D g2, int cx, int cy) {
        g2.setColor(new Color(215, 180, 255, 130));
        g2.fillOval(cx - 20, cy - 8, 40, 12);

        g2.setColor(new Color(255, 255, 255, 140));
        g2.drawOval(cx - 20, cy - 8, 40, 12);
    }
}