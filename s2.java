import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;

public class s2 {

    private static String ft = "In Colegio de la Purisima Concepcion, silence isn’t just expected—it’s law. But one student walks into the library like it’s his living room—snacks in hand, voice loud, laughter echoing. He ignores the glares. He ignores the signs. He even ignores the librarian’s warning. Crunch. Sip. Laugh. But silence has its guardians. The librarian slams her book shut, fury in her eyes. “NO FOOD! NO NOISE!” Chairs screech. Books tumble. The chase is on. The aisles are narrow, but her rage is faster. Run… or be silenced.";
    private static StringBuilder dt = new StringBuilder();
    private static int ti = 0; 
    private static Clip bc; 
    private static FloatControl vc; 

    public static void main(String[] args) {
        s();
    }

    public static void s() {
        new Thread(() -> playBackgroundMusicWithFadeIn("C:\\Users\\User\\Desktop\\GAME CREATION\\Bg music\\sl2.wav")).start();

        JFrame f = new JFrame("STORYLINE 1 (Level 2)");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1300, 700);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        Image sprite1 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\n" + //
                        "arrator2 .png")
                .getImage().getScaledInstance(480, 480, Image.SCALE_DEFAULT);
        Image sprite2 = new ImageIcon("C:\\Users\\User\\Desktop\\GAME CREATION\\character\\n" + //
                        "arrator2 ani2 .png")
                .getImage().getScaledInstance(480, 480, Image.SCALE_DEFAULT);
        final Image[] currentSprite = {sprite1};

        String ip = "C:\\Users\\User\\Desktop\\GAME CREATION\\bg image\\Storyline bg.png";
        ImageIcon ic = new ImageIcon(ip);
        Image i = ic.getImage().getScaledInstance(1300, 700, Image.SCALE_SMOOTH);

        
        JLabel bgLabel = new JLabel(new ImageIcon(i)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.drawImage(currentSprite[0], 670, 40, null); 

                g.setColor(new Color(200, 220, 255, 180));
                g.fillRect(50, 340, 1150, 300);
                g.setColor(Color.BLACK);
                g.drawRect(50, 340, 1150, 300);

                g.setFont(new Font("Comic Sans MS", Font.ITALIC, 25));
                FontMetrics fm = g.getFontMetrics();
                int padding = 20;
                int startX = 50 + padding;
                int startY = 340 + padding + fm.getAscent();
                int lineHeight = fm.getHeight();
                int maxWidth = 1150 - (padding * 2);

                String[] words = dt.toString().split(" ");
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

        
        new Timer(500, e -> {
            currentSprite[0] = (currentSprite[0] == sprite1) ? sprite2 : sprite1;
            bgLabel.repaint();
        }).start();

        JButton nb = new JButton("GAME...");
        nb.setBounds(1050, 580, 120, 50);
        nb.addActionListener(e -> {
            fadeOutAndStopMusic();
            l2.l(); 
            f.dispose(); 
        });

        bgLabel.add(nb);

        Timer timer = new Timer(50, e -> {
            if (ti < ft.length()) {
                dt.append(ft.charAt(ti));
                ti++;
                bgLabel.repaint();
            }
        });
        timer.start();

        f.setVisible(true);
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
}