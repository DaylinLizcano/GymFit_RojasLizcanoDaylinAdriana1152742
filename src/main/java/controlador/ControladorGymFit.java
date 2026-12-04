package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Gimnasio;
import vista.VentanaGymFit;

/**
 * Controlador. ENTREGADO POR EL DOCENTE: no necesita modificarlo.
 * Lee los datos de la ventana, llama al modelo y muestra lo que el modelo responde.
 * Si un campo numerico no es un numero, se envia -1 al modelo: el modelo debe rechazarlo.
 */
public class ControladorGymFit implements ActionListener {

    private Gimnasio modelo;
    private VentanaGymFit vista;

    public ControladorGymFit(Gimnasio modelo, VentanaGymFit vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.agregarOyente(this);
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "REGISTRAR_CLASE":
                vista.mostrar(modelo.registrarClase(vista.getCodigoClase(), vista.getNombreClase(), leerEntero(vista.getCupo())));
                break;
            case "VER_CLASES":
                vista.mostrar(modelo.verClases());
                break;
            case "INSCRIBIR":
                vista.mostrar(modelo.inscribir(vista.getDocumento(), vista.getNombreSocio(), vista.getPlan(), vista.getClaseInscribir()));
                break;
            case "CANCELAR":
                vista.mostrar(modelo.cancelar(vista.getDocumentoCancelar(), vista.getClaseCancelar()));
                break;
        }
    }

    private int leerEntero(String texto) {
        if (texto.isEmpty()) return -1;
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) return -1;
        }
        return texto.length() > 9 ? -1 : Integer.parseInt(texto);
    }

    private double leerDecimal(String texto) {
        if (texto.isEmpty()) return -1;
        int puntos = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '.') puntos++;
            else if (!Character.isDigit(c)) return -1;
        }
        if (puntos > 1 || texto.equals(".")) return -1;
        return Double.parseDouble(texto);
    }
}
