import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

public class l2 {
    private static Clip bc;
    private static FloatControl vc;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> l());
    }

    public static void l() {
        new Thread(() -> playBackgroundMusicWithFadeIn(
            "C:\\Users\\User\\Desktop\\GAME CREATION\\Bg music\\level2.wav"
        )).start();

        JFrame f = new JFrame("LEVEL 2");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1300, 700);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        AnimationPanel p = new AnimationPanel();
        p.setBounds(0, 0, 1300, 700);
        f.setContentPane(p);

        p.setGameOverListener(e -> {
            go2.go(); // Your Game Over screen method
            fadeOutAndStopMusic();
            f.dispose();
        });

        p.setLevelCompleteListener(e -> {
            v2.g(); // Your Next level method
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
        private int x = 50, y = 50;
        private boolean up, down, left, right;
        private Timer t;
        private final int charWidth = 50;
        private final int charHeight = 50;
        private final int frameWidth = 1300;
        private final int frameHeight = 700;
        private final int speed = 3;

        private Image librarianImage;
        private int librarianX = 550, librarianY = 50; // Starting at desk position
        private final int librarianSpeed = 2;

        // Separate images for each bookshelf and table for dimension control
        private Image bookshelf1Image;
        private Image bookshelf2Image;
        private Image bookshelf3Image;
        private Image bookshelf4Image;
        private Image bookshelf5Image;
        private Image bookshelf6Image;
        private Image bookshelf7Image;
        private Image bookshelf8Image;
        private Image table1Image;
        private Image table2Image;
        private Image table3Image;
        private Image table4Image;
        private Image table5Image;
        private Image table6Image;
        private Image table7Image;
        private Image table8Image;
        private Image table9Image;
        private Image table10Image;
        private Image deskImage;

        // Bookshelves positions and sizes
        private int bookshelf1X = 50, bookshelf1Y = 80, bookshelf1Width = 80, bookshelf1Height = 140;
        private int bookshelf2X = 50, bookshelf2Y = 280, bookshelf2Width = 80, bookshelf2Height = 140;
        private int bookshelf3X = 50, bookshelf3Y = 480, bookshelf3Width = 80, bookshelf3Height = 140;
        private int bookshelf4X = 550, bookshelf4Y = 180, bookshelf4Width = 200, bookshelf4Height = 200;
        private int bookshelf5X = 1130, bookshelf5Y = 80, bookshelf5Width = 80, bookshelf5Height = 140;
        private int bookshelf6X = 1130, bookshelf6Y = 280, bookshelf6Width = 80, bookshelf6Height = 140;
        private int bookshelf7X = 1130, bookshelf7Y = 480, bookshelf7Width = 80, bookshelf7Height = 140;
        private int bookshelf8X = 550, bookshelf8Y = 350, bookshelf8Width = 200, bookshelf8Height = 200;

        // Tables positions and sizes
        private int table1X = 200, table1Y = 50, table1Width = 150, table1Height = 200;
        private int table2X = 400, table2Y = 250, table2Width = 100, table2Height = 130;
        private int table3X = 400, table3Y = 50, table3Width = 100, table3Height = 130;
        private int table4X = 400, table4Y = 450, table4Width = 100, table4Height = 130;
        private int table5X = 800, table5Y = 250, table5Width = 100, table5Height = 130;
        private int table6X = 950, table6Y = 350, table6Width = 150, table6Height = 200;
        private int table7X = 200, table7Y = 350, table7Width = 150, table7Height = 200;
        private int table8X = 800, table8Y = 450, table8Width = 100, table8Height = 130;
        private int table9X = 800, table9Y = 50, table9Width = 100, table9Height = 130;
        private int table10X = 950, table10Y = 50, table10Width = 150, table10Height = 200;

        // Desk position and size
        private int deskX = 550, deskY = 50;
        private final int deskWidth = 200;
        private final int deskHeight = 80;

        // Collision offsets
        private final int bookshelfOffsetX = 10, bookshelfOffsetY = 20;
        private final int tableOffsetX = 10, tableOffsetY = 10;
        private final int deskOffsetX = 15, deskOffsetY = 15;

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

            backgroundImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 2\\bg.png").getImage()
                    .getScaledInstance(frameWidth, frameHeight, Image.SCALE_SMOOTH);
            playerImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model for game.png").getImage()
                    .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);
            librarianImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Female mode 2l for game.png").getImage()
                    .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);

            String bookshelfPath = "C:\\Users\\User\\Desktop\\GAME CREATION\\level 2\\bookshelves.png";
            bookshelf1Image = new ImageIcon(bookshelfPath).getImage()
                    .getScaledInstance(bookshelf1Width, bookshelf1Height, Image.SCALE_SMOOTH);
            bookshelf2Image = new ImageIcon(bookshelfPath).getImage()
                    .getScaledInstance(bookshelf2Width, bookshelf2Height, Image.SCALE_SMOOTH);
            bookshelf3Image = new ImageIcon(bookshelfPath).getImage()
                    .getScaledInstance(bookshelf3Width, bookshelf3Height, Image.SCALE_SMOOTH);
            bookshelf4Image = new ImageIcon(bookshelfPath).getImage()
                    .getScaledInstance(bookshelf4Width, bookshelf4Height, Image.SCALE_SMOOTH);
            bookshelf5Image = new ImageIcon(bookshelfPath).getImage()
                    .getScaledInstance(bookshelf5Width, bookshelf5Height, Image.SCALE_SMOOTH);
            bookshelf6Image = new ImageIcon(bookshelfPath).getImage()
                    .getScaledInstance(bookshelf6Width, bookshelf6Height, Image.SCALE_SMOOTH);
            bookshelf7Image = new ImageIcon(bookshelfPath).getImage()
                    .getScaledInstance(bookshelf7Width, bookshelf7Height, Image.SCALE_SMOOTH);
            bookshelf8Image = new ImageIcon(bookshelfPath).getImage()
                    .getScaledInstance(bookshelf8Width, bookshelf8Height, Image.SCALE_SMOOTH);

            String tablePath = "C:\\Users\\User\\Desktop\\GAME CREATION\\level 2\\table 1.png";
            table1Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table1Width, table1Height, Image.SCALE_SMOOTH);
            table2Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table2Width, table2Height, Image.SCALE_SMOOTH);
            table3Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table3Width, table3Height, Image.SCALE_SMOOTH);
            table4Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table4Width, table4Height, Image.SCALE_SMOOTH);
            table5Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table5Width, table5Height, Image.SCALE_SMOOTH);
            table6Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table6Width, table6Height, Image.SCALE_SMOOTH);
            table7Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table7Width, table7Height, Image.SCALE_SMOOTH);
            table8Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table8Width, table8Height, Image.SCALE_SMOOTH);
            table9Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table9Width, table9Height, Image.SCALE_SMOOTH);
            table10Image = new ImageIcon(tablePath).getImage()
                    .getScaledInstance(table10Width, table10Height, Image.SCALE_SMOOTH);

            deskImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 2\\couch.png").getImage()
                    .getScaledInstance(deskWidth, deskHeight, Image.SCALE_SMOOTH);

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
            do {
                classmateX = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmateY = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            } while (!canMoveTo(classmateX, classmateY));
            do {
                classmate2X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate2Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            } while (!canMoveTo(classmate2X, classmate2Y));
            do {
                classmate3X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate3Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            } while (!canMoveTo(classmate3X, classmate3Y));
            do {
                classmate4X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate4Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            } while (!canMoveTo(classmate4X, classmate4Y));
            do {
                classmate5X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate5Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
            } while (!canMoveTo(classmate5X, classmate5Y));

            t = new Timer(10, this);
            t.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.drawImage(backgroundImage, 0, 0, this);

            g.drawImage(bookshelf1Image, bookshelf1X, bookshelf1Y, this);
            g.drawImage(bookshelf2Image, bookshelf2X, bookshelf2Y, this);
            g.drawImage(bookshelf3Image, bookshelf3X, bookshelf3Y, this);
            g.drawImage(bookshelf4Image, bookshelf4X, bookshelf4Y, this);
            g.drawImage(bookshelf5Image, bookshelf5X, bookshelf5Y, this);
            g.drawImage(bookshelf6Image, bookshelf6X, bookshelf6Y, this);
            g.drawImage(bookshelf7Image, bookshelf7X, bookshelf7Y, this);
            g.drawImage(bookshelf8Image, bookshelf8X, bookshelf8Y, this);

            g.drawImage(table1Image, table1X, table1Y, this);
            g.drawImage(table2Image, table2X, table2Y, this);
            g.drawImage(table3Image, table3X, table3Y, this);
            g.drawImage(table4Image, table4X, table4Y, this);
            g.drawImage(table5Image, table5X, table5Y, this);
            g.drawImage(table6Image, table6X, table6Y, this);
            g.drawImage(table7Image, table7X, table7Y, this);
            g.drawImage(table8Image, table8X, table8Y, this);
            g.drawImage(table9Image, table9X, table9Y, this);
            g.drawImage(table10Image, table10X, table10Y, this);

            g.drawImage(deskImage, deskX, deskY, this);

            g.drawImage(playerImage, x, y, this);
            g.drawImage(librarianImage, librarianX, librarianY, this);

            if (!classmateCollected) g.drawImage(classmateImage, classmateX, classmateY, this);
            if (!classmate2Collected) g.drawImage(classmate2Image, classmate2X, classmate2Y, this);
            if (!classmate3Collected) g.drawImage(classmate3Image, classmate3X, classmate3Y, this);
            if (!classmate4Collected) g.drawImage(classmate4Image, classmate4X, classmate4Y, this);
            if (!classmate5Collected) g.drawImage(classmate5Image, classmate5X, classmate5Y, this);
        }

        private boolean canMoveTo(int newX, int newY) {
            Rectangle rect = new Rectangle(newX, newY, charWidth, charHeight);

            Rectangle bookshelfRect1 = new Rectangle(bookshelf1X + bookshelfOffsetX, bookshelf1Y + bookshelfOffsetY,
                    bookshelf1Width - (2 * bookshelfOffsetX), bookshelf1Height - (2 * bookshelfOffsetY));
            Rectangle bookshelfRect2 = new Rectangle(bookshelf2X + bookshelfOffsetX, bookshelf2Y + bookshelfOffsetY,
                    bookshelf2Width - (2 * bookshelfOffsetX), bookshelf2Height - (2 * bookshelfOffsetY));
            Rectangle bookshelfRect3 = new Rectangle(bookshelf3X + bookshelfOffsetX, bookshelf3Y + bookshelfOffsetY,
                    bookshelf3Width - (2 * bookshelfOffsetX), bookshelf3Height - (2 * bookshelfOffsetY));
            Rectangle bookshelfRect4 = new Rectangle(bookshelf4X + bookshelfOffsetX, bookshelf4Y + bookshelfOffsetY,
                    bookshelf4Width - (2 * bookshelfOffsetX), bookshelf4Height - (2 * bookshelfOffsetY));
            Rectangle bookshelfRect5 = new Rectangle(bookshelf5X + bookshelfOffsetX, bookshelf5Y + bookshelfOffsetY,
                    bookshelf5Width - (2 * bookshelfOffsetX), bookshelf5Height - (2 * bookshelfOffsetY));
            Rectangle bookshelfRect6 = new Rectangle(bookshelf6X + bookshelfOffsetX, bookshelf6Y + bookshelfOffsetY,
                    bookshelf6Width - (2 * bookshelfOffsetX), bookshelf6Height - (2 * bookshelfOffsetY));
            Rectangle bookshelfRect7 = new Rectangle(bookshelf7X + bookshelfOffsetX, bookshelf7Y + bookshelfOffsetY,
                    bookshelf7Width - (2 * bookshelfOffsetX), bookshelf7Height - (2 * bookshelfOffsetY));
            Rectangle bookshelfRect8 = new Rectangle(bookshelf8X + bookshelfOffsetX, bookshelf8Y + bookshelfOffsetY,
                    bookshelf8Width - (2 * bookshelfOffsetX), bookshelf8Height - (2 * bookshelfOffsetY));

            if (rect.intersects(bookshelfRect1) || rect.intersects(bookshelfRect2) || rect.intersects(bookshelfRect3)
                    || rect.intersects(bookshelfRect4) || rect.intersects(bookshelfRect5) || rect.intersects(bookshelfRect6)
                    || rect.intersects(bookshelfRect7) || rect.intersects(bookshelfRect8)) {
                return false;
            }

            Rectangle tableRect1 = new Rectangle(table1X + tableOffsetX, table1Y + tableOffsetY,
                    table1Width - (2 * tableOffsetX), table1Height - (2 * tableOffsetY));
            Rectangle tableRect2 = new Rectangle(table2X + tableOffsetX, table2Y + tableOffsetY,
                    table2Width - (2 * tableOffsetX), table2Height - (2 * tableOffsetY));
            Rectangle tableRect3 = new Rectangle(table3X + tableOffsetX, table3Y + tableOffsetY,
                    table3Width - (2 * tableOffsetX), table3Height - (2 * tableOffsetY));
            Rectangle tableRect4 = new Rectangle(table4X + tableOffsetX, table4Y + tableOffsetY,
                    table4Width - (2 * tableOffsetX), table4Height - (2 * tableOffsetY));
            Rectangle tableRect5 = new Rectangle(table5X + tableOffsetX, table5Y + tableOffsetY,
                    table5Width - (2 * tableOffsetX), table5Height - (2 * tableOffsetY));
            Rectangle tableRect6 = new Rectangle(table6X + tableOffsetX, table6Y + tableOffsetY,
                    table6Width - (2 * tableOffsetX), table6Height - (2 * tableOffsetY));
            Rectangle tableRect7 = new Rectangle(table7X + tableOffsetX, table7Y + tableOffsetY,
                    table7Width - (2 * tableOffsetX), table7Height - (2 * tableOffsetY));
            Rectangle tableRect8 = new Rectangle(table8X + tableOffsetX, table8Y + tableOffsetY,
                    table8Width - (2 * tableOffsetX), table8Height - (2 * tableOffsetY));
            Rectangle tableRect9 = new Rectangle(table9X + tableOffsetX, table9Y + tableOffsetY,
                    table9Width - (2 * tableOffsetX), table9Height - (2 * tableOffsetY));
            Rectangle tableRect10 = new Rectangle(table10X + tableOffsetX, table10Y + tableOffsetY,
                    table10Width - (2 * tableOffsetX), table10Height - (2 * tableOffsetY));

            if (rect.intersects(tableRect1) || rect.intersects(tableRect2) || rect.intersects(tableRect3)
                    || rect.intersects(tableRect4) || rect.intersects(tableRect5) || rect.intersects(tableRect6)
                    || rect.intersects(tableRect7) || rect.intersects(tableRect8) || rect.intersects(tableRect9)
                    || rect.intersects(tableRect10)) {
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

            if (librarianX < x && canMoveTo(librarianX + librarianSpeed, librarianY)) {
                librarianX += librarianSpeed;
            } else if (librarianX > x && canMoveTo(librarianX - librarianSpeed, librarianY)) {
                librarianX -= librarianSpeed;
            }

            if (librarianY < y && canMoveTo(librarianX, librarianY + librarianSpeed)) {
                librarianY += librarianSpeed;
            } else if (librarianY > y && canMoveTo(librarianX, librarianY - librarianSpeed)) {
                librarianY -= librarianSpeed;
            }

            Rectangle playerRect = new Rectangle(x, y, charWidth, charHeight);
            Rectangle librarianRect = new Rectangle(librarianX, librarianY, charWidth, charHeight);
            Rectangle deskRect = new Rectangle(deskX, deskY, deskWidth, deskHeight);
            Rectangle classmateRect = new Rectangle(classmateX, classmateY, classmateWidth, classmateHeight);
            Rectangle classmate2Rect = new Rectangle(classmate2X, classmate2Y, classmateWidth, classmateHeight);
            Rectangle classmate3Rect = new Rectangle(classmate3X, classmate3Y, classmateWidth, classmateHeight);
            Rectangle classmate4Rect = new Rectangle(classmate4X, classmate4Y, classmateWidth, classmateHeight);
            Rectangle classmate5Rect = new Rectangle(classmate5X, classmate5Y, classmateWidth, classmateHeight);

            if (playerRect.intersects(librarianRect)) {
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

            if (playerRect.intersects(deskRect)) {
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
        public void keyTyped(KeyEvent e) {}
    }
}

