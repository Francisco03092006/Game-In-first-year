import java.awt.Font;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.swing.*;

public class mf {
    private static Clip bc;  
    private static FloatControl vc;  
    private static final String DATA_FILE = "players.txt";
    private static Map<String, Integer> playersData = new LinkedHashMap<>();

    public static void main(String[] args) {
        new Thread(() -> playBackgroundMusicWithFadeIn(
            "C:\\Users\\User\\Desktop\\GAME CREATION\\Bg music\\main menu.wav"
        )).start();

        loadPlayersData();
        lf();
    }

    private static void loadPlayersData() {
        playersData.clear();
        File f = new File(DATA_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    int progress = 0;
                    try {
                        progress = Integer.parseInt(parts[1].trim());
                    } catch (NumberFormatException e) {
                    }
                    playersData.put(name, progress);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void savePlayersData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Map.Entry<String, Integer> entry : playersData.entrySet()) {
                bw.write(entry.getKey() + ":" + entry.getValue());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void lf() {
        JFrame f = new JFrame("LOGIN");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(1200, 700);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        JLabel label = new JLabel("SELECT PLAYER OR ENTER NEW NAME:");
        label.setFont(new Font("Georgia", Font.ITALIC, 18));  
        label.setBounds(450, 250, 400, 30);
        f.add(label);

        JComboBox<String> playerCombo = new JComboBox<>();
        playerCombo.setBounds(480, 290, 270, 30);
        playerCombo.setEditable(false);
        for (String pname : playersData.keySet()) {
            playerCombo.addItem(pname);
        }
        f.add(playerCombo);

        JTextField newPlayerNameField = new JTextField();
        newPlayerNameField.setBounds(480, 330, 270, 30);
        newPlayerNameField.setToolTipText("Enter new player name here");
        f.add(newPlayerNameField);

        JButton b = new JButton("START");
        b.setFont(new Font("Arial", Font.ITALIC, 20));
        b.setBounds(500, 400, 160, 70);
        b.addActionListener(e -> {
            String selectedPlayer = (String)playerCombo.getSelectedItem();
            String inputName = newPlayerNameField.getText().trim();

            String playerName;
            if (!inputName.isEmpty()) {
                playerName = inputName;
                if (!playersData.containsKey(playerName)) {
                    playersData.put(playerName, 0); // new player, progress=0
                    JOptionPane.showMessageDialog(f, "New player created: " + playerName);
                } else {
                    JOptionPane.showMessageDialog(f, "Continuing existing player: " + playerName);
                }
            } else if (selectedPlayer != null) {
                playerName = selectedPlayer;
                JOptionPane.showMessageDialog(f, "Continuing player: " + playerName);
            } else {
                JOptionPane.showMessageDialog(f, "Please select or enter a player name.");
                return;
            }

            savePlayersData();

            fadeOutAndStopMusic();

            int progress = playersData.getOrDefault(playerName, 0);
            System.out.println("Loaded progress for " + playerName + ": " + progress);

            s1.s();

            f.dispose();
        });
        f.add(b);

        JButton b2 = new JButton("EXIT");
        b2.setFont(new Font("Arial", Font.ITALIC, 20));
        b2.setBounds(510, 500, 150, 50);
        b2.addActionListener(e -> System.exit(0));
        f.add(b2);

        String bip = "C:\\Users\\User\\Desktop\\GAME CREATION\\bg image\\START Buttom.png";
        ImageIcon bi = new ImageIcon(bip);
        Image sbi = bi.getImage().getScaledInstance(180, 70, Image.SCALE_SMOOTH);
        b.setIcon(new ImageIcon(sbi));

        String ip = "C:\\Users\\User\\Desktop\\GAME CREATION\\bg image\\Mainframe.png";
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

