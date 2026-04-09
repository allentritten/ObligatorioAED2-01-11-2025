
package sistema.pruebasProfe;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test07ListarMedicamentoPorNombreAscendente {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void listarMedicamentoPorNombreVacio() {
        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());
    }

    @Test
    void listarMedicamentoPorNombreUnoSolo() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED01, retorno.getValorString());
    }

    @Test
    void listarMedicamentoPorNombreIngresoOrdenado() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        s.registrarMedicamento("COD04", "Memorix", "2026-09-04", Categoria.VENTA_LIBRE);
        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        System.out.println(retorno.getValorString());
        assertEquals(Salidas.LISTAR_MED01_ME04_NOMBRE_ASC, retorno.getValorString());
    }

    @Test
    void listarMedicamentoPorNombreIngresoNoOrdenado() {
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD04", "Memorix", "2026-09-04", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);
        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.LISTAR_MED01_ME04_NOMBRE_ASC, retorno.getValorString());
    }

}
