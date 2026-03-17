import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class FrmJuego extends JFrame {

    JPanel pnlJugador1, pnlJugador2;
    Jugador jugador1 = new Jugador();
    Jugador jugador2 = new Jugador();
    JTabbedPane tpJugadores;

    public FrmJuego() {

        setSize(500, 300);
        setTitle("Juego de Cartas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        add(btnRepartir);

        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        add(btnVerificar);

        tpJugadores = new JTabbedPane();
        tpJugadores.setBounds(10, 50, 460, 200);
        add(tpJugadores);

        pnlJugador1 = new JPanel();
        pnlJugador1.setBackground(new Color(0, 255, 0));

        pnlJugador2 = new JPanel();
        pnlJugador2.setBackground(new Color(0, 255, 255));

        tpJugadores.addTab("Jugador 1", pnlJugador1);
        tpJugadores.addTab("Jugador 2", pnlJugador2);

        btnRepartir.addActionListener(e -> repartir());
        btnVerificar.addActionListener(e -> verificar());
    }

    private void repartir() {
        jugador1.repartir();
        jugador2.repartir();

        jugador1.mostrar(pnlJugador1);
        jugador2.mostrar(pnlJugador2);
    }

    private void verificar() {

        String grupos1 = jugador1.getGrupos();
        String grupos2 = jugador2.getGrupos();

        int total1 = jugador1.contarGrupos();
        int total2 = jugador2.contarGrupos();

        String ganador;

        if (total1 > total2) {
            ganador = "Gana Jugador 1";
        } else if (total2 > total1) {
            ganador = "Gana Jugador 2";
        } else {
            ganador = "Empate";
        }

        String mensaje = "Jugador 1:\n" + grupos1 +
                "\n\nJugador 2:\n" + grupos2 +
                "\n\nResultado: " + ganador;

        JOptionPane.showMessageDialog(null, mensaje);
    }
}