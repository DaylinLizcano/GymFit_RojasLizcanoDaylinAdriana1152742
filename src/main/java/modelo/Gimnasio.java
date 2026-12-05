package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Gimnasio {
    
    private ArrayList<Socio> socios;
    private ArrayList<ClaseGrupal> clases;
    
    public Gimnasio(){
        this.clases = new ArrayList<>();
        this.socios = new ArrayList<>();
    }
    
    // METODOS PRIVADOS
    
    private ClaseGrupal buscarClase(String codigo){
        for(ClaseGrupal c: clases){
            if(c.getCodigo().equalsIgnoreCase(codigo)){
                return c;
            }
        }
        return null;
    }
    
    private Socio buscarSocio(String documento){
        for(Socio s: socios){
            if(s.getDocumento().equalsIgnoreCase(documento)){
                return s;
            }
        }
        return null;
    }
    
    private int contarClasesInscritas(String documento){
        int contador = 0;
        for(ClaseGrupal c: clases){
            if(c.estaInscrito(documento)){
                contador ++;
            }
        }
        return contador;
    }

    // RF1. Clases grupales - boton "Registrar clase"
    
    public String registrarClase(String codigo, String nombre, int cupo) {
        
        if(codigo == null || codigo.isEmpty()){
            return "ERROR: el codigo es obligatorio";
        }
        
        if(nombre == null || nombre.isEmpty()){
            return "ERROR: el nombre es obligatorio";
        }
        
        if(buscarClase(codigo) != null){
            return "ERROR: el codigo ya existe";
        }
        
        if(cupo < 1 || cupo > 30){
            return "ERROR: el cupo va de 1 a 30";
        }
        
        ClaseGrupal nueva = new ClaseGrupal(codigo, nombre, cupo);
        clases.add(nueva);
        
        return "registrarClase: " + nueva.getCodigo() + " - " + nueva.getNombre();
    }
    // RF1. Clases grupales - boton "Ver clases"
    
    public String verClases() {
        
        if (clases.isEmpty()) {
            return "No hay clases";
        }
        
        String mensaje = "";
        
        for (ClaseGrupal c : clases) {
            mensaje = mensaje + c.getCodigo() + " - " + c.getNombre() + " (" + c.getInscritos().size() + " de " + c.getCupo() + ")\n";
            
            mensaje = mensaje + "  Inscritos:\n";
            for (Socio s : c.getInscritos()) {
                mensaje = mensaje + "    - " + s.toString() + "\n";
            }
            
            mensaje = mensaje + "  Lista de espera:\n";
            for (Socio s : c.getListaEspera()) {
                mensaje = mensaje + "    - " + s.toString() + "\n";
            }
        } 
        
        return mensaje;
    }
 
    // RF2. Inscribir socio - boton "Inscribir"
    
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {

        if (documento == null || documento.isEmpty() || nombre == null || nombre.isEmpty() || codigoClase == null || codigoClase.isEmpty()) {
            return "ERROR: documento, nombre y codigo de clase son obligatorios";
        }

        ClaseGrupal clase = buscarClase(codigoClase);
        if (clase == null) {
            return "ERROR: la clase debe existir";
        }

        Socio socio = buscarSocio(documento);

        if (socio != null && !socio.getNombre().equalsIgnoreCase(nombre)) {
            return "ERROR: el documento no coincide con el nombre";
        }

        if (clase.estaInscrito(documento)) {
            return "ERROR: este documento ya se encuentra registrado";
        }

        if (clase.estaEnListaEspera(documento)) {
            return "ERROR: se encuentra en espera";
        }

        if (socio != null && socio.getPlan().equalsIgnoreCase("BASICO") && contarClasesInscritas(documento) >= 2) {
            return "ERROR: plan basico con 2 clases";
        }

        if (socio == null) {
            socio = new Socio(documento, nombre, plan);
            socios.add(socio);
        }

        if (clase.hayCupo()) {
            clase.getInscritos().add(socio);
            return "Inscrito (" + clase.getInscritos().size() + "/" + clase.getCupo() + ")";
        } else {
            clase.getListaEspera().add(socio);
            return "Clase llena, espera: posicion " + clase.getListaEspera().size();
        }
    }
    
    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
   public String cancelar(String documento, String codigoClase) {
        if (documento == null || documento.isEmpty() || codigoClase == null || codigoClase.isEmpty()) {
            return "ERROR: documento y codigo de clase son obligatorios";
        }

        ClaseGrupal clase = buscarClase(codigoClase);
        if (clase == null) {
            return "ERROR: " + codigoClase + " no existe";
        }

        Socio socio = buscarSocio(documento);
        if (socio == null) {
            return "ERROR: el socio no existe";
        }

        if (!clase.estaInscrito(documento) && !clase.estaEnListaEspera(documento)) {
            return "ERROR: " + socio.getNombre() + " no esta en " + clase.getCodigo();
        }

        if (clase.estaEnListaEspera(documento)) {
            clase.getListaEspera().remove(socio);
            return socio.getNombre() + " sale de la lista de espera de " + clase.getCodigo();
        }

        clase.getInscritos().remove(socio);
        String mensaje = socio.getNombre() + " sale. ";

        if (clase.getListaEspera().isEmpty()) {
            return mensaje + "No habia nadie en espera";
        }

        Socio elegido = null;
        boolean encontrado = false;

        for (Socio candidato : clase.getListaEspera()) {
            if (!encontrado) {
                if (candidato.getPlan().equalsIgnoreCase("BASICO") && contarClasesInscritas(candidato.getDocumento()) >= 2) {
                    mensaje = mensaje + candidato.getNombre() + " se salta (2 clases). ";
                } else {
                    elegido = candidato;
                    encontrado = true;
                }
            }
        }

        if (elegido != null) {
            clase.getListaEspera().remove(elegido);
            clase.getInscritos().add(elegido);
            mensaje = mensaje + elegido.getNombre() + " pasa a inscrito ("
                    + clase.getInscritos().size() + "/" + clase.getCupo() + ")";
        } else {
            mensaje = mensaje + "Nadie pudo ocupar el cupo";
        }

        return mensaje;
    }
}