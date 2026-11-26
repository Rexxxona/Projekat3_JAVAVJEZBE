//Lidija Vujovic 24/037
//Relja Djurovic 24/005

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class GameGUI extends JFrame {
    private JTextField tfIme;
    private JTextField tfHealth;
    private JTextField tfX;
    private JTextField tfY;
    private JComboBox<String> cbKolajder;
    private JButton btnPokreni;
    private JButton btnSacuvaj;
    private JTextArea taRezultat;

    private Game trenutnaIgra;

    public GameGUI() {
        super("Game Setup");
        setSize(700, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 2));

        // lijeva strana - unos igraca i dugmad
        JPanel lijeviPanel = new JPanel(new BorderLayout());

        JPanel formaPanel = new JPanel(new GridLayout(5, 2));
        tfIme = new JTextField(15);
        tfHealth = new JTextField(15);
        tfX = new JTextField(15);
        tfY = new JTextField(15);
        cbKolajder = new JComboBox<>(new String[] {
            "Pravougaonik 32x32",
            "Pravougaonik 40x24",
            "Kvadrat 32x32"
        });

        formaPanel.add(new JLabel("Ime:"));
        formaPanel.add(tfIme);
        formaPanel.add(new JLabel("Health (0-100):"));
        formaPanel.add(tfHealth);
        formaPanel.add(new JLabel("X pozicija:"));
        formaPanel.add(tfX);
        formaPanel.add(new JLabel("Y pozicija:"));
        formaPanel.add(tfY);
        formaPanel.add(new JLabel("Kolajder:"));
        formaPanel.add(cbKolajder);

        // dugmad dolje
        JPanel dugmadPanel = new JPanel(new GridLayout(2, 1));
        btnPokreni = new JButton("Pokreni igru");
        btnSacuvaj = new JButton("Sacuvaj");
        dugmadPanel.add(btnPokreni);
        dugmadPanel.add(btnSacuvaj);

        lijeviPanel.add(formaPanel, BorderLayout.CENTER);
        lijeviPanel.add(dugmadPanel, BorderLayout.SOUTH);

        // desna strana - rezultat
        JPanel desniPanel = new JPanel(new BorderLayout());
        taRezultat = new JTextArea();
        taRezultat.setEditable(false);
        desniPanel.add(new JScrollPane(taRezultat), BorderLayout.CENTER);

        add(lijeviPanel);
        add(desniPanel);

        ObradjivacDogadjaja obradjivac = new ObradjivacDogadjaja();
        btnPokreni.addActionListener(obradjivac);
        btnSacuvaj.addActionListener(obradjivac);
    }

    private void pokreniIgru() {
        try {
            String ime = tfIme.getText();
            int health = Integer.parseInt(tfHealth.getText().trim());
            int x = Integer.parseInt(tfX.getText().trim());
            int y = Integer.parseInt(tfY.getText().trim());

            String izbor = (String) cbKolajder.getSelectedItem();
            Collidable kolajder;
            if (izbor.equals("Pravougaonik 40x24")) {
                kolajder = new RectangleCollider(x, y, 40, 24);
            } else if (izbor.equals("Kvadrat 32x32")) {
                kolajder = new SquareCollider(x, y, 32);
            } else {
                kolajder = new RectangleCollider(x, y, 32, 32);
            }

            Player igrac = new Player(ime, x, y, kolajder, health);
            trenutnaIgra = new Game(igrac);

            ArrayList<Enemy> neprijatelji = Game.loadEnemiesFromFile("enemies.txt");
            for (Enemy en : neprijatelji) {
                trenutnaIgra.addEnemy(en);
            }

            trenutnaIgra.resolveCollisions();
            taRezultat.setText(trenutnaIgra.getSummary());

            if (igrac.getHealth() > 0) {
                JOptionPane.showMessageDialog(null, "Igrac " + igrac.getName() + " je prezivio sa " + igrac.getHealth() + " HP!", "Kraj igre", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Igrac " + igrac.getName() + " je porazen!", "Kraj igre", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Health, X i Y moraju biti cijeli brojevi!", "Greska pri unosu", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }

    private class ObradjivacDogadjaja implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnPokreni) {
                pokreniIgru();
            }
            if (e.getSource() == btnSacuvaj) {
                
            }
        }
    }

    public static void main(String[] args) {
        GameGUI forma = new GameGUI();
        forma.setVisible(true);
    }
}
