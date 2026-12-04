package app;

import controlador.ControladorGymFit;
import modelo.Gimnasio;
import vista.VentanaGymFit;

public class Main {
    public static void main(String[] args) {
        Gimnasio modelo = new Gimnasio();
        VentanaGymFit vista = new VentanaGymFit();
        ControladorGymFit controlador = new ControladorGymFit(modelo, vista);
        controlador.iniciar();
    }
}
