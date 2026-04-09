package sistema.pruebasPropias;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test06BuscarMedicamentoPorNombre {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }


    @Test
    void buscarMedicamentoPorNombreError1() {
        retorno = s.buscarMedicamentoPorNombre("");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.buscarMedicamentoPorNombre(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.buscarMedicamentoPorNombre("   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void buscarMedicamentoPorNombreError2() {
        retorno = s.buscarMedicamentoPorNombre("Dolorín");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        retorno = s.buscarMedicamentoPorNombre("Resfríoflash");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }


    @Test
    void buscarMedicamentoPorNombreUnicoOk() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);

        retorno = s.buscarMedicamentoPorNombre("Dolorín");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(1, retorno.getValorInteger());
        assertEquals(Salidas.MED01, retorno.getValorString());
    }

    @Test
    void buscarMedicamentoPorNombreSensibilidadMayusculas() {
        s.registrarMedicamento("COD01", "Dolorin", "2026-09-01", Categoria.VENTA_LIBRE);

        retorno = s.buscarMedicamentoPorNombre("dolorin");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void buscarMedicamentoPorNombreDuplicadoOk() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Dolorín", "2027-09-01", Categoria.RECETA_COMUN);

        retorno = s.buscarMedicamentoPorNombre("Dolorín");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED01, retorno.getValorString());
    }
}
