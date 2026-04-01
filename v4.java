import java.awt.Color;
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

public class v4 {
    private static Clip cc;  
    private static FloatControl vc;  

    public static void main(String[] args) {
        go();
    }

    public static void go() {
        new Thread(() -> playBackgroundMusicWithFadeIn(
            "C:\\Users\\User\\Desktop\\GAME CREATION\\Bg music\\victory frame.wav"
        )).start();
        JFrame f = new JFrame("Victory");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1200, 700);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        // "Main Menu" button with gray color, not centered (placed at bottom right)
        JButton b = new JButton("Main Menu");
        b.setBounds(500, 500, 150, 50); // Bottom right
        b.setBackground(Color.GRAY);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.addActionListener(e -> {
            fadeOutAndStopMusic();
            mf.lf();  
            f.dispose();  
        });
        f.add(b);

        String ip = "C:\\Users\\User\\Desktop\\GAME CREATION\\bg image\\VICTORY.png";
        ImageIcon ic = new ImageIcon(ip);
        Image i = ic.getImage().getScaledInstance(1200, 700, Image.SCALE_SMOOTH);
        JLabel il = new JLabel(new ImageIcon(i));
        il.setBounds(0, 0, 1200, 700);
        f.add(il);

        f.setVisible(true);
    }

    private static void playBackgroundMusicWithFadeIn(String filepath) {
        try {
            File af = new File(filepath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(af);
            cc = AudioSystem.getClip();
            cc.open(audioStream);

            vc = (FloatControl) cc.getControl(FloatControl.Type.MASTER_GAIN);
            vc.setValue(vc.getMinimum());  

            cc.loop(Clip.LOOP_CONTINUOUSLY);
            cc.start();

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
                if (cc != null && cc.isRunning() && vc != null) {
                    float volume = vc.getValue();
                    while (volume > vc.getMinimum()) {
                        volume -= 2.0f;  
                        vc.setValue(Math.max(volume, vc.getMinimum()));
                        Thread.sleep(50);  
                    }
                    cc.stop();
                    cc.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}