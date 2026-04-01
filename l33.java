import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;
import java.io.File;
import java.util.Random;
import javax.sound.sampled.*;
import javax.swing.*;

public class l33 {
    private static Clip bc;
    private static FloatControl vc;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> l());
    }

    public static void l() {
        new Thread(() -> playBackgroundMusicWithFadeIn(
            "C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\Bg music\\level3.wav"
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
        private int x = 50, y = 50; // Starting position
        private boolean up, down, left, right;
        private Timer t;
        private final int charWidth = 25;
        private final int charHeight = 25;
        private final int frameWidth = 1300;
        private final int frameHeight = 700;
        private final int speed = 3; // Increased speed for better gameplay

        // Chaser
        private Image chaserImage;
        private int chaserX = 1200, chaserY = 600;
        private final int chaserSpeed = 2; // Slightly increased chaser speed

        // Classroom furniture images
        private Image deskImage; // Teacher's desk
        private Image tableImage; // Student tables
        private Image chairImage; // Chairs

        // Teacher's desk (positioned at top center)
        private int teacherDeskX = 550, teacherDeskY = 50;
        private final int deskWidth = 200, deskHeight = 80;

        // Student tables - individual variables for each table
        private int table1X = 200, table1Y = 200;
        private int table2X = 800, table2Y = 200;
        private int table3X = 200, table3Y = 350;
        private int table4X = 800, table4Y = 350;
        private int table5X = 200, table5Y = 500;
        private int table6X = 800, table6Y = 500;
        private final int tableWidth = 250, tableHeight = 60;

        // Chairs - individual variables for each chair (27 total)
        // Chairs for table 1 (left side - 3 chairs)
        private int chair1X = 230, chair1Y = 140;
        private int chair2X = 290, chair2Y = 140;
        private int chair3X = 350, chair3Y = 140;

        // Chairs for table 2 (right side - 6 chairs)
        private int chair4X = 830, chair4Y = 140;
        private int chair5X = 890, chair5Y = 140;
        private int chair6X = 950, chair6Y = 140;
        private int chair7X = 830, chair7Y = 270;
        private int chair8X = 890, chair8Y = 270;
        private int chair9X = 950, chair9Y = 270;

        // Chairs for table 3 (left side - 3 chairs)
        private int chair10X = 230, chair10Y = 290;
        private int chair11X = 290, chair11Y = 290;
        private int chair12X = 350, chair12Y = 290;

        // Chairs for table 4 (right side - 6 chairs)
        private int chair13X = 830, chair13Y = 290;
        private int chair14X = 890, chair14Y = 290;
        private int chair15X = 950, chair15Y = 290;
        private int chair16X = 830, chair16Y = 420;
        private int chair17X = 890, chair17Y = 420;
        private int chair18X = 950, chair18Y = 420;

        // Chairs for table 5 (left side - 3 chairs)
        private int chair19X = 230, chair19Y = 440;
        private int chair20X = 290, chair20Y = 440;
        private int chair21X = 350, chair21Y = 440;

        // Chairs for table 6 (right side - 6 chairs)
        private int chair22X = 830, chair22Y = 440;
        private int chair23X = 890, chair23Y = 440;
        private int chair24X = 950, chair24Y = 440;
        private int chair25X = 830, chair25Y = 570;
        private int chair26X = 890, chair26Y = 570;
        private int chair27X = 950, chair27Y = 570;

        private final int chairWidth = 40, chairHeight = 40;

        // Exit area (circular)
        private int exitX = 1200, exitY = 600;
        private final int exitWidth = 80, exitHeight = 80;

        private ActionListener gameOverListener;
        private ActionListener levelCompleteListener;

        // Classmates to collect - individual variables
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

        private final int classmateWidth = 50, classmateHeight = 50;

        private boolean classmate1Collected = false;
        private boolean classmate2Collected = false;
        private boolean classmate3Collected = false;
        private boolean classmate4Collected = false;
        private boolean classmate5Collected = false;

        private Random random = new Random();

        // Score and UI elements
        private int score = 0;
        private int classmatesCollected = 0;
        private final int totalClassmates = 5;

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

            // Load images with error handling
            try {
                backgroundImage = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\level 3\\l3 frame.png").getImage()
                        .getScaledInstance(frameWidth, frameHeight, Image.SCALE_SMOOTH);
                playerImage = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\character\\Male model for game.png").getImage()
                        .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);
                chaserImage = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\character\\sirjooo .png").getImage()
                        .getScaledInstance(charWidth, charHeight, Image.SCALE_SMOOTH);
                
                // Classroom furniture
                deskImage = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\level 3\\LB table.png").getImage()
                        .getScaledInstance(deskWidth, deskHeight, Image.SCALE_SMOOTH);
                tableImage = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\level 3\\lt.png").getImage()
                        .getScaledInstance(tableWidth, tableHeight, Image.SCALE_SMOOTH);
                chairImage = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\level 3\\Chair.png").getImage()
                        .getScaledInstance(chairWidth, chairHeight, Image.SCALE_SMOOTH);

                // Classmate images
                classmateImage = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\character\\Male model 2 for game.png").getImage()
                        .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
                classmate2Image = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\character\\Female model for game.png").getImage()
                        .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
                classmate3Image = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\character\\Female model 3 for game.png").getImage()
                        .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
                classmate4Image = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\character\\Male model 4 for game.png").getImage()
                        .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
                classmate5Image = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\character\\Male model for game.png").getImage()
                        .getScaledInstance(classmateWidth, classmateHeight, Image.SCALE_SMOOTH);
            } catch (Exception e) {
                System.err.println("Error loading images: " + e.getMessage());
            }

            // Initialize classmate positions randomly but avoiding obstacles
            initializeClassmatePositions();

            t = new Timer(16, this); // Smoother animation at ~60 FPS
            t.start();
        }

        private void initializeClassmatePositions() {
            int margin = 100;
            int attempts = 0;
            int maxAttempts = 100;

            // Initialize classmate 1
            do {
                classmate1X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate1Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate1X, classmate1Y) && attempts < maxAttempts);

            // Initialize classmate 2
            attempts = 0;
            do {
                classmate2X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate2Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate2X, classmate2Y) && attempts < maxAttempts);

            // Initialize classmate 3
            attempts = 0;
            do {
                classmate3X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate3Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate3X, classmate3Y) && attempts < maxAttempts);

            // Initialize classmate 4
            attempts = 0;
            do {
                classmate4X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate4Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate4X, classmate4Y) && attempts < maxAttempts);

            // Initialize classmate 5
            attempts = 0;
            do {
                classmate5X = margin + random.nextInt(frameWidth - classmateWidth - 2 * margin);
                classmate5Y = margin + random.nextInt(frameHeight - classmateHeight - 2 * margin);
                attempts++;
            } while (!isValidClassmatePosition(classmate5X, classmate5Y) && attempts < maxAttempts);
        }

        private boolean isValidClassmatePosition(int x, int y) {
            Rectangle classmateRect = new Rectangle(x, y, classmateWidth, classmateHeight);
            
            // Check against all obstacles
            if (classmateRect.intersects(new Rectangle(teacherDeskX, teacherDeskY, deskWidth, deskHeight))) return false;
            
            // Check against all tables
            if (classmateRect.intersects(new Rectangle(table1X, table1Y, tableWidth, tableHeight))) return false;
            if (classmateRect.intersects(new Rectangle(table2X, table2Y, tableWidth, tableHeight))) return false;
            if (classmateRect.intersects(new Rectangle(table3X, table3Y, tableWidth, tableHeight))) return false;
            if (classmateRect.intersects(new Rectangle(table4X, table4Y, tableWidth, tableHeight))) return false;
            if (classmateRect.intersects(new Rectangle(table5X, table5Y, tableWidth, tableHeight))) return false;
            if (classmateRect.intersects(new Rectangle(table6X, table6Y, tableWidth, tableHeight))) return false;
            
            // Check against all chairs
            if (classmateRect.intersects(new Rectangle(chair1X, chair1Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair2X, chair2Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair3X, chair3Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair4X, chair4Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair5X, chair5Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair6X, chair6Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair7X, chair7Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair8X, chair8Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair9X, chair9Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair10X, chair10Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair11X, chair11Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair12X, chair12Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair13X, chair13Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair14X, chair14Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair15X, chair15Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair16X, chair16Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair17X, chair17Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair18X, chair18Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair19X, chair19Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair20X, chair20Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair21X, chair21Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair22X, chair22Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair23X, chair23Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair24X, chair24Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair25X, chair25Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair26X, chair26Y, chairWidth, chairHeight))) return false;
            if (classmateRect.intersects(new Rectangle(chair27X, chair27Y, chairWidth, chairHeight))) return false;
            
            return true;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Draw background
            g.drawImage(backgroundImage, 0, 0, this);

            // Draw teacher's desk
            g.drawImage(deskImage, teacherDeskX, teacherDeskY, this);

            // Draw all student tables
            g.drawImage(tableImage, table1X, table1Y, this);
            g.drawImage(tableImage, table2X, table2Y, this);
            g.drawImage(tableImage, table3X, table3Y, this);
            g.drawImage(tableImage, table4X, table4Y, this);
            g.drawImage(tableImage, table5X, table5Y, this);
            g.drawImage(tableImage, table6X, table6Y, this);

            // Draw all chairs
            g.drawImage(chairImage, chair1X, chair1Y, this);
            g.drawImage(chairImage, chair2X, chair2Y, this);
            g.drawImage(chairImage, chair3X, chair3Y, this);
            g.drawImage(chairImage, chair4X, chair4Y, this);
            g.drawImage(chairImage, chair5X, chair5Y, this);
            g.drawImage(chairImage, chair6X, chair6Y, this);
            g.drawImage(chairImage, chair7X, chair7Y, this);
            g.drawImage(chairImage, chair8X, chair8Y, this);
            g.drawImage(chairImage, chair9X, chair9Y, this);
            g.drawImage(chairImage, chair10X, chair10Y, this);
            g.drawImage(chairImage, chair11X, chair11Y, this);
            g.drawImage(chairImage, chair12X, chair12Y, this);
            g.drawImage(chairImage, chair13X, chair13Y, this);
            g.drawImage(chairImage, chair14X, chair14Y, this);
            g.drawImage(chairImage, chair15X, chair15Y, this);
            g.drawImage(chairImage, chair16X, chair16Y, this);
            g.drawImage(chairImage, chair17X, chair17Y, this);
            g.drawImage(chairImage, chair18X, chair18Y, this);
            g.drawImage(chairImage, chair19X, chair19Y, this);
            g.drawImage(chairImage, chair20X, chair20Y, this);
            g.drawImage(chairImage, chair21X, chair21Y, this);
            g.drawImage(chairImage, chair22X, chair22Y, this);
            g.drawImage(chairImage, chair23X, chair23Y, this);
            g.drawImage(chairImage, chair24X, chair24Y, this);
            g.drawImage(chairImage, chair25X, chair25Y, this);
            g.drawImage(chairImage, chair26X, chair26Y, this);
            g.drawImage(chairImage, chair27X, chair27Y, this);

            // Draw player and chaser
            g.drawImage(playerImage, x, y, this);
            g.drawImage(chaserImage, chaserX, chaserY, this);

            // Draw classmates if not collected
            if (!classmate1Collected) {
                g.drawImage(classmateImage, classmate1X, classmate1Y, this);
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

            // Draw exit as a circle
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(Color.GREEN);
            g2d.setStroke(new BasicStroke(3));
            Shape exitCircle = new Ellipse2D.Double(exitX, exitY, exitWidth, exitHeight);
            g2d.fill(exitCircle);
            g2d.setColor(Color.green);
            g2d.draw(exitCircle);
            
            // Draw EXIT text
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics fm = g2d.getFontMetrics();
            String exitText = "EXIT";
            int textX = exitX + (exitWidth - fm.stringWidth(exitText)) / 2;
            int textY = exitY + (exitHeight + fm.getAscent()) / 2;
            g2d.drawString(exitText, textX, textY);
            g2d.dispose();

            // Draw UI elements
            drawUI(g);
        }

        private void drawUI(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Draw semi-transparent background for UI
            g2d.setColor(new Color(0, 0, 0, 150));
            g2d.fillRoundRect(10, 10, 300, 80, 10, 10);
            
            // Draw UI text
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.drawString("Classmates Collected: " + getClassmatesCollected() + "/" + totalClassmates, 20, 35);
            g2d.drawString("Score: " + score, 20, 55);
            g2d.drawString("Use WASD or Arrow Keys to move", 20, 75);
            
            // Show completion message if all classmates collected
            if (getClassmatesCollected() == totalClassmates) {
                g2d.setColor(new Color(0, 255, 0, 200));
                g2d.fillRoundRect(frameWidth/2 - 150, frameHeight/2 - 50, 300, 100, 15, 15);
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("Arial", Font.BOLD, 18));
                FontMetrics fm = g2d.getFontMetrics();
                String message = "All classmates rescued!";
                String instruction = "Go to the EXIT!";
                g2d.drawString(message, frameWidth/2 - fm.stringWidth(message)/2, frameHeight/2 - 15);
                g2d.drawString(instruction, frameWidth/2 - fm.stringWidth(instruction)/2, frameHeight/2 + 15);
            }
            
            g2d.dispose();
        }

        private int getClassmatesCollected() {
            int count = 0;
            if (classmate1Collected) count++;
            if (classmate2Collected) count++;
            if (classmate3Collected) count++;
            if (classmate4Collected) count++;
            if (classmate5Collected) count++;
            return count;
        }

        private boolean canMoveTo(int newX, int newY) {
            Rectangle rect = new Rectangle(newX, newY, charWidth, charHeight);
            
            // Check boundaries
            if (newX < 0 || newY < 0 || newX + charWidth > frameWidth || newY + charHeight > frameHeight) {
                return false;
            }
            
            // Check teacher's desk
            if (rect.intersects(new Rectangle(teacherDeskX, teacherDeskY, deskWidth, deskHeight))) return false;
            
            // Check all tables
            if (rect.intersects(new Rectangle(table1X, table1Y, tableWidth, tableHeight))) return false;
            if (rect.intersects(new Rectangle(table2X, table2Y, tableWidth, tableHeight))) return false;
            if (rect.intersects(new Rectangle(table3X, table3Y, tableWidth, tableHeight))) return false;
            if (rect.intersects(new Rectangle(table4X, table4Y, tableWidth, tableHeight))) return false;
            if (rect.intersects(new Rectangle(table5X, table5Y, tableWidth, tableHeight))) return false;
            if (rect.intersects(new Rectangle(table6X, table6Y, tableWidth, tableHeight))) return false;
            
            // Check all chairs
            if (rect.intersects(new Rectangle(chair1X, chair1Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair2X, chair2Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair3X, chair3Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair4X, chair4Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair5X, chair5Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair6X, chair6Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair7X, chair7Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair8X, chair8Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair9X, chair9Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair10X, chair10Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair11X, chair11Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair12X, chair12Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair13X, chair13Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair14X, chair14Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair15X, chair15Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair16X, chair16Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair17X, chair17Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair18X, chair18Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair19X, chair19Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair20X, chair20Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair21X, chair21Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair22X, chair22Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair23X, chair23Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair24X, chair24Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair25X, chair25Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair26X, chair26Y, chairWidth, chairHeight))) return false;
            if (rect.intersects(new Rectangle(chair27X, chair27Y, chairWidth, chairHeight))) return false;

            return true;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // Player movement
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

            // Chaser AI - follows player but avoids obstacles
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

            // Collision detection
            Rectangle playerRect = new Rectangle(x, y, charWidth, charHeight);
            Rectangle chaserRect = new Rectangle(chaserX, chaserY, charWidth, charHeight);
            Rectangle exitRect = new Rectangle(exitX, exitY, exitWidth, exitHeight);

            // Game over if caught by chaser
            if (playerRect.intersects(chaserRect)) {
                t.stop();
                if (gameOverListener != null) {
                    gameOverListener.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "GameOver"));
                }
            }

            // Collect classmates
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

            // Exit condition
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