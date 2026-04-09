package dominio;

import java.util.Objects;

public class Farmacia implements Comparable<Farmacia> {
    private String codigo;
    private String nombre;

    public Farmacia(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    //constructor que sirve para hacer búsqueda
    public Farmacia(String codigo){
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return codigo + ";" + nombre;
    }

    @Override
    public int compareTo(Farmacia o) {
        if (this.codigo == null && o.codigo == null) return 0;
        if (this.codigo == null) return -1;
        if (o.codigo == null) return 1;
        return this.codigo.compareToIgnoreCase(o.codigo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Farmacia farmacia = (Farmacia) o;
        return codigo != null && codigo.equalsIgnoreCase(farmacia.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo == null ? null : codigo.toLowerCase());
    }
}
