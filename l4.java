import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

public class l4 {
    private static Clip bc;
    private static FloatControl vc;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> l());
    }

    public static void l() {
        new Thread(() -> playBackgroundMusicWithFadeIn(
            "C:\\Users\\User\\Desktop\\GAME CREATION\\Bg music\\level4.wav"
        )).start();

        JFrame f = new JFrame("LEVEL 4");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1300, 700);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        AnimationPanel p = new AnimationPanel();
        p.setBounds(0, 0, 1300, 700);
        f.setContentPane(p);

        p.setGameOverListener(e -> {
            go1.go(); // Your Game Over screen method
            fadeOutAndStopMusic();
            f.dispose();
        });

        // --- EXIT (Victory) now calls v4.go() ---
        p.setLevelCompleteListener(e -> {
            v4.go(); // Call the v4 class for victory
            fadeOutAndStopMusic();
            f.dispose();
        });

        f.setVisible(true);
        p.requestFocusInWindow();
    }

    private static void playBackgroundMusicWithFadeIn(String filepath) {
        try {
            File af = new File(filepath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(af);
            bc = AudioSystem.getClip();
            bc.open(audioStream);

            vc = (FloatControl) bc.getControl(FloatControl.Type.MASTER_GAIN);
            vc.setValue(vc.getMinimum());

            bc.loop(Clip.LOOP_CONTINUOUSLY);
            bc.start();

            fadeInMusic();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void fadeInMusic() {
        new Thread(() -> {
            try {
                float v = vc.getMinimum();
                float tg = 0f;
                while (v < tg) {
                    v += 2.0f;
                    vc.setValue(Math.min(v, tg));
                    Thread.sleep(25);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    private static void fadeOutAndStopMusic() {
        new Thread(() -> {
            try {
                if (bc != null && bc.isRunning() && vc != null) {
                    float volume = vc.getValue();
                    while (volume > vc.getMinimum()) {
                        volume -= 2.0f;
                        vc.setValue(Math.max(volume, vc.getMinimum()));
                        Thread.sleep(50);
                    }
                    bc.stop();
                    bc.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    static class AnimationPanel extends JPanel implements ActionListener, KeyListener {
        private Image playerImage;
        private Image backgroundImage;
        private int x = 50, y = 350; // Starting position
        private boolean up, down, left, right;
        private Timer t;
        private final int charWidth = 40;
        private final int charHeight = 40;
        private final int frameWidth = 1300;
        private final int frameHeight = 700;
        private final int speed = 3;

        private Image chaserImage;
        private int chaserX = 100, chaserY = 100;
        private final int chaserSpeed = 2;

        // Chair obstacles (50 chairs)
        private Rectangle[] chairObstacles = new Rectangle[50];
        private final int chairWidth = 30;
        private final int chairHeight = 30;

        // Desk obstacle (1 big rectangle at top center)
        private Rectangle deskObstacle;
        private final int deskWidth = 200;
        private final int deskHeight = 80;
        private final int deskX = (frameWidth - deskWidth) / 2; // Center horizontally
        private final int deskY = 50; // Top position

        // Exit rectangle (editable)
        private Rectangle exitObstacle;
        private int exitWidth = 60;
        private int exitHeight = 120;
        private int exitX = frameWidth - exitWidth - 50;
        private int exitY = 50;

        private ActionListener gameOverListener;
        private ActionListener levelCompleteListener;

        // Classmate images (6 different types)
        private Image[] classmateImages = new Image[6];

        // 40 classmates to collect
        private final int totalClassmates = 40;
        private int[] classmateX = new int[totalClassmates];
        private int[] classmateY = new int[totalClassmates];
        private int[] classmateType = new int[totalClassmates]; // Which image to use (0-5)
        private boolean[] classmateCollected = new boolean[totalClassmates];

        private final int classmateWidth = 40, classmateHeight = 40;

        private Random random = new Random();

        // --- Editable exit shape setter ---
        public void setExitShape(int x, int y, int width, int height) {
            this.exitX = x;
            this.exitY = y;
            this.exitWidth = width;
            this.exitHeight = height;
            this.exitObstacle = new Rectangle(exitX, exitY, exitWidth, exitHeight);
            repaint();
        }
        // -----------------------------------

        public void setGameOverListener(ActionListener listener) {
            this.gameOverListener = listener;
        }

        public void setLevelCompleteListener(ActionListener listener) {
            this.levelCompleteListener = listener;
        }

        public AnimationPanel() {
            setOpaque(false);
            setFocusable(true);
            addKeyListener(this);

            backgroundImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\bg image\\bg l3.png").getImage()
                    .getScaledInstance(frameWidth, frameHeight, Image.SCALE_SMOOTH);
            playerImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model for game.png").getImage()
                    .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);
            chaserImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\mommy vivss.png").getImage()
                    .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);

        
            classmateImages[0] = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model 2 for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmateImages[1] = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Female model for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmateImages[2] = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Female model 3 for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmateImages[3] = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model 4 for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmateImages[4] = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmateImages[5] = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model 5 for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);

            // Initialize chair obstacles in classroom layout (5 rows, 10 columns)
            int chairStartX = 150;
            int chairStartY = 200; // Lower to accommodate desk at top
            int chairSpacingX = 110;
            int chairSpacingY = 80;

            int chairIndex = 0;
            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 10; col++) {
                    chairObstacles[chairIndex] = new Rectangle(
                        chairStartX + col * chairSpacingX,
                        chairStartY + row * chairSpacingY,
                        chairWidth,
                        chairHeight
                    );
                    chairIndex++;
                }
            }

            // Initialize desk obstacle (teacher's desk at top center)
            deskObstacle = new Rectangle(deskX, deskY, deskWidth, deskHeight);

            // Initialize exit rectangle (upper right)
            exitObstacle = new Rectangle(exitX, exitY, exitWidth, exitHeight);

            // Position 40 classmates randomly but avoiding obstacles
            positionClassmatesRandomly();

            t = new Timer(10, this);
            t.start();
        }

        private void positionClassmatesRandomly() {
            int margin = 50;
            int maxAttempts = 200;

            // Position each of the 40 classmates
            for (int i = 0; i < totalClassmates; i++) {
                int[] position = getRandomValidPosition(margin, maxAttempts);
                classmateX[i] = position[0];
                classmateY[i] = position[1];
                classmateType[i] = i % 6; // Cycle through the 6 different classmate images
                classmateCollected[i] = false;
            }
        }

        private int[] getRandomValidPosition(int margin, int maxAttempts) {
            for (int attempt = 0; attempt < maxAttempts; attempt++) {
                int x = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                int y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);

                Rectangle testRect = new Rectangle(x, y, classmateWidth, classmateHeight);
                if (!intersectsAnyObstacle(testRect) && !intersectsExit(testRect)) {
                    return new int[]{x, y};
                }
            }
            // Fallback position if no valid position found
            return new int[]{100, 500};
        }

        private boolean intersectsAnyObstacle(Rectangle rect) {
            // Check desk
            if (rect.intersects(deskObstacle)) return true;

            // Check chairs
            for (Rectangle chair : chairObstacles) {
                if (rect.intersects(chair)) return true;
            }

            return false;
        }

        private boolean intersectsExit(Rectangle rect) {
            return rect.intersects(exitObstacle);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.drawImage(backgroundImage, 0, 0, this);

            // Draw desk (teacher's desk at top center in brown)
            g.setColor(new Color(139, 69, 19)); // Brown color
            g.fillRect(deskObstacle.x, deskObstacle.y, deskObstacle.width, deskObstacle.height);
            g.setColor(Color.BLACK);
            g.drawRect(deskObstacle.x, deskObstacle.y, deskObstacle.width, deskObstacle.height);

            // Draw chairs (student chairs in gray)
            g.setColor(new Color(128, 128, 128)); // Gray color
            for (Rectangle chair : chairObstacles) {
                g.fillRect(chair.x, chair.y, chair.width, chair.height);
                g.setColor(Color.BLACK);
                g.drawRect(chair.x, chair.y, chair.width, chair.height);
                g.setColor(new Color(128, 128, 128));
            }

            // Draw exit rectangle (white, no label)
            g.setColor(Color.WHITE);
            g.fillRect(exitObstacle.x, exitObstacle.y, exitObstacle.width, exitObstacle.height);
            g.setColor(Color.BLACK);
            g.drawRect(exitObstacle.x, exitObstacle.y, exitObstacle.width, exitObstacle.height);

            // Draw characters
            g.drawImage(playerImage, x, y, this);
            g.drawImage(chaserImage, chaserX, chaserY, this);

            // Draw all 40 classmates if not collected
            for (int i = 0; i < totalClassmates; i++) {
                if (!classmateCollected[i]) {
                    g.drawImage(classmateImages[classmateType[i]], classmateX[i], classmateY[i], this);
                }
            }

            // Draw collected count
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 16));
            int collectedCount = 0;
            for (boolean collected : classmateCollected) {
                if (collected) collectedCount++;
            }
            g.drawString("Classmates Collected: " + collectedCount + "/" + totalClassmates, 10, 30);
        }

        private boolean canMoveTo(int newX, int newY) {
            Rectangle rect = new Rectangle(newX, newY, charWidth, charHeight);
            return !intersectsAnyObstacle(rect);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // Move player
            if (up && y - speed >= 0 && canMoveTo(x, y - speed)) {
                y -= speed;
            }
            if (down && y + speed + charHeight <= frameHeight && canMoveTo(x, y + speed)) {
                y += speed;
            }
            if (left && x - speed >= 0 && canMoveTo(x - speed, y)) {
                x -= speed;
            }
            if (right && x + speed + charWidth <= frameWidth && canMoveTo(x + speed, y)) {
                x += speed;
            }

            // Move chaser towards player
            if (chaserX < x && canMoveTo(chaserX + chaserSpeed, chaserY)) {
                chaserX += chaserSpeed;
            } else if (chaserX > x && canMoveTo(chaserX - chaserSpeed, chaserY)) {
                chaserX -= chaserSpeed;
            }

            if (chaserY < y && canMoveTo(chaserX, chaserY + chaserSpeed)) {
                chaserY += chaserSpeed;
            } else if (chaserY > y && canMoveTo(chaserX, chaserY - chaserSpeed)) {
                chaserY -= chaserSpeed;
            }

            // Check collisions
            Rectangle playerRect = new Rectangle(x, y, charWidth, charHeight);
            Rectangle chaserRect = new Rectangle(chaserX, chaserY, charWidth, charHeight);

            // Game over if caught by chaser
            if (playerRect.intersects(chaserRect)) {
                t.stop();
                if (gameOverListener != null) {
                    gameOverListener.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "GameOver"));
                }
            }

            // Check collision with all 40 classmates
            for (int i = 0; i < totalClassmates; i++) {
                if (!classmateCollected[i]) {
                    Rectangle classmateRect = new Rectangle(classmateX[i], classmateY[i], classmateWidth, classmateHeight);
                    if (playerRect.intersects(classmateRect)) {
                        classmateCollected[i] = true;
                    }
                }
            }

            // Check exit condition
            if (playerRect.intersects(exitObstacle)) {
                // Check if all 40 classmates are collected
                boolean allCollected = true;
                for (boolean collected : classmateCollected) {
                    if (!collected) {
                        allCollected = false;
                        break;
                    }
                }

                if (allCollected) {
                    t.stop();
                    if (levelCompleteListener != null) {
                        levelCompleteListener.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "LevelComplete"));
                    }
                } else {
                    t.stop();
                    if (gameOverListener != null) {
                        gameOverListener.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "GameOver"));
                    }
                }
            }

            repaint();
        }

        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_W:
                case KeyEvent.VK_UP:
                    up = true;
                    break;
                case KeyEvent.VK_S:
                case KeyEvent.VK_DOWN:
                    down = true;
                    break;
                case KeyEvent.VK_A:
                case KeyEvent.VK_LEFT:
                    left = true;
                    break;
                case KeyEvent.VK_D:
                case KeyEvent.VK_RIGHT:
                    right = true;
                    break;
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_W:
                case KeyEvent.VK_UP:
                    up = false;
                    break;
                case KeyEvent.VK_S:
                case KeyEvent.VK_DOWN:
                    down = false;
                    break;
                case KeyEvent.VK_A:
                case KeyEvent.VK_LEFT:
                    left = false;
                    break;
                case KeyEvent.VK_D:
                case KeyEvent.VK_RIGHT:
                    right = false;
                    break;
            }
        }

        @Override
        public void keyTyped(KeyEvent e) {
        }
    }
}