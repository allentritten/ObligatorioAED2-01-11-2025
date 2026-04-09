package dominio;

import interfaz.Categoria;

import java.util.Objects;

public class Medicamento implements Comparable<Medicamento> {
    private String codigo;
    private String nombre;
    private String fechaVencimiento;
    private Categoria categoria;

    public Medicamento(String codigo, String nombre, String fechaVencimiento, Categoria categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaVencimiento = fechaVencimiento;
        this.categoria = categoria;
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

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public int compareTo(Medicamento o) {
        return this.codigo.compareTo(o.getCodigo());
    }

    @Override
    public String toString() {
        return codigo + ";" + nombre + ";" + fechaVencimiento + ";" + categoria.getTexto();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Medicamento that = (Medicamento) o;
        return Objects.equals(codigo, that.codigo); //&& Objects.equals(nombre, that.nombre) && Objects.equals(fechaVencimiento, that.fechaVencimiento) && categoria == that.categoria;
    }

    public boolean validarFecha(String fecha){
        return this.validarFormatoFecha(fecha);
    }
    private boolean validarFormatoFecha(String fecha) {
        // Expresión regular: 4 dígitos para el año, 2 para el mes, 2 para el día
        String regex = "^\\d{4}-\\d{2}-\\d{2}$";
        return fecha != null && fecha.matches(regex);
    }
}
