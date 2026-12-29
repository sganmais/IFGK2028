import javax.swing.*;
import java.awt.*;

/**
 * Eine einfache grafische Oberfläche (GUI) für die Musik-App SoundQ (Startgerüst).
 * <p>
 * Die Oberfläche speichert selbst keine Songs. Sie ruft nur Methoden des
 * Players auf und zeigt an, was der Player liefert.
 * <p>
 * Starten in BlueJ: erst ein Player-Objekt erzeugen und beispielLaden()
 * aufrufen, dann new SoundQGUI(player) mit diesem Objekt als Parameter.
 *
 * @author SoundQ-Team (Q1 Informatik)
 * @version 2027-02
 */
public class SoundQGUI extends JFrame {

    private Player player;          // der Player mit der ganzen Logik
    private JLabel anzeigeAktuell;  // Textfeld: Was läuft gerade?
    private JLabel anzeigeNaechster;
    private JLabel anzeigeInfo;

    /**
     * Erzeugt die Oberfläche und macht sie sichtbar.
     *
     * @param pPlayer der Player, der bedient werden soll
     */
    public SoundQGUI(Player pPlayer) {
        player = pPlayer;

        // 1. Programmfenster einstellen
        setTitle("SoundQ");
        setSize(480, 260);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); // schließt nur die Oberfläche, nicht BlueJ

        // 2. Anzeigen anlegen (untereinander)
        anzeigeAktuell = new JLabel("", JLabel.CENTER);
        anzeigeAktuell.setFont(new Font("SansSerif", Font.BOLD, 22));
        anzeigeNaechster = new JLabel("", JLabel.CENTER);
        anzeigeInfo = new JLabel("", JLabel.CENTER);
        JPanel anzeigen = new JPanel(new GridLayout(3, 1));
        anzeigen.add(anzeigeAktuell);
        anzeigen.add(anzeigeNaechster);
        anzeigen.add(anzeigeInfo);

        // 3. Knöpfe anlegen (nebeneinander)
        JButton knopfZurueck = new JButton("Zurück");
        JButton knopfWeiter = new JButton("Weiter");
        JPanel knoepfe = new JPanel();
        knoepfe.add(knopfZurueck);
        knoepfe.add(knopfWeiter);
        // HIER: eigenen Knopf anlegen und zu knoepfe hinzufügen

        // 4. Festlegen, welche Methode bei einem Klick aufgerufen wird
        knopfZurueck.addActionListener(e -> zurueckGeklickt());
        knopfWeiter.addActionListener(e -> weiterGeklickt());
        // HIER: eigenen Knopf mit einer eigenen Methode verbinden

        // 5. Alles in das Programmfenster setzen und anzeigen
        add(anzeigen, BorderLayout.CENTER);
        add(knoepfe, BorderLayout.SOUTH);
        aktualisieren();
        setVisible(true);
    }

    /**
     * Wird beim Klick auf "Weiter" aufgerufen.
     */
    private void weiterGeklickt() {
        player.naechsterSong();
        aktualisieren();
    }

    /**
     * Wird beim Klick auf "Zurück" aufgerufen.
     */
    private void zurueckGeklickt() {
        player.zurueck();
        aktualisieren();
    }

    /**
     * Holt die Daten neu vom Player und schreibt sie in die Anzeigen.
     * Nach jeder Änderung am Player muss diese Methode aufgerufen werden.
     */
    private void aktualisieren() {
        anzeigeAktuell.setText(alsText(player.gibAktuellenSong()));
        anzeigeNaechster.setText("Als Nächstes: " + alsText(player.gibVorderenSong()));
        anzeigeInfo.setText(player.gibAnzahlInWarteschlange() + " Songs in der Warteschlange");
    }

    /**
     * Liefert Titel und Interpret von pSong als Text.
     * Falls pSong gleich null ist, wird "kein Song" geliefert.
     *
     * @param pSong der Song oder null
     * @return der Text für die Anzeige
     */
    private String alsText(Song pSong) {
        if (pSong == null) {
            return "kein Song";
        }
        return pSong.getTitel() + " (" + pSong.getInterpret() + ")";
    }
}
