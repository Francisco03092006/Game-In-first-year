import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;
import java.io.File;
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

public class l1{
    private static Clip bc;
    private static FloatControl vc;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> l());
    }

    public static void l() {
        new Thread(() -> playBackgroundMusicWithFadeIn(
            "C:\\Users\\User\\Desktop\\GAME CREATION\\Bg music\\level1.wav"
        )).start();

        JFrame f = new JFrame("LEVEL 1");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1300, 700);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        AnimationPanel p = new AnimationPanel();
        p.setBounds(0, 0, 1300, 700);
        f.setContentPane(p);

        p.setGameOverListener(e -> {
            go1.go(); 
            fadeOutAndStopMusic();
            f.dispose();
        });

        p.setLevelCompleteListener(e -> {
            v1.go(); 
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
        private int x = 335, y = 50;
        private boolean up, down, left, right;
        private Timer t;
        private final int charWidth = 50;
        private final int charHeight = 50;
        private final int frameWidth = 1300;
        private final int frameHeight = 700;
        private final int speed = 3;

        private Image chaserImage;
        private int chaserX = 200, chaserY = 100;
        private final int chaserSpeed = 1;

        private Image obstacleImage1, obstacleImage2, obstacleImage3, obstacleImage4,
                      obstacleImage5, obstacleImage6, obstacleImage7, obstacleImage11;

        private int obstacleX1 = 50, obstacleY1 = 200;
        private int obstacleX2 = 70, obstacleY2 = 20;
        private int obstacleX3 = 40, obstacleY3 = 430;
        private int obstacleX4 = 800, obstacleY4 = 60;
        private int obstacleX5 = 950, obstacleY5 = 60;
        private int obstacleX6 = 1100, obstacleY6 = 60;
        private int obstacleX7 = 1200, obstacleY7 = 600; // Exit location
        private int obstacleX11 = 725;  
        private int obstacleY11 = 350;  

        private final int obstacleWidth1 = 160, obstacleHeight1 = 160;
        private final int obstacleWidth2 = 160, obstacleHeight2 = 160;
        private final int obstacleWidth3 = 170, obstacleHeight3 = 170;
        private final int obstacleWidth4 = 100, obstacleHeight4 = 100;
        private final int obstacleWidth5 = 100, obstacleHeight5 = 100;
        private final int obstacleWidth6 = 100, obstacleHeight6 = 100;
        private final int obstacleWidth7 = 100, obstacleHeight7 = 100;
        private final int obstacleWidth11 = 250, obstacleHeight11 = 250;  

        private final int offsetX1 = 70, offsetY1 = 0;
        private final int offsetX2 = 55, offsetY2 = 50;
        private final int offsetX3 = 45, offsetY3 = 0;
        private final int offsetX4 = 20, offsetY4 = 0;
        private final int offsetX5 = 20, offsetY5 = 0;
        private final int offsetX6 = 20, offsetY6 = 0;
        private final int offsetX7 = 20, offsetY7 = 0;
        private final int offsetX11 = 60, offsetY11 = 70;

        private ActionListener gameOverListener;
        private ActionListener levelCompleteListener;

        private Image classmateImage;
        private Image classmate2Image;
        private Image classmate3Image;
        private Image classmate4Image;
        private Image classmate5Image;

        private int classmateX, classmateY;
        private int classmate2X, classmate2Y;
        private int classmate3X, classmate3Y;
        private int classmate4X, classmate4Y;
        private int classmate5X, classmate5Y;

        private final int classmateWidth = 50, classmateHeight = 50;

        private boolean classmateCollected = false;
        private boolean classmate2Collected = false;
        private boolean classmate3Collected = false;
        private boolean classmate4Collected = false;
        private boolean classmate5Collected = false;

        private int rectObstacleX = 500; 
        private int rectObstacleY = 250;  
        private int rectObstacleWidth = 300;  
        private int rectObstacleHeight = 10;

        private int rectObstacleX1 = 900;
        private int rectObstacleY1 = 250;
        private int rectObstacleWidth1 = 300;
        private int rectObstacleHeight1 = 10;

        private int rectObstacleX2 = 500;
        private int rectObstacleY2 = 255;
        private int rectObstacleWidth2 = 10;
        private int rectObstacleHeight2 = 300;

        private int rectObstacleX3 = 1190;
        private int rectObstacleY3 = 255;
        private int rectObstacleWidth3 = 10;
        private int rectObstacleHeight3 = 300;

        private int rectObstacleX4 = 650;
        private int rectObstacleY4 = 350;
        private int rectObstacleWidth4 = 400;
        private int rectObstacleHeight4 = 10;

        private int rectObstacleX5 = 650;
        private int rectObstacleY5 = 350;
        private int rectObstacleWidth5 = 10;
        private int rectObstacleHeight5 = 200;

        private int rectObstacleX6 = 1050;
        private int rectObstacleY6 = 350;
        private int rectObstacleWidth6 = 10;
        private int rectObstacleHeight6 = 200;

        private int rectObstacleX7 = 1050;
        private int rectObstacleY7 = 550;
        private int rectObstacleWidth7 = 40;
        private int rectObstacleHeight7 = 10;

        private int rectObstacleX8 = 1160;
        private int rectObstacleY8 = 550;
        private int rectObstacleWidth8 = 40;
        private int rectObstacleHeight8 = 10;

        private int rectObstacleX9 = 500;
        private int rectObstacleY9 = 550;
        private int rectObstacleWidth9 = 40;
        private int rectObstacleHeight9 = 10;

        private int rectObstacleX10 = 620;
        private int rectObstacleY10 = 550;
        private int rectObstacleWidth10 = 40;
        private int rectObstacleHeight10 = 10;

        private Random random = new Random();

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

            backgroundImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\l1 frame.png").getImage()
                    .getScaledInstance(frameWidth, frameHeight, Image.SCALE_SMOOTH);
            playerImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model for game.png").getImage()
                    .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);
            chaserImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\gurdsdahwjfa.png").getImage()
                    .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);
            obstacleImage1 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\cpc ship.png").getImage()
                    .getScaledInstance(obstacleWidth1, obstacleHeight1, Image.SCALE_SMOOTH);
            obstacleImage2 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\guard house.png").getImage()
                    .getScaledInstance(obstacleWidth2, obstacleHeight2, Image.SCALE_SMOOTH);
            obstacleImage3 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\slec.png").getImage()
                    .getScaledInstance(obstacleWidth3, obstacleHeight3, Image.SCALE_SMOOTH);
            obstacleImage4 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\bench.png").getImage()
                    .getScaledInstance(obstacleWidth4, obstacleHeight4, Image.SCALE_SMOOTH);
            obstacleImage5 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\bench.png").getImage()
                    .getScaledInstance(obstacleWidth5, obstacleHeight5, Image.SCALE_SMOOTH);
            obstacleImage6 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\bench.png").getImage()
                    .getScaledInstance(obstacleWidth6, obstacleHeight6, Image.SCALE_SMOOTH);
            obstacleImage7 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\tile 2 l1.png").getImage()
                    .getScaledInstance(obstacleWidth7, obstacleHeight7, Image.SCALE_SMOOTH);
            obstacleImage11 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 1\\guard house.png").getImage()
                    .getScaledInstance(obstacleWidth11, obstacleHeight11, Image.SCALE_SMOOTH);

            classmateImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model 2 for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmate2Image = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Female model for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmate3Image = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Female model 3 for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmate4Image = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model 4 for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            classmate5Image = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model for game.png").getImage()
                    .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);

            int margin = 100;
            classmateX = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
            classmateY = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            classmate2X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
            classmate2Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            classmate3X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
            classmate3Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            classmate4X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
            classmate4Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            classmate5X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
            classmate5Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);

            t = new Timer(10, this);
            t.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.drawImage(backgroundImage, 0, 0, this);

            g.drawImage(playerImage, x, y, this);
            g.drawImage(chaserImage, chaserX, chaserY, this);
            g.drawImage(obstacleImage1, obstacleX1, obstacleY1, this);
            g.drawImage(obstacleImage2, obstacleX2, obstacleY2, this);
            g.drawImage(obstacleImage3, obstacleX3, obstacleY3, this);
            g.drawImage(obstacleImage4, obstacleX4, obstacleY4, this);
            g.drawImage(obstacleImage5, obstacleX5, obstacleY5, this);
            g.drawImage(obstacleImage6, obstacleX6, obstacleY6, this);
            g.drawImage(obstacleImage11, obstacleX11, obstacleY11, this);

            g.setColor(new Color(173, 216, 230));
            g.fillRect(rectObstacleX, rectObstacleY, rectObstacleWidth, rectObstacleHeight);
            g.fillRect(rectObstacleX1, rectObstacleY1, rectObstacleWidth1, rectObstacleHeight1);
            g.fillRect(rectObstacleX2, rectObstacleY2, rectObstacleWidth2, rectObstacleHeight2);
            g.fillRect(rectObstacleX3, rectObstacleY3, rectObstacleWidth3, rectObstacleHeight3);
            g.fillRect(rectObstacleX4, rectObstacleY4, rectObstacleWidth4, rectObstacleHeight4);
            g.fillRect(rectObstacleX5, rectObstacleY5, rectObstacleWidth5, rectObstacleHeight5);
            g.fillRect(rectObstacleX6, rectObstacleY6, rectObstacleWidth6, rectObstacleHeight6);
            g.fillRect(rectObstacleX7, rectObstacleY7, rectObstacleWidth7, rectObstacleHeight7);
            g.fillRect(rectObstacleX8, rectObstacleY8, rectObstacleWidth8, rectObstacleHeight8);
            g.fillRect(rectObstacleX9, rectObstacleY9, rectObstacleWidth9, rectObstacleHeight9);
            g.fillRect(rectObstacleX10, rectObstacleY10, rectObstacleWidth10, rectObstacleHeight10);

            
            if (!classmateCollected) {
                g.drawImage(classmateImage, classmateX, classmateY, this);
            }
            if (!classmate2Collected) {
                g.drawImage(classmate2Image, classmate2X, classmate2Y, this);
            }
            if (!classmate3Collected) {
                g.drawImage(classmate3Image, classmate3X, classmate3Y, this);
            }
            if (!classmate4Collected) {
                g.drawImage(classmate4Image, classmate4X, classmate4Y, this);
            }
            if (!classmate5Collected) {
                g.drawImage(classmate5Image, classmate5X, classmate5Y, this);
            }

            Graphics2D g2d = (Graphics2D) g.create();
            Shape ellipse = new Ellipse2D.Double(obstacleX7, obstacleY7, obstacleWidth7, obstacleHeight7);
            g2d.setClip(ellipse);
            g2d.drawImage(obstacleImage7, obstacleX7, obstacleY7, obstacleWidth7, obstacleHeight7, this);
            g2d.setClip(null);
            g2d.setColor(Color.BLACK);
            g2d.draw(ellipse);
            g2d.dispose();
        }

        private boolean canMoveTo(int newX, int newY) {
            Rectangle rect = new Rectangle(newX, newY, charWidth, charHeight);

            Rectangle[] obstacles = new Rectangle[] {
                new Rectangle(obstacleX1 + offsetX1, obstacleY1 + offsetY1, obstacleWidth1 - (2 * offsetX1), obstacleHeight1 - (2 * offsetY1)),
                new Rectangle(obstacleX2 + offsetX2, obstacleY2 + offsetY2, obstacleWidth2 - (2 * offsetX2), obstacleHeight2 - (2 * offsetY2)),
                new Rectangle(obstacleX3 + offsetX3, obstacleY3 + offsetY3, obstacleWidth3 - (2 * offsetX3), obstacleHeight3 - (2 * offsetY3)),
                new Rectangle(obstacleX4 + offsetX4, obstacleY4 + offsetY4, obstacleWidth4 - (2 * offsetX4), obstacleHeight4 - (2 * offsetY4)),
                new Rectangle(obstacleX5 + offsetX5, obstacleY5 + offsetY5, obstacleWidth5 - (2 * offsetX5), obstacleHeight5 - (2 * offsetY5)),
                new Rectangle(obstacleX6 + offsetX6, obstacleY6 + offsetY6, obstacleWidth6 - (2 * offsetX6), obstacleHeight6 - (2 * offsetY6)),
                new Rectangle(rectObstacleX, rectObstacleY, rectObstacleWidth, rectObstacleHeight),
                new Rectangle(rectObstacleX1, rectObstacleY1, rectObstacleWidth1, rectObstacleHeight1),
                new Rectangle(rectObstacleX2, rectObstacleY2, rectObstacleWidth2, rectObstacleHeight2),
                new Rectangle(rectObstacleX3, rectObstacleY3, rectObstacleWidth3, rectObstacleHeight3),
                new Rectangle(rectObstacleX4, rectObstacleY4, rectObstacleWidth4, rectObstacleHeight4),
                new Rectangle(rectObstacleX5, rectObstacleY5, rectObstacleWidth5, rectObstacleHeight5),
                new Rectangle(rectObstacleX6, rectObstacleY6, rectObstacleWidth6, rectObstacleHeight6),
                new Rectangle(rectObstacleX7, rectObstacleY7, rectObstacleWidth7, rectObstacleHeight7),
                new Rectangle(rectObstacleX8, rectObstacleY8, rectObstacleWidth8, rectObstacleHeight8),
                new Rectangle(rectObstacleX9, rectObstacleY9, rectObstacleWidth9, rectObstacleHeight9),
                new Rectangle(rectObstacleX10, rectObstacleY10, rectObstacleWidth10, rectObstacleHeight10),
                new Rectangle(obstacleX11 + offsetX11, obstacleY11 + offsetY11, obstacleWidth11 - (2 * offsetX11), obstacleHeight11 - (2 * offsetY11))
            };

            for (Rectangle obstacle : obstacles) {
                if (rect.intersects(obstacle))
                    return false;
            }

            return true;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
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

            Rectangle playerRect = new Rectangle(x, y, charWidth, charHeight);
            Rectangle chaserRect = new Rectangle(chaserX, chaserY, charWidth, charHeight);
            Rectangle exitRect = new Rectangle(obstacleX7, obstacleY7, obstacleWidth7, obstacleHeight7);
            Rectangle classmateRect = new Rectangle(classmateX, classmateY, classmateWidth, classmateHeight);
            Rectangle classmate2Rect = new Rectangle(classmate2X, classmate2Y, classmateWidth, classmateHeight);
            Rectangle classmate3Rect = new Rectangle(classmate3X, classmate3Y, classmateWidth, classmateHeight);
            Rectangle classmate4Rect = new Rectangle(classmate4X, classmate4Y, classmateWidth, classmateHeight);
            Rectangle classmate5Rect = new Rectangle(classmate5X, classmate5Y, classmateWidth, classmateHeight);

            if (playerRect.intersects(chaserRect)) {
                t.stop();
                if (gameOverListener != null) {
                    gameOverListener.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "GameOver"));
                }
            }

            if (!classmateCollected && playerRect.intersects(classmateRect)) {
                classmateCollected = true;
            }
            if (!classmate2Collected && playerRect.intersects(classmate2Rect)) {
                classmate2Collected = true;
            }
            if (!classmate3Collected && playerRect.intersects(classmate3Rect)) {
                classmate3Collected = true;
            }
            if (!classmate4Collected && playerRect.intersects(classmate4Rect)) {
                classmate4Collected = true;
            }
            if (!classmate5Collected && playerRect.intersects(classmate5Rect)) {
                classmate5Collected = true;
            }

           
            if (playerRect.intersects(exitRect)) {
                if (classmateCollected && classmate2Collected && classmate3Collected && classmate4Collected && classmate5Collected) {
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

