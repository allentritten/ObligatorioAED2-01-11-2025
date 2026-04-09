package sistema.pruebasPropias;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;
import interfaz.Categoria;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test02RegistrarMedicamento {

    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void registrarMedicamentoOk() {
        retorno = s.registrarMedicamento("COD01", "Dolorin", "2026-09-09", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarMedicamento("COD02", "ResfrioFlash", "2027-01-01", Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarMedicamento("COD03", "Tranquilol", "2028-12-31", Categoria.RECETA_CONTROLADA);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarMedicamentoError1_parametrosInvalidos() {
        retorno = s.registrarMedicamento("", "Dolorin", "2026-09-09", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarMedicamento("COD10", "", "2026-09-09", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarMedicamento("COD11", "Dolorin", "", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarMedicamento("COD12", "Dolorin", "2026-09-09", null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarMedicamento(null, "Dolorin", "2026-09-09", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarMedicamento("COD13", null, "2026-09-09", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarMedicamento("COD14", "Dolorin", null, Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void registrarMedicamentoError3_codigoDuplicado() {
        s.registrarMedicamento("COD30", "Antidol", "2026-09-09", Categoria.VENTA_LIBRE);

        retorno = s.registrarMedicamento("COD30", "AntidolPlus", "2026-09-10", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void registrarMedicamentoError4_nombreDuplicado() {
        s.registrarMedicamento("COD40", "Memorix", "2026-09-09", Categoria.VENTA_LIBRE);

        retorno = s.registrarMedicamento("COD41", "Memorix", "2026-10-10", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }

    @Test
    void registrarMedicamentoValidacionesExtras() {
        retorno = s.registrarMedicamento("COD50", "ZeroTest", "2026-01-01", Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarMedicamento("COD51", "Futuron", "2099-12-31", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarMedicamento("COD52", "Antiguol", "2000-01-01", Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }
}
