//Lidija Vujovic 24/037
//Relja Djurovic 24/005

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    private Player player;
    private ArrayList<Enemy> enemies;
    private ArrayList<String> eventLog;

    public Game(Player player) {
        this.player = player;
        this.enemies = new ArrayList<>();
        this.eventLog = new ArrayList<>();
    }

    public Player getPlayer() {
        return player;
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    public ArrayList<String> getEventLog() {
        return eventLog;
    }

    // provjerava sudar izmedju igraca i neprijatelja pozivajuci intersects
    public boolean checkCollision(Player p, Enemy e) {
        return p.intersects(e);
    }

    // smanjuje health igraca za stetu neprijatelja (ne pada ispod 0) i upisuje u eventLog
    public void decreaseHealth(Player p, Enemy e) {
        int steta = e.izracunajStetu();
        int stariHp = p.getHealth();
        int noviHp = stariHp - steta;

        if (noviHp < 0) {
            noviHp = 0; // da ne ode u minus
        }

        p.setHealth(noviHp);

        String poruka = "HIT: " + p.getDisplayName() + " by " + e.getDisplayName() + " for " + steta + " -> HP " + stariHp + " -> " + noviHp;
        eventLog.add(poruka);
    }

    // dodaje neprijatelja u listu i biljezi u dnevnik
    public void addEnemy(Enemy e) {
        if (e == null) {
            throw new IllegalArgumentException("Neprijatelj ne smije biti null!");
        }
        enemies.add(e);
        eventLog.add("ADDED: " + e.getDisplayName());
    }

    // pretrazuje neprijatelje po tipu (toLowerCase i contains da ne gleda velika/mala slova)
    public ArrayList<Enemy> findByType(String query) {
        ArrayList<Enemy> rezultat = new ArrayList<>();
        String trazeno = query.trim().toLowerCase();

        for (Enemy e : enemies) {
            if (e.getType().toLowerCase().contains(trazeno)) {
                rezultat.add(e);
            }
        }
        return rezultat;
    }

    // vraca listu neprijatelja koji se trenutno sudaraju sa igracem
    public ArrayList<Enemy> collidingWithPlayer() {
        ArrayList<Enemy> sudari = new ArrayList<>();
        for (Enemy e : enemies) {
            if (checkCollision(player, e)) {
                sudari.add(e);
            }
        }
        return sudari;
    }

    // prolazi kroz sve neprijatelje i smanjuje health igracu gdje god ima sudara
    public void resolveCollisions() {
        for (Enemy e : enemies) {
            if (checkCollision(player, e)) {
                decreaseHealth(player, e);
            }
        }
    }

    // pretvara jednu liniju iz fajla enemies.txt u objekat Enemy (MeleeEnemy ili BossEnemy)
    // format: tip,klasa,damage,health,x,y,oblik,width,height
    public static Enemy kreirajIzTeksta(String tekst) {
        try {
            String[] djelovi = tekst.split(",");
            if (djelovi.length != 9) {
                throw new IllegalArgumentException("Neispravna linija u fajlu: " + tekst);
            }

            String tip = djelovi[0].trim();
            String klasa = djelovi[1].trim();
            int damage = Integer.parseInt(djelovi[2].trim());
            int health = Integer.parseInt(djelovi[3].trim());
            int x = Integer.parseInt(djelovi[4].trim());
            int y = Integer.parseInt(djelovi[5].trim());
            String oblik = djelovi[6].trim();
            int w = Integer.parseInt(djelovi[7].trim());
            int h = Integer.parseInt(djelovi[8].trim());

            // bira tip kolajdera na osnovu teksta ("square" ili "rectangle")
            Collidable kolajder;
            if (oblik.equalsIgnoreCase("square")) {
                if (w != h) {
                    throw new IllegalArgumentException("Kvadrat mora imati jednaku sirinu i visinu: " + tekst);
                }
                kolajder = new SquareCollider(x, y, w);
            } else if (oblik.equalsIgnoreCase("rectangle")) {
                kolajder = new RectangleCollider(x, y, w, h);
            } else {
                throw new IllegalArgumentException("Nepoznat oblik kolajdera: " + oblik);
            }

            // pravi BossEnemy ili MeleeEnemy
            if (klasa.equalsIgnoreCase("boss")) {
                return new BossEnemy(tip, x, y, kolajder, damage, health);
            } else if (klasa.equalsIgnoreCase("melee")) {
                return new MeleeEnemy(tip, x, y, kolajder, damage, health);
            } else {
                throw new IllegalArgumentException("Nepoznata klasa neprijatelja: " + klasa);
            }
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
            throw new IllegalArgumentException("Neispravna linija u fajlu: " + tekst);
        }
    }

    // cita neprijatelje iz fajla liniju po liniju pomocu Scanner-a
    public static ArrayList<Enemy> loadEnemiesFromFile(String path) {
        ArrayList<Enemy> ucitani = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(path))) {
            boolean prvaLinija = true;
            while (sc.hasNextLine()) {
                String linija = sc.nextLine().trim();
                if (linija.isEmpty()) {
                    continue;
                }
                if (prvaLinija) {
                    prvaLinija = false;
                    continue; // preskacemo zaglavlje
                }
                ucitani.add(kreirajIzTeksta(linija));
            }
        } catch (FileNotFoundException ex) {
            throw new IllegalArgumentException("Fajl nije pronadjen: " + path);
        }
        return ucitani;
    }

    // pravi kompletan tekstualni izvjestaj igre za prikaz u JTextArea
    public String getSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("STATUS: ").append(player).append("\n\n");

        sb.append("NEPRIJATELJI (").append(enemies.size()).append("):\n");
        for (Enemy e : enemies) {
            sb.append("  ").append(e).append("\n");
        }
        sb.append("\n");

        ArrayList<Enemy> sudari = collidingWithPlayer();
        sb.append("U KOLIZIJI SA IGRACEM (").append(sudari.size()).append("):\n");
        for (Enemy e : sudari) {
            sb.append("  ").append(e.getDisplayName()).append("\n");
        }
        sb.append("\n");

        sb.append("LOG:\n");
        for (String log : eventLog) {
            sb.append("  ").append(log).append("\n");
        }
        return sb.toString();
    }

    public void saveToFile(String path) {
        try {
            PrintWriter pisac = new PrintWriter(new FileWriter(path));
            pisac.print(getSummary());
            pisac.close();
        } catch (IOException ex) {
            throw new IllegalArgumentException("Greska pri cuvanju fajla: " + path);
        }
    }

    public static void main(String[] args) {
        Player igrac = new Player("  harry  potter ", 12, 9, 32, 32, 90);
        Game igra = new Game(igrac);

        ArrayList<Enemy> izFajla = loadEnemiesFromFile("enemies.txt");
        for (Enemy e : izFajla) {
            igra.addEnemy(e);
        }

        igra.resolveCollisions();
        System.out.println(igra.getSummary());
    }
}
