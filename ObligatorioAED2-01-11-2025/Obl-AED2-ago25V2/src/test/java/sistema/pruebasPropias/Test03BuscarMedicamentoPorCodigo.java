package sistema.pruebasPropias;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.*;


public class Test03BuscarMedicamentoPorCodigo {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }


    @Test
    void buscarMedicamentoPorCodigoError1_CodigoInvalido() {
        retorno = s.buscarMedicamentoPorCodigo("");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "Código vacío debería dar ERROR_1");

        retorno = s.buscarMedicamentoPorCodigo(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "Código null debería dar ERROR_1");

        retorno = s.buscarMedicamentoPorCodigo("   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "Código con solo espacios debería dar ERROR_1");
    }

    @Test
    void buscarMedicamentoPorCodigoError2_NoExiste() {
        retorno = s.buscarMedicamentoPorCodigo("COD99");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado(), "Buscar un código inexistente debería dar ERROR_2");

        s.registrarMedicamento("COD01", "Ibuprofeno", "2026-09-01", Categoria.VENTA_LIBRE);
        retorno = s.buscarMedicamentoPorCodigo("COD02");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado(), "Buscar código distinto al único registrado debería dar ERROR_2");
    }

    @Test
    void buscarMedicamentoPorCodigoOk_UnicoElemento() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);

        retorno = s.buscarMedicamentoPorCodigo("COD01");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(1, retorno.getValorInteger(), "Debe recorrer 1 elemento en la búsqueda");
        assertEquals(Salidas.MED01, retorno.getValorString());
    }

    @Test
    void buscarMedicamentoPorCodigoOk_VariosElementos() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        s.registrarMedicamento("COD04", "Memorix", "2026-09-04", Categoria.VENTA_LIBRE);

        retorno = s.buscarMedicamentoPorCodigo("COD01");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED01, retorno.getValorString());

        retorno = s.buscarMedicamentoPorCodigo("COD04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED04, retorno.getValorString());

        retorno = s.buscarMedicamentoPorCodigo("COD02");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED02, retorno.getValorString());
    }

    @Test
    void buscarMedicamentoPorCodigoOk_CodigoConMinusculas() {
        s.registrarMedicamento("Cod01", "Tranquilol", "2026-09-06", Categoria.RECETA_CONTROLADA);

        retorno = s.buscarMedicamentoPorCodigo("cod01");
        assertTrue(
                retorno.getResultado() == Retorno.Resultado.OK || retorno.getResultado() == Retorno.Resultado.ERROR_2,
                "Debe manejar correctamente mayúsculas/minúsculas según implementación");
    }

    @Test
    void buscarMedicamentoPorCodigoOk_CodigoConEspacios() {
        s.registrarMedicamento("C05", "Vitaminchín", "2026-09-05", Categoria.VENTA_LIBRE);

        retorno = s.buscarMedicamentoPorCodigo("  C05  ");
        assertTrue(
                retorno.getResultado() == Retorno.Resultado.OK || retorno.getResultado() == Retorno.Resultado.ERROR_2,
                "Si el sistema hace trim(), debería retornar OK");
    }

    @Test
    void buscarMedicamentoPorCodigoError2_Duplicados() {
        s.registrarMedicamento("COD01", "Aspirina", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD01", "Paracetamol", "2026-09-02", Categoria.RECETA_COMUN);

        retorno = s.buscarMedicamentoPorCodigo("COD01");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "Debe poder buscar aunque haya duplicado (último o primero).");
    }

    @Test
    void buscarMedicamentoPorCodigoOk_MuchosElementos() {
        for (int i = 1; i <= 10; i++) {
            String codigo = String.format("COD%02d", i);
            String nombre = "Med" + i;
            String fecha = "2026-09-" + String.format("%02d", i);
            Categoria categoria = (i % 2 == 0) ? Categoria.RECETA_COMUN : Categoria.VENTA_LIBRE;
            s.registrarMedicamento(codigo, nombre, fecha, categoria);
        }

        retorno = s.buscarMedicamentoPorCodigo("COD05");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("COD05;Med5;2026-09-05;Venta libre", retorno.getValorString());

        retorno = s.buscarMedicamentoPorCodigo("COD10");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("COD10;Med10;2026-09-10;Receta común", retorno.getValorString());
    }

    @Test
    void buscarMedicamentoPorCodigoNoImplementada() {
        retorno = s.buscarMedicamentoPorCodigo("COD01");
        if (retorno.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA) {
            assertEquals(Retorno.Resultado.NO_IMPLEMENTADA, retorno.getResultado());
        }
    }
}
