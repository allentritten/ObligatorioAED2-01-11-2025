
package sistema.pruebasProfe;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test09ListarMedicamentoPorCategoria {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void listarMedicamentosPorCategoriaError1() {
        retorno = s.listarMedicamentosPorCategoría(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void listarMedicamentosPorCategoriaVacio() {
        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());

        retorno = s.listarMedicamentosPorCategoría(Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());

        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_CONTROLADA);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());
    }

    @Test
    void listarMedicamentosPorCategoriaOk() {
        s.registrarMedicamento("COD04", "Memorix", "2026-09-04", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);

        s.registrarMedicamento("COD05", "Vitaminchín", "2026-09-05", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD06", "Tranquilol", "2026-09-06", Categoria.RECETA_CONTROLADA);

        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED02, retorno.getValorString());

        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_CONTROLADA);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED03 + "|" + Salidas.MED06, retorno.getValorString());

        retorno = s.listarMedicamentosPorCategoría(Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED01 + "|" + Salidas.MED04 + "|" + Salidas.MED05, retorno.getValorString());
    }

//    @Test
//    void listarMedicamentoIngresoOrdenado() {
//        s.registrarMedicamento("COD01", "Medicamento01", "2026-09-01", Categoria.VENTA_LIBRE);
//        s.registrarMedicamento("COD02", "Medicamento02", "2026-09-02", Categoria.RECETA_COMUN);
//        s.registrarMedicamento("COD03", "Medicamento03", "2026-09-03", Categoria.RECETA_CONTROLADA);
//        s.registrarMedicamento("COD04", "Medicamento04", "2026-09-04", Categoria.VENTA_LIBRE);
//        retorno = s.listarMedicamentosPorNombreDescendente();
//        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
//        assertEquals(Salidas.LISTAR_MED01_ME04_CODIGO_DESC, retorno.getValorString());
//    }
//
//    @Test
//    void listarMedicamentoIngresoNoOrdenado() {
//        s.registrarMedicamento("COD03", "Medicamento03", "2026-09-03", Categoria.RECETA_CONTROLADA);
//        s.registrarMedicamento("COD01", "Medicamento01", "2026-09-01", Categoria.VENTA_LIBRE);
//        s.registrarMedicamento("COD04", "Medicamento04", "2026-09-04", Categoria.VENTA_LIBRE);
//        s.registrarMedicamento("COD02", "Medicamento02", "2026-09-02", Categoria.RECETA_COMUN);
//        retorno = s.listarMedicamentosPorNombreDescendente();
//        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
//        assertEquals(Salidas.LISTAR_MED01_ME04_CODIGO_DESC, retorno.getValorString());
//    }

}
