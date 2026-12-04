
package modelo;

public class Socio {
    
     private String documento;
     private String nombre;
     private String plan;

    public Socio(String documento, String nombre, String plan) {
        this.documento = documento;
        this.nombre = nombre;
        this.plan = plan;
    }

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPlan() {
        return plan;
    }

    @Override
    public String toString() {
        return "Socio{" + "documento=" + documento + ", nombre=" + nombre + ", plan=" + plan + '}';
    } 
    
}
