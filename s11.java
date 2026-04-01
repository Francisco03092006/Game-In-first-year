import java.awt.*;
import java.io.File;
import javax.sound.sampled.*;
import javax.swing.*;

public class s11 {

    private static String fullText = "In Colegio de la Purisima Concepcion, one student dares to defy the rules—no uniform, no fear. He sneaks onto campus, blending with the shadows… but his presence doesn’t go unnoticed. The guard’s eyes lock onto him. A whistle cuts through the silence. “HEY! YOU NAUGHTY STUDENT!” The ground trembles as the chase begins. With every step, the gap between freedom and capture shrinks. No time to think. Run… or be caught.";
    private static StringBuilder displayedText = new StringBuilder();
    private static int textIndex = 0;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            s(); // Launch GUI
        });
    }

    public static void s() {
        JFrame f = new JFrame("STORYLINE 1 (Level 1)");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1300, 700);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        // Load sprite image
        Image sprite = new ImageIcon("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\character\\narrator2.png")
                .getImage().getScaledInstance(480, 480, Image.SCALE_SMOOTH);  

        // Load background image
        String ip = "C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\bg image\\Storyline bg.png";
        ImageIcon ic = new ImageIcon(ip);
        Image i = ic.getImage().getScaledInstance(1300, 700, Image.SCALE_SMOOTH);

        // Custom JLabel with background and text
        JLabel bgLabel = new JLabel(new ImageIcon(i)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.drawImage(sprite, 670, 40, null);

                g.setColor(new Color(200, 220, 255, 180));
                g.fillRect(50, 340, 1150, 300);
                g.setColor(Color.BLACK);
                g.drawRect(50, 340, 1150, 300);

                g.setFont(new Font("Comic Sans MS", Font.ITALIC, 30));
                FontMetrics fm = g.getFontMetrics();
                int padding = 20;
                int startX = 50 + padding;
                int startY = 340 + padding + fm.getAscent();
                int lineHeight = fm.getHeight();
                int maxWidth = 1150 - (padding * 2);

                String[] words = displayedText.toString().split(" ");
                StringBuilder line = new StringBuilder();
                for (String word : words) {
                    String testLine = line + word + " ";
                    int testWidth = fm.stringWidth(testLine);
                    if (testWidth > maxWidth) {
                        g.drawString(line.toString(), startX, startY);
                        line = new StringBuilder(word + " ");
                        startY += lineHeight;
                    } else {
                        line.append(word).append(" ");
                    }
                }
                g.drawString(line.toString(), startX, startY);
            }
        };

        bgLabel.setLayout(null);
        bgLabel.setBounds(0, 0, 1300, 700);
        f.add(bgLabel);

        JButton nb = new JButton("GAME...");
        nb.setBounds(1050, 580, 120, 50);
        nb.addActionListener(e -> {
            l1.l(); // Call your next screen
        });
        bgLabel.add(nb);

        Timer timer = new Timer(50, e -> {
            if (textIndex < fullText.length()) {
                displayedText.append(fullText.charAt(textIndex));
                textIndex++;
                bgLabel.repaint();
            }
        });
        timer.start();

        f.setVisible(true);

        // Start music after frame is shown
        new Thread(() -> playBackgroundMusic("C:\\Users\\Marites Francisco\\Desktop\\GAME CREATION\\Bg music\\sl1.wav")).start();
    }

    private static void playBackgroundMusic(String filepath) {
        try {
            File audioFile = new File(filepath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY); // Repeat audio
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
