import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

public class l3 {
    private static Clip bc;
    private static FloatControl vc;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> l());
    }

    public static void l() {
        new Thread(() -> playBackgroundMusicWithFadeIn(
            "   C:\\Users\\User\\Desktop\\GAME CREATION\\Bg music\\level3.wav"
        )).start();

        JFrame f = new JFrame("LEVEL 3 - CLASSROOM ESCAPE");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1300, 700);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        AnimationPanel p = new AnimationPanel();
        p.setBounds(0, 0, 1300, 700);
        f.setContentPane(p);

        p.setGameOverListener(e -> {
            go3.go(); // Game Over screen method
            fadeOutAndStopMusic();
            f.dispose();
        });

        p.setLevelCompleteListener(e -> {
            v3.go(); // Next level method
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
        private final int charWidth = 35;
        private final int charHeight = 35;
        private final int frameWidth = 1300;
        private final int frameHeight = 700;
        private final int speed = 7;

        // Chaser
        private Image chaserImage;
        private int chaserX = 300, chaserY = 50;
        private final int chaserSpeed = 5;

        // Classroom furniture images
        private Image deskImage;
        private Image tableImage;
        private Image chairImage;

        // Teacher's desk
        private int teacherDeskX = 580, teacherDeskY = 50;
        private final int deskWidth = 100, deskHeight = 100;

        // Tables (each with its own position, width, and height)
        private int table1X = 100, table1Y = 120, table1Width = 450, table1Height = 190;
        private int table2X = 700, table2Y = 120, table2Width = 450, table2Height = 190;
        private int table3X = 100, table3Y = 270, table3Width = 450, table3Height = 190;
        private int table4X = 700, table4Y = 270, table4Width = 450, table4Height = 190;
        private int table5X = 100, table5Y = 420, table5Width = 450, table5Height = 190;
        private int table6X = 700, table6Y = 420, table6Width = 450, table6Height = 190;

        // Chairs (each with its own width and height)
        private int chair1X = 90, chair1Y = 230, chair1Width = 60, chair1Height = 60;
        private int chair2X = 200, chair2Y = 290, chair2Width = 60, chair2Height = 60;
        private int chair3X = 280, chair3Y = 230, chair3Width = 60, chair3Height = 60;
        private int chair4X = 360, chair4Y = 290, chair4Width = 60, chair4Height = 60;
        private int chair5X = 440, chair5Y = 230, chair5Width = 60, chair5Height = 60;
        private int chair6X = 690, chair6Y = 230, chair6Width = 60, chair6Height = 60;
        private int chair7X = 790, chair7Y = 290, chair7Width = 60, chair7Height = 60;
        private int chair8X = 900, chair8Y = 230, chair8Width = 60, chair8Height = 60;
        private int chair9X = 1000, chair9Y = 290, chair9Width = 60, chair9Height = 60;
        private int chair10X = 1100, chair10Y = 230, chair10Width = 60, chair10Height = 60;
        private int chair11X = 90, chair11Y = 450, chair11Width = 60, chair11Height = 60;
        private int chair12X = 200, chair12Y = 380, chair12Width = 60, chair12Height = 60;
        private int chair13X = 300, chair13Y = 450, chair13Width = 60, chair13Height = 60;
        private int chair14X = 390, chair14Y = 380, chair14Width = 60, chair14Height = 60;
        private int chair15X = 490, chair15Y = 450, chair15Width = 60, chair15Height = 60;
        private int chair16X = 690, chair16Y = 450, chair16Width = 60, chair16Height = 60;
        private int chair17X = 790, chair17Y = 380, chair17Width = 60, chair17Height = 60;
        private int chair18X = 900, chair18Y = 450, chair18Width = 60, chair18Height = 60;
        private int chair19X = 1000, chair19Y = 380, chair19Width = 60, chair19Height = 60;
        private int chair20X = 1100, chair20Y = 450, chair20Width = 60, chair20Height = 60;
        private int chair21X = 90, chair21Y = 530, chair21Width = 60, chair21Height = 60;
        private int chair22X = 200, chair22Y = 590, chair22Width = 60, chair22Height = 60;
        private int chair23X = 300, chair23Y = 530, chair23Width = 60, chair23Height = 60;
        private int chair24X = 390, chair24Y = 590, chair24Width = 60, chair24Height = 60;
        private int chair25X = 490, chair25Y = 530, chair25Width = 60, chair25Height = 60;
        private int chair26X = 690, chair26Y = 530, chair26Width = 60, chair26Height = 60;
        private int chair27X = 790, chair27Y = 590, chair27Width = 60, chair27Height = 60;
        private int chair28X = 900, chair28Y = 530, chair28Width = 60, chair28Height = 60;
        private int chair29X = 1000, chair29Y = 590, chair29Width = 60, chair29Height = 60;
        private int chair30X = 1100, chair30Y = 530, chair30Width = 60, chair30Height = 60;

        private int exitX = 1200, exitY = 30, exitWidth = 60, exitHeight = 100;

        private ActionListener gameOverListener;
        private ActionListener levelCompleteListener;

        // Classmates to collect
        private Image classmateImage;
        private Image classmate2Image;
        private Image classmate3Image;
        private Image classmate4Image;
        private Image classmate5Image;

        private int classmate1X, classmate1Y;
        private int classmate2X, classmate2Y;
        private int classmate3X, classmate3Y;
        private int classmate4X, classmate4Y;
        private int classmate5X, classmate5Y;

        private final int classmateWidth = 30, classmateHeight = 30;

        private boolean classmate1Collected = false;
        private boolean classmate2Collected = false;
        private boolean classmate3Collected = false;
        private boolean classmate4Collected = false;
        private boolean classmate5Collected = false;

        private Random random = new Random();

        // Define offsets for all obstacles including chairs
        // Teacher's Desk offset
        private final int offsetTeacherDeskX = 15, offsetTeacherDeskY = 10;

        // Tables offsets
        private final int offsetTable1X = 0, offsetTable1Y = 50;
        private final int offsetTable2X = 0, offsetTable2Y = 50;
        private final int offsetTable3X = 0, offsetTable3Y = 50;
        private final int offsetTable4X = 0, offsetTable4Y = 50;
        private final int offsetTable5X = 0, offsetTable5Y = 50;
        private final int offsetTable6X = 0, offsetTable6Y = 50;

        // Chairs offsets
        private final int offsetChair1X = 10, offsetChair1Y = 10;
        private final int offsetChair2X = 10, offsetChair2Y = 10;
        private final int offsetChair3X = 10, offsetChair3Y = 10;
        private final int offsetChair4X = 10, offsetChair4Y = 10;
        private final int offsetChair5X = 10, offsetChair5Y = 10;
        private final int offsetChair6X = 10, offsetChair6Y = 10;
        private final int offsetChair7X = 10, offsetChair7Y = 10;
        private final int offsetChair8X = 10, offsetChair8Y = 10;
        private final int offsetChair9X = 10, offsetChair9Y = 10;
        private final int offsetChair10X = 10, offsetChair10Y = 10;
        private final int offsetChair11X = 10, offsetChair11Y = 10;
        private final int offsetChair12X = 10, offsetChair12Y = 10;
        private final int offsetChair13X = 10, offsetChair13Y = 10;
        private final int offsetChair14X = 10, offsetChair14Y = 10;
        private final int offsetChair15X = 10, offsetChair15Y = 10;
        private final int offsetChair16X = 10, offsetChair16Y = 10;
        private final int offsetChair17X = 10, offsetChair17Y = 10;
        private final int offsetChair18X = 10, offsetChair18Y = 10;
        private final int offsetChair19X = 10, offsetChair19Y = 10;
        private final int offsetChair20X = 10, offsetChair20Y = 10;
        private final int offsetChair21X = 10, offsetChair21Y = 10;
        private final int offsetChair22X = 10, offsetChair22Y = 10;
        private final int offsetChair23X = 10, offsetChair23Y = 10;
        private final int offsetChair24X = 10, offsetChair24Y = 10;
        private final int offsetChair25X = 10, offsetChair25Y = 10;
        private final int offsetChair26X = 10, offsetChair26Y = 10;
        private final int offsetChair27X = 10, offsetChair27Y = 10;
        private final int offsetChair28X = 10, offsetChair28Y = 10;
        private final int offsetChair29X = 10, offsetChair29Y = 10;
        private final int offsetChair30X = 10, offsetChair30Y = 10;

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

            try {
                backgroundImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 3\\bg l3.png").getImage()
                        .getScaledInstance(frameWidth, frameHeight, Image.SCALE_SMOOTH);
                playerImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\Male model for game.png").getImage()
                        .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);
                chaserImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\sirjooo .png").getImage()
                        .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);

                deskImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 3\\LB table.png").getImage()
                        .getScaledInstance(deskWidth, deskHeight, Image.SCALE_SMOOTH);
                tableImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 3\\lt.png").getImage()
                        .getScaledInstance(400, 180, Image.SCALE_SMOOTH);
                chairImage = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\level 3\\Chair.png").getImage()
                        .getScaledInstance(80, 80, Image.SCALE_SMOOTH);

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
            } catch (Exception e) {
                System.err.println("Error loading images: " + e.getMessage());
            }

            initializeClassmatePositions();

            t = new Timer(16, this);
            t.start();
        }

        private void initializeClassmatePositions() {
            int margin = 100;
            int attempts = 0;
            int maxAttempts = 100;

            do {
                classmate1X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate1Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate1X, classmate1Y) && attempts < maxAttempts);

            attempts = 0;
            do {
                classmate2X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate2Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate2X, classmate2Y) && attempts < maxAttempts);

            attempts = 0;
            do {
                classmate3X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate3Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate3X, classmate3Y) && attempts < maxAttempts);

            attempts = 0;
            do {
                classmate4X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate4Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate4X, classmate4Y) && attempts < maxAttempts);

            attempts = 0;
            do {
                classmate5X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate5Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate5X, classmate5Y) && attempts < maxAttempts);
        }

        private boolean isValidClassmatePosition(int x, int y) {
            Rectangle r = new Rectangle(x, y, classmateWidth, classmateHeight);

            if (r.intersects(new Rectangle(teacherDeskX + offsetTeacherDeskX, teacherDeskY + offsetTeacherDeskY,
                    deskWidth - 2 * offsetTeacherDeskX, deskHeight - 2 * offsetTeacherDeskY))) return false;
            if (r.intersects(new Rectangle(table1X + offsetTable1X, table1Y + offsetTable1Y,
                    table1Width - 2 * offsetTable1X, table1Height - 2 * offsetTable1Y))) return false;
            if (r.intersects(new Rectangle(table2X + offsetTable2X, table2Y + offsetTable2Y,
                    table2Width - 2 * offsetTable2X, table2Height - 2 * offsetTable2Y))) return false;
            if (r.intersects(new Rectangle(table3X + offsetTable3X, table3Y + offsetTable3Y,
                    table3Width - 2 * offsetTable3X, table3Height - 2 * offsetTable3Y))) return false;
            if (r.intersects(new Rectangle(table4X + offsetTable4X, table4Y + offsetTable4Y,
                    table4Width - 2 * offsetTable4X, table4Height - 2 * offsetTable4Y))) return false;
            if (r.intersects(new Rectangle(table5X + offsetTable5X, table5Y + offsetTable5Y,
                    table5Width - 2 * offsetTable5X, table5Height - 2 * offsetTable5Y))) return false;
            if (r.intersects(new Rectangle(table6X + offsetTable6X, table6Y + offsetTable6Y,
                    table6Width - 2 * offsetTable6X, table6Height - 2 * offsetTable6Y))) return false;

            if (r.intersects(new Rectangle(chair1X + offsetChair1X, chair1Y + offsetChair1Y, chair1Width - 2 * offsetChair1X, chair1Height - 2 * offsetChair1Y))) return false;
            if (r.intersects(new Rectangle(chair2X + offsetChair2X, chair2Y + offsetChair2Y, chair2Width - 2 * offsetChair2X, chair2Height - 2 * offsetChair2Y))) return false;
            if (r.intersects(new Rectangle(chair3X + offsetChair3X, chair3Y + offsetChair3Y, chair3Width - 2 * offsetChair3X, chair3Height - 2 * offsetChair3Y))) return false;
            if (r.intersects(new Rectangle(chair4X + offsetChair4X, chair4Y + offsetChair4Y, chair4Width - 2 * offsetChair4X, chair4Height - 2 * offsetChair4Y))) return false;
            if (r.intersects(new Rectangle(chair5X + offsetChair5X, chair5Y + offsetChair5Y, chair5Width - 2 * offsetChair5X, chair5Height - 2 * offsetChair5Y))) return false;
            if (r.intersects(new Rectangle(chair6X + offsetChair6X, chair6Y + offsetChair6Y, chair6Width - 2 * offsetChair6X, chair6Height - 2 * offsetChair6Y))) return false;
            if (r.intersects(new Rectangle(chair7X + offsetChair7X, chair7Y + offsetChair7Y, chair7Width - 2 * offsetChair7X, chair7Height - 2 * offsetChair7Y))) return false;
            if (r.intersects(new Rectangle(chair8X + offsetChair8X, chair8Y + offsetChair8Y, chair8Width - 2 * offsetChair8X, chair8Height - 2 * offsetChair8Y))) return false;
            if (r.intersects(new Rectangle(chair9X + offsetChair9X, chair9Y + offsetChair9Y, chair9Width - 2 * offsetChair9X, chair9Height - 2 * offsetChair9Y))) return false;
            if (r.intersects(new Rectangle(chair10X + offsetChair10X, chair10Y + offsetChair10Y, chair10Width - 2 * offsetChair10X, chair10Height - 2 * offsetChair10Y))) return false;
            if (r.intersects(new Rectangle(chair11X + offsetChair11X, chair11Y + offsetChair11Y, chair11Width - 2 * offsetChair11X, chair11Height - 2 * offsetChair11Y))) return false;
            if (r.intersects(new Rectangle(chair12X + offsetChair12X, chair12Y + offsetChair12Y, chair12Width - 2 * offsetChair12X, chair12Height - 2 * offsetChair12Y))) return false;
            if (r.intersects(new Rectangle(chair13X + offsetChair13X, chair13Y + offsetChair13Y, chair13Width - 2 * offsetChair13X, chair13Height - 2 * offsetChair13Y))) return false;
            if (r.intersects(new Rectangle(chair14X + offsetChair14X, chair14Y + offsetChair14Y, chair14Width - 2 * offsetChair14X, chair14Height - 2 * offsetChair14Y))) return false;
            if (r.intersects(new Rectangle(chair15X + offsetChair15X, chair15Y + offsetChair15Y, chair15Width - 2 * offsetChair15X, chair15Height - 2 * offsetChair15Y))) return false;
            if (r.intersects(new Rectangle(chair16X + offsetChair16X, chair16Y + offsetChair16Y, chair16Width - 2 * offsetChair16X, chair16Height - 2 * offsetChair16Y))) return false;
            if (r.intersects(new Rectangle(chair17X + offsetChair17X, chair17Y + offsetChair17Y, chair17Width - 2 * offsetChair17X, chair17Height - 2 * offsetChair17Y))) return false;
            if (r.intersects(new Rectangle(chair18X + offsetChair18X, chair18Y + offsetChair18Y, chair18Width - 2 * offsetChair18X, chair18Height - 2 * offsetChair18Y))) return false;
            if (r.intersects(new Rectangle(chair19X + offsetChair19X, chair19Y + offsetChair19Y, chair19Width - 2 * offsetChair19X, chair19Height - 2 * offsetChair19Y))) return false;
            if (r.intersects(new Rectangle(chair20X + offsetChair20X, chair20Y + offsetChair20Y, chair20Width - 2 * offsetChair20X, chair20Height - 2 * offsetChair20Y))) return false;
            if (r.intersects(new Rectangle(chair21X + offsetChair21X, chair21Y + offsetChair21Y, chair21Width - 2 * offsetChair21X, chair21Height - 2 * offsetChair21Y))) return false;
            if (r.intersects(new Rectangle(chair22X + offsetChair22X, chair22Y + offsetChair22Y, chair22Width - 2 * offsetChair22X, chair22Height - 2 * offsetChair22Y))) return false;
            if (r.intersects(new Rectangle(chair23X + offsetChair23X, chair23Y + offsetChair23Y, chair23Width - 2 * offsetChair23X, chair23Height - 2 * offsetChair23Y))) return false;
            if (r.intersects(new Rectangle(chair24X + offsetChair24X, chair24Y + offsetChair24Y, chair24Width - 2 * offsetChair24X, chair24Height - 2 * offsetChair24Y))) return false;
            if (r.intersects(new Rectangle(chair25X + offsetChair25X, chair25Y + offsetChair25Y, chair25Width - 2 * offsetChair25X, chair25Height - 2 * offsetChair25Y))) return false;
            if (r.intersects(new Rectangle(chair26X + offsetChair26X, chair26Y + offsetChair26Y, chair26Width - 2 * offsetChair26X, chair26Height - 2 * offsetChair26Y))) return false;
            if (r.intersects(new Rectangle(chair27X + offsetChair27X, chair27Y + offsetChair27Y, chair27Width - 2 * offsetChair27X, chair27Height - 2 * offsetChair27Y))) return false;
            if (r.intersects(new Rectangle(chair28X + offsetChair28X, chair28Y + offsetChair28Y, chair28Width - 2 * offsetChair28X, chair28Height - 2 * offsetChair28Y))) return false;
            if (r.intersects(new Rectangle(chair29X + offsetChair29X, chair29Y + offsetChair29Y, chair29Width - 2 * offsetChair29X, chair29Height - 2 * offsetChair29Y))) return false;
            if (r.intersects(new Rectangle(chair30X + offsetChair30X, chair30Y + offsetChair30Y, chair30Width - 2 * offsetChair30X, chair30Height - 2 * offsetChair30Y))) return false;

            return true;
        }

        @Override
        protected void paintComponent(Graphics g) {
         super.paintComponent(g);

        g.drawImage(backgroundImage, 0, 0, this);


            // Draw teacher's desk with offset
            g.drawImage(deskImage, teacherDeskX + offsetTeacherDeskX, teacherDeskY + offsetTeacherDeskY,
                    deskWidth - 2 * offsetTeacherDeskX, deskHeight - 2 * offsetTeacherDeskY, this);

            // Draw tables with offsets
            g.drawImage(tableImage, table1X + offsetTable1X, table1Y + offsetTable1Y,
                    table1Width - 2 * offsetTable1X, table1Height - 2 * offsetTable1Y, this);
            g.drawImage(tableImage, table2X + offsetTable2X, table2Y + offsetTable2Y,
                    table2Width - 2 * offsetTable2X, table2Height - 2 * offsetTable2Y, this);
            g.drawImage(tableImage, table3X + offsetTable3X, table3Y + offsetTable3Y,
                    table3Width - 2 * offsetTable3X, table3Height - 2 * offsetTable3Y, this);
            g.drawImage(tableImage, table4X + offsetTable4X, table4Y + offsetTable4Y,
                    table4Width - 2 * offsetTable4X, table4Height - 2 * offsetTable4Y, this);
            g.drawImage(tableImage, table5X + offsetTable5X, table5Y + offsetTable5Y,
                    table5Width - 2 * offsetTable5X, table5Height - 2 * offsetTable5Y, this);
            g.drawImage(tableImage, table6X + offsetTable6X, table6Y + offsetTable6Y,
                    table6Width - 2 * offsetTable6X, table6Height - 2 * offsetTable6Y, this);

            // Draw chairs with offsets
            g.drawImage(chairImage, chair1X + offsetChair1X, chair1Y + offsetChair1Y,
                    chair1Width - 2 * offsetChair1X, chair1Height - 2 * offsetChair1Y, this);
            g.drawImage(chairImage, chair2X + offsetChair2X, chair2Y + offsetChair2Y,
                    chair2Width - 2 * offsetChair2X, chair2Height - 2 * offsetChair2Y, this);
            g.drawImage(chairImage, chair3X + offsetChair3X, chair3Y + offsetChair3Y,
                    chair3Width - 2 * offsetChair3X, chair3Height - 2 * offsetChair3Y, this);
            g.drawImage(chairImage, chair4X + offsetChair4X, chair4Y + offsetChair4Y,
                    chair4Width - 2 * offsetChair4X, chair4Height - 2 * offsetChair4Y, this);
            g.drawImage(chairImage, chair5X + offsetChair5X, chair5Y + offsetChair5Y,
                    chair5Width - 2 * offsetChair5X, chair5Height - 2 * offsetChair5Y, this);
            g.drawImage(chairImage, chair6X + offsetChair6X, chair6Y + offsetChair6Y,
                    chair6Width - 2 * offsetChair6X, chair6Height - 2 * offsetChair6Y, this);
            g.drawImage(chairImage, chair7X + offsetChair7X, chair7Y + offsetChair7Y,
                    chair7Width - 2 * offsetChair7X, chair7Height - 2 * offsetChair7Y, this);
            g.drawImage(chairImage, chair8X + offsetChair8X, chair8Y + offsetChair8Y,
                    chair8Width - 2 * offsetChair8X, chair8Height - 2 * offsetChair8Y, this);
            g.drawImage(chairImage, chair9X + offsetChair9X, chair9Y + offsetChair9Y,
                    chair9Width - 2 * offsetChair9X, chair9Height - 2 * offsetChair9Y, this);
            g.drawImage(chairImage, chair10X + offsetChair10X, chair10Y + offsetChair10Y,
                    chair10Width - 2 * offsetChair10X, chair10Height - 2 * offsetChair10Y, this);
            g.drawImage(chairImage, chair11X + offsetChair11X, chair11Y + offsetChair11Y,
                    chair11Width - 2 * offsetChair11X, chair11Height - 2 * offsetChair11Y, this);
            g.drawImage(chairImage, chair12X + offsetChair12X, chair12Y + offsetChair12Y,
                    chair12Width - 2 * offsetChair12X, chair12Height - 2 * offsetChair12Y, this);
            g.drawImage(chairImage, chair13X + offsetChair13X, chair13Y + offsetChair13Y,
                    chair13Width - 2 * offsetChair13X, chair13Height - 2 * offsetChair13Y, this);
            g.drawImage(chairImage, chair14X + offsetChair14X, chair14Y + offsetChair14Y,
                    chair14Width - 2 * offsetChair14X, chair14Height - 2 * offsetChair14Y, this);
            g.drawImage(chairImage, chair15X + offsetChair15X, chair15Y + offsetChair15Y,
                    chair15Width - 2 * offsetChair15X, chair15Height - 2 * offsetChair15Y, this);
            g.drawImage(chairImage, chair16X + offsetChair16X, chair16Y + offsetChair16Y,
                    chair16Width - 2 * offsetChair16X, chair16Height - 2 * offsetChair16Y, this);
            g.drawImage(chairImage, chair17X + offsetChair17X, chair17Y + offsetChair17Y,
                    chair17Width - 2 * offsetChair17X, chair17Height - 2 * offsetChair17Y, this);
            g.drawImage(chairImage, chair18X + offsetChair18X, chair18Y + offsetChair18Y,
                    chair18Width - 2 * offsetChair18X, chair18Height - 2 * offsetChair18Y, this);
            g.drawImage(chairImage, chair19X + offsetChair19X, chair19Y + offsetChair19Y,
                    chair19Width - 2 * offsetChair19X, chair19Height - 2 * offsetChair19Y, this);
            g.drawImage(chairImage, chair20X + offsetChair20X, chair20Y + offsetChair20Y,
                    chair20Width - 2 * offsetChair20X, chair20Height - 2 * offsetChair20Y, this);
            g.drawImage(chairImage, chair21X + offsetChair21X, chair21Y + offsetChair21Y,
                    chair21Width - 2 * offsetChair21X, chair21Height - 2 * offsetChair21Y, this);
            g.drawImage(chairImage, chair22X + offsetChair22X, chair22Y + offsetChair22Y,
                    chair22Width - 2 * offsetChair22X, chair22Height - 2 * offsetChair22Y, this);
            g.drawImage(chairImage, chair23X + offsetChair23X, chair23Y + offsetChair23Y,
                    chair23Width - 2 * offsetChair23X, chair23Height - 2 * offsetChair23Y, this);
            g.drawImage(chairImage, chair24X + offsetChair24X, chair24Y + offsetChair24Y,
                    chair24Width - 2 * offsetChair24X, chair24Height - 2 * offsetChair24Y, this);
            g.drawImage(chairImage, chair25X + offsetChair25X, chair25Y + offsetChair25Y,
                    chair25Width - 2 * offsetChair25X, chair25Height - 2 * offsetChair25Y, this);
            g.drawImage(chairImage, chair26X + offsetChair26X, chair26Y + offsetChair26Y,
                    chair26Width - 2 * offsetChair26X, chair26Height - 2 * offsetChair26Y, this);
            g.drawImage(chairImage, chair27X + offsetChair27X, chair27Y + offsetChair27Y,
                    chair27Width - 2 * offsetChair27X, chair27Height - 2 * offsetChair27Y, this);
            g.drawImage(chairImage, chair28X + offsetChair28X, chair28Y + offsetChair28Y,
                    chair28Width - 2 * offsetChair28X, chair28Height - 2 * offsetChair28Y, this);
            g.drawImage(chairImage, chair29X + offsetChair29X, chair29Y + offsetChair29Y,
                    chair29Width - 2 * offsetChair29X, chair29Height - 2 * offsetChair29Y, this);
            g.drawImage(chairImage, chair30X + offsetChair30X, chair30Y + offsetChair30Y,
                    chair30Width - 2 * offsetChair30X, chair30Height - 2 * offsetChair30Y, this);

            g.drawImage(playerImage, x, y, this);
            g.drawImage(chaserImage, chaserX, chaserY, this);

            if (!classmate1Collected) g.drawImage(classmateImage, classmate1X, classmate1Y, this);
            if (!classmate2Collected) g.drawImage(classmate2Image, classmate2X, classmate2Y, this);
            if (!classmate3Collected) g.drawImage(classmate3Image, classmate3X, classmate3Y, this);
            if (!classmate4Collected) g.drawImage(classmate4Image, classmate4X, classmate4Y, this);
            if (!classmate5Collected) g.drawImage(classmate5Image, classmate5X, classmate5Y, this);

            Graphics2D g2d = (Graphics2D) g.create();
            g.setColor(Color.WHITE);
            g.fillRect(exitX, exitY, exitWidth, exitHeight);
           g.setColor(Color.GREEN.darker());
            g.drawRect(exitX, exitY, exitWidth, exitHeight);

            g.setColor(Color.WHITE);
           g.setFont(new Font("Arial", Font.BOLD, 16));
             FontMetrics fm = g.getFontMetrics();
            String exitText = "EXIT";
           int textX = exitX + (exitWidth - fm.stringWidth(exitText)) / 2;
            int textY = exitY + (exitHeight + fm.getAscent()) / 2 - 8;
              g.drawString(exitText, textX, textY);
        }

        private boolean canMoveTo(int newX, int newY) {
            Rectangle rect = new Rectangle(newX, newY, charWidth, charHeight);

            if (rect.intersects(new Rectangle(teacherDeskX + offsetTeacherDeskX, teacherDeskY + offsetTeacherDeskY,
                    deskWidth - 2 * offsetTeacherDeskX, deskHeight - 2 * offsetTeacherDeskY))) return false;
            if (rect.intersects(new Rectangle(table1X + offsetTable1X, table1Y + offsetTable1Y,
                    table1Width - 2 * offsetTable1X, table1Height - 2 * offsetTable1Y))) return false;
            if (rect.intersects(new Rectangle(table2X + offsetTable2X, table2Y + offsetTable2Y,
                    table2Width - 2 * offsetTable2X, table2Height - 2 * offsetTable2Y))) return false;
            if (rect.intersects(new Rectangle(table3X + offsetTable3X, table3Y + offsetTable3Y,
                    table3Width - 2 * offsetTable3X, table3Height - 2 * offsetTable3Y))) return false;
            if (rect.intersects(new Rectangle(table4X + offsetTable4X, table4Y + offsetTable4Y,
                    table4Width - 2 * offsetTable4X, table4Height - 2 * offsetTable4Y))) return false;
            if (rect.intersects(new Rectangle(table5X + offsetTable5X, table5Y + offsetTable5Y,
                    table5Width - 2 * offsetTable5X, table5Height - 2 * offsetTable5Y))) return false;
            if (rect.intersects(new Rectangle(table6X + offsetTable6X, table6Y + offsetTable6Y,
                    table6Width - 2 * offsetTable6X, table6Height - 2 * offsetTable6Y))) return false;

            if (rect.intersects(new Rectangle(chair1X + offsetChair1X, chair1Y + offsetChair1Y, chair1Width - 2 * offsetChair1X, chair1Height - 2 * offsetChair1Y))) return false;
            if (rect.intersects(new Rectangle(chair2X + offsetChair2X, chair2Y + offsetChair2Y, chair2Width - 2 * offsetChair2X, chair2Height - 2 * offsetChair2Y))) return false;
            if (rect.intersects(new Rectangle(chair3X + offsetChair3X, chair3Y + offsetChair3Y, chair3Width - 2 * offsetChair3X, chair3Height - 2 * offsetChair3Y))) return false;
            if (rect.intersects(new Rectangle(chair4X + offsetChair4X, chair4Y + offsetChair4Y, chair4Width - 2 * offsetChair4X, chair4Height - 2 * offsetChair4Y))) return false;
            if (rect.intersects(new Rectangle(chair5X + offsetChair5X, chair5Y + offsetChair5Y, chair5Width - 2 * offsetChair5X, chair5Height - 2 * offsetChair5Y))) return false;
            if (rect.intersects(new Rectangle(chair6X + offsetChair6X, chair6Y + offsetChair6Y, chair6Width - 2 * offsetChair6X, chair6Height - 2 * offsetChair6Y))) return false;
            if (rect.intersects(new Rectangle(chair7X + offsetChair7X, chair7Y + offsetChair7Y, chair7Width - 2 * offsetChair7X, chair7Height - 2 * offsetChair7Y))) return false;
            if (rect.intersects(new Rectangle(chair8X + offsetChair8X, chair8Y + offsetChair8Y, chair8Width - 2 * offsetChair8X, chair8Height - 2 * offsetChair8Y))) return false;
            if (rect.intersects(new Rectangle(chair9X + offsetChair9X, chair9Y + offsetChair9Y, chair9Width - 2 * offsetChair9X, chair9Height - 2 * offsetChair9Y))) return false;
            if (rect.intersects(new Rectangle(chair10X + offsetChair10X, chair10Y + offsetChair10Y, chair10Width - 2 * offsetChair10X, chair10Height - 2 * offsetChair10Y))) return false;
            if (rect.intersects(new Rectangle(chair11X + offsetChair11X, chair11Y + offsetChair11Y, chair11Width - 2 * offsetChair11X, chair11Height - 2 * offsetChair11Y))) return false;
            if (rect.intersects(new Rectangle(chair12X + offsetChair12X, chair12Y + offsetChair12Y, chair12Width - 2 * offsetChair12X, chair12Height - 2 * offsetChair12Y))) return false;
            if (rect.intersects(new Rectangle(chair13X + offsetChair13X, chair13Y + offsetChair13Y, chair13Width - 2 * offsetChair13X, chair13Height - 2 * offsetChair13Y))) return false;
            if (rect.intersects(new Rectangle(chair14X + offsetChair14X, chair14Y + offsetChair14Y, chair14Width - 2 * offsetChair14X, chair14Height - 2 * offsetChair14Y))) return false;
            if (rect.intersects(new Rectangle(chair15X + offsetChair15X, chair15Y + offsetChair15Y, chair15Width - 2 * offsetChair15X, chair15Height - 2 * offsetChair15Y))) return false;
            if (rect.intersects(new Rectangle(chair16X + offsetChair16X, chair16Y + offsetChair16Y, chair16Width - 2 * offsetChair16X, chair16Height - 2 * offsetChair16Y))) return false;
            if (rect.intersects(new Rectangle(chair17X + offsetChair17X, chair17Y + offsetChair17Y, chair17Width - 2 * offsetChair17X, chair17Height - 2 * offsetChair17Y))) return false;
            if (rect.intersects(new Rectangle(chair18X + offsetChair18X, chair18Y + offsetChair18Y, chair18Width - 2 * offsetChair18X, chair18Height - 2 * offsetChair18Y))) return false;
            if (rect.intersects(new Rectangle(chair19X + offsetChair19X, chair19Y + offsetChair19Y, chair19Width - 2 * offsetChair19X, chair19Height - 2 * offsetChair19Y))) return false;
            if (rect.intersects(new Rectangle(chair20X + offsetChair20X, chair20Y + offsetChair20Y, chair20Width - 2 * offsetChair20X, chair20Height - 2 * offsetChair20Y))) return false;
            if (rect.intersects(new Rectangle(chair21X + offsetChair21X, chair21Y + offsetChair21Y, chair21Width - 2 * offsetChair21X, chair21Height - 2 * offsetChair21Y))) return false;
            if (rect.intersects(new Rectangle(chair22X + offsetChair22X, chair22Y + offsetChair22Y, chair22Width - 2 * offsetChair22X, chair22Height - 2 * offsetChair22Y))) return false;
            if (rect.intersects(new Rectangle(chair23X + offsetChair23X, chair23Y + offsetChair23Y, chair23Width - 2 * offsetChair23X, chair23Height - 2 * offsetChair23Y))) return false;
            if (rect.intersects(new Rectangle(chair24X + offsetChair24X, chair24Y + offsetChair24Y, chair24Width - 2 * offsetChair24X, chair24Height - 2 * offsetChair24Y))) return false;
            if (rect.intersects(new Rectangle(chair25X + offsetChair25X, chair25Y + offsetChair25Y, chair25Width - 2 * offsetChair25X, chair25Height - 2 * offsetChair25Y))) return false;
            if (rect.intersects(new Rectangle(chair26X + offsetChair26X, chair26Y + offsetChair26Y, chair26Width - 2 * offsetChair26X, chair26Height - 2 * offsetChair26Y))) return false;
            if (rect.intersects(new Rectangle(chair27X + offsetChair27X, chair27Y + offsetChair27Y, chair27Width - 2 * offsetChair27X, chair27Height - 2 * offsetChair27Y))) return false;
            if (rect.intersects(new Rectangle(chair28X + offsetChair28X, chair28Y + offsetChair28Y, chair28Width - 2 * offsetChair28X, chair28Height - 2 * offsetChair28Y))) return false;
            if (rect.intersects(new Rectangle(chair29X + offsetChair29X, chair29Y + offsetChair29Y, chair29Width - 2 * offsetChair29X, chair29Height - 2 * offsetChair29Y))) return false;
            if (rect.intersects(new Rectangle(chair30X + offsetChair30X, chair30Y + offsetChair30Y, chair30Width - 2 * offsetChair30X, chair30Height - 2 * offsetChair30Y))) return false;

            return true;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (up && y - speed >= 0 && canMoveTo(x, y - speed)) y -= speed;
            if (down && y + speed + charHeight <= frameHeight && canMoveTo(x, y + speed)) y += speed;
            if (left && x - speed >= 0 && canMoveTo(x - speed, y)) x -= speed;
            if (right && x + speed + charWidth <= frameWidth && canMoveTo(x + speed, y)) x += speed;

            if (chaserX < x && canMoveTo(chaserX + chaserSpeed, chaserY)) chaserX += chaserSpeed;
            else if (chaserX > x && canMoveTo(chaserX - chaserSpeed, chaserY)) chaserX -= chaserSpeed;

            if (chaserY < y && canMoveTo(chaserX, chaserY + chaserSpeed)) chaserY += chaserSpeed;
            else if (chaserY > y && canMoveTo(chaserX, chaserY - chaserSpeed)) chaserY -= chaserSpeed;

            Rectangle playerRect = new Rectangle(x, y, charWidth, charHeight);
            Rectangle chaserRect = new Rectangle(chaserX, chaserY, charWidth, charHeight);
            Rectangle exitRect = new Rectangle(exitX, exitY, exitWidth, exitHeight);

            if (playerRect.intersects(chaserRect)) {
                t.stop();
                if (gameOverListener != null) {
                    gameOverListener.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "GameOver"));
                }
            }

            if (!classmate1Collected && playerRect.intersects(new Rectangle(classmate1X, classmate1Y, classmateWidth, classmateHeight))) {
                classmate1Collected = true;
            }
            if (!classmate2Collected && playerRect.intersects(new Rectangle(classmate2X, classmate2Y, classmateWidth, classmateHeight))) {
                classmate2Collected = true;
            }
            if (!classmate3Collected && playerRect.intersects(new Rectangle(classmate3X, classmate3Y, classmateWidth, classmateHeight))) {
                classmate3Collected = true;
            }
            if (!classmate4Collected && playerRect.intersects(new Rectangle(classmate4X, classmate4Y, classmateWidth, classmateHeight))) {
                classmate4Collected = true;
            }
            if (!classmate5Collected && playerRect.intersects(new Rectangle(classmate5X, classmate5Y, classmateWidth, classmateHeight))) {
                classmate5Collected = true;
            }

            if (playerRect.intersects(exitRect)) {
                if (classmate1Collected && classmate2Collected && classmate3Collected && classmate4Collected && classmate5Collected) {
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
                case KeyEvent.VK_UP: up = true; break;
                case KeyEvent.VK_S:
                case KeyEvent.VK_DOWN: down = true; break;
                case KeyEvent.VK_A:
                case KeyEvent.VK_LEFT: left = true; break;
                case KeyEvent.VK_D:
                case KeyEvent.VK_RIGHT: right = true; break;
            }
        }

        @Override
        public void keyReleased(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_W:
                case KeyEvent.VK_UP: up = false; break;
                case KeyEvent.VK_S:
                case KeyEvent.VK_DOWN: down = false; break;
                case KeyEvent.VK_A:
                case KeyEvent.VK_LEFT: left = false; break;
                case KeyEvent.VK_D:
                case KeyEvent.VK_RIGHT: right = false; break;
            }
        }

        @Override
        public void keyTyped(KeyEvent e) {}
    }
}
