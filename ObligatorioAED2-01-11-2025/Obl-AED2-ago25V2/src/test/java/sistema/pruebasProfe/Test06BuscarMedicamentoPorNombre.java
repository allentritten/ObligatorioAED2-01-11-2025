
package sistema.pruebasProfe;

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
        retorno = s.buscarMedicamentoPorCodigo("");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.buscarMedicamentoPorCodigo(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.buscarMedicamentoPorCodigo("   ");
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
    void buscarMedicamentoPorNombreOk() {

        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        retorno = s.buscarMedicamentoPorNombre("Dolorín");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(1, retorno.getValorInteger());
        assertEquals(Salidas.MED01, retorno.getValorString());

        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);
        retorno = s.buscarMedicamentoPorNombre("Resfríoflash");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(2, retorno.getValorInteger());
        assertEquals(Salidas.MED02, retorno.getValorString());

        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        retorno = s.buscarMedicamentoPorNombre("Antiestresol");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(2, retorno.getValorInteger());
        assertEquals(Salidas.MED03, retorno.getValorString());
    }

}
