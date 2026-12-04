package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del sistema. ENTREGADA POR EL DOCENTE: no necesita modificarla.
 * Solo captura datos (getters) y muestra resultados (mostrar).
 */
public class VentanaGymFit extends JFrame {

    private JTextField txtCodigoClase;
    private JTextField txtNombreClase;
    private JTextField txtCupo;
    private JButton btnRegistrarClase;
    private JButton btnVerClases;
    private JTextField txtDocumento;
    private JTextField txtNombreSocio;
    private JComboBox<String> cmbPlan;
    private JTextField txtClaseInscribir;
    private JButton btnInscribir;
    private JTextField txtDocumentoCancelar;
    private JTextField txtClaseCancelar;
    private JButton btnCancelar;
    private JTextArea areaResultados;

    public VentanaGymFit() {
        setTitle("GYMFIT - Clases grupales y lista de espera");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtCodigoClase = new JTextField();
        txtCodigoClase.setName("txtCodigoClase");
        txtNombreClase = new JTextField();
        txtNombreClase.setName("txtNombreClase");
        txtCupo = new JTextField();
        txtCupo.setName("txtCupo");
        btnRegistrarClase = new JButton("Registrar clase");
        btnRegistrarClase.setActionCommand("REGISTRAR_CLASE");
        btnVerClases = new JButton("Ver clases");
        btnVerClases.setActionCommand("VER_CLASES");
        txtDocumento = new JTextField();
        txtDocumento.setName("txtDocumento");
        txtNombreSocio = new JTextField();
        txtNombreSocio.setName("txtNombreSocio");
        cmbPlan = new JComboBox<>(new String[]{"BASICO", "PREMIUM"});
        cmbPlan.setName("cmbPlan");
        txtClaseInscribir = new JTextField();
        txtClaseInscribir.setName("txtClaseInscribir");
        btnInscribir = new JButton("Inscribir");
        btnInscribir.setActionCommand("INSCRIBIR");
        txtDocumentoCancelar = new JTextField();
        txtDocumentoCancelar.setName("txtDocumentoCancelar");
        txtClaseCancelar = new JTextField();
        txtClaseCancelar.setName("txtClaseCancelar");
        btnCancelar = new JButton("Cancelar inscripcion");
        btnCancelar.setActionCommand("CANCELAR");
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        JPanel p1 = new JPanel(new GridLayout(4, 2, 5, 5));
        p1.setBorder(BorderFactory.createTitledBorder("RF1. Clases grupales"));
        p1.add(new JLabel("Codigo clase:"));
        p1.add(txtCodigoClase);
        p1.add(new JLabel("Nombre:"));
        p1.add(txtNombreClase);
        p1.add(new JLabel("Cupo:"));
        p1.add(txtCupo);
        p1.add(btnRegistrarClase);
        p1.add(btnVerClases);
        columna.add(p1);
        JPanel p2 = new JPanel(new GridLayout(5, 2, 5, 5));
        p2.setBorder(BorderFactory.createTitledBorder("RF2. Inscribir socio"));
        p2.add(new JLabel("Documento:"));
        p2.add(txtDocumento);
        p2.add(new JLabel("Nombre:"));
        p2.add(txtNombreSocio);
        p2.add(new JLabel("Plan:"));
        p2.add(cmbPlan);
        p2.add(new JLabel("Codigo clase:"));
        p2.add(txtClaseInscribir);
        p2.add(new JLabel(""));
        p2.add(btnInscribir);
        columna.add(p2);
        JPanel p3 = new JPanel(new GridLayout(3, 2, 5, 5));
        p3.setBorder(BorderFactory.createTitledBorder("RF3. Cancelar inscripcion"));
        p3.add(new JLabel("Documento:"));
        p3.add(txtDocumentoCancelar);
        p3.add(new JLabel("Codigo clase:"));
        p3.add(txtClaseCancelar);
        p3.add(new JLabel(""));
        p3.add(btnCancelar);
        columna.add(p3);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(columna, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        setLayout(new BorderLayout(8, 8));
        add(izquierda, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    public void agregarOyente(ActionListener oyente) {
        btnRegistrarClase.addActionListener(oyente);
        btnVerClases.addActionListener(oyente);
        btnInscribir.addActionListener(oyente);
        btnCancelar.addActionListener(oyente);
    }

    public String getCodigoClase() {
        return txtCodigoClase.getText().trim();
    }
    public String getNombreClase() {
        return txtNombreClase.getText().trim();
    }
    public String getCupo() {
        return txtCupo.getText().trim();
    }
    public String getDocumento() {
        return txtDocumento.getText().trim();
    }
    public String getNombreSocio() {
        return txtNombreSocio.getText().trim();
    }
    public String getPlan() {
        return (String) cmbPlan.getSelectedItem();
    }
    public String getClaseInscribir() {
        return txtClaseInscribir.getText().trim();
    }
    public String getDocumentoCancelar() {
        return txtDocumentoCancelar.getText().trim();
    }
    public String getClaseCancelar() {
        return txtClaseCancelar.getText().trim();
    }

    public void mostrar(String texto) {
        areaResultados.append(texto + "\n\n");
        areaResultados.setCaretPosition(areaResultados.getDocument().getLength());
    }
}
