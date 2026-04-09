package dominio;

import java.util.Objects;

public class WrapperMedicamento implements Comparable<WrapperMedicamento> {
    private Medicamento medicamento;

    public WrapperMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }

    public WrapperMedicamento(String nombre) {
        this.medicamento = new Medicamento("", nombre, "", null);
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    @Override
    public String toString() {
        return medicamento.toString();
    }

    @Override
    public int compareTo(WrapperMedicamento o) {
        return this.medicamento.getNombre().compareTo(o.medicamento.getNombre());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WrapperMedicamento that = (WrapperMedicamento) o;
        return Objects.equals(medicamento.getNombre(), that.medicamento.getNombre());
    }

    @Override
    public int hashCode() {
        return Objects.hash(medicamento);
    }
}
