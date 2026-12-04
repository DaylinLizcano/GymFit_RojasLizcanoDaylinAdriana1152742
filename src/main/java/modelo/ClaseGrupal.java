

package modelo;

import java.util.ArrayList;

public class ClaseGrupal {
    
    private String codigo;
    private String nombre;
    private int cupo;
    
    private ArrayList<Socio> inscritos;
    private ArrayList<Socio> ListaEspera;

    public ClaseGrupal(String codigo, String nombre, int cupo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupo = cupo;
        
        this.inscritos = new ArrayList<>();
        this.ListaEspera = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupo() {
        return cupo;
    }

    public ArrayList<Socio> getInscritos() {
        return inscritos;
    }

    public ArrayList<Socio> getListaEspera() {
        return ListaEspera;
    }
    
    public boolean hayCupo(){
        return inscritos.size() < cupo;
    }
    
    public boolean estaInscrito(String documento){
        for(Socio s: inscritos){
            if(s.getDocumento().equalsIgnoreCase(documento)){
                return true;
            }
        }
        return false; 
    }
    
    public boolean estaEnListaEspera(String documento){
        for(Socio s: ListaEspera){
            if(s.getDocumento().equalsIgnoreCase(documento)){
                return true;
            }
        }
        return false;
    }
    
    
}
