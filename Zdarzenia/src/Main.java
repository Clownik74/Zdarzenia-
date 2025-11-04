import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Diagnostyka Zdarzeń");
        frame.setSize(500,400);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JTextArea log = new JTextArea();
        log.setEditable(false);

        JScrollPane scroll = new JScrollPane(log);
        frame.add(scroll, BorderLayout.CENTER);

        JButton btnClear = new JButton("Wyczyść logi");
        frame.add(btnClear, BorderLayout.SOUTH);


        btnClear.addActionListener(e -> log.setText(""));


        HashMap<Character, Integer> licznik = new HashMap<>();


        log.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();

                licznik.put(c, licznik.getOrDefault(c,0)+1);

                log.append("KLAWISZ: Wpisano: " + c +
                        " (razem: " + licznik.get(c) + ")\n");
            }
            @Override public void keyPressed(KeyEvent e) {}
            @Override public void keyReleased(KeyEvent e) {}
        });


        log.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                log.append("MYSZ: Kliknięcie w: " +
                        e.getX() + ", " + e.getY() + "\n");
            }
        });


        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int opcja = JOptionPane.showConfirmDialog(
                        frame,
                        "Czy na pewno zamknąć?",
                        "Zamykanie",
                        JOptionPane.YES_NO_OPTION);

                if(opcja == JOptionPane.YES_OPTION)
                    System.exit(0);
            }
        });

        frame.setVisible(true);
        log.requestFocus();
    }
}
