package sistema.pruebasPropias;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;
import sistema.pruebasPropias.Salidas;

import static org.junit.jupiter.api.Assertions.*;


public class Test04ListarMedicamentoPorCodigoAscendente {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(20);
    }

    @Test
    void listar_Vacio() {
        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString(), "Listado vacío debe devolver cadena vacía");
    }

    @Test
    void listar_UnSoloMedicamento() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED01, retorno.getValorString());
    }

    @Test
    void listar_VariosIngresoOrdenado() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        s.registrarMedicamento("COD04", "Memorix", "2026-09-04", Categoria.VENTA_LIBRE);

        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.LISTAR_MED01_ME04_CODIGO_ASC, retorno.getValorString());
    }

    @Test
    void listar_VariosIngresoNoOrdenado() {
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD04", "Memorix", "2026-09-04", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);

        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.LISTAR_MED01_ME04_CODIGO_ASC, retorno.getValorString());
    }

    @Test
    void listar_ComprobarSeparadorYSinSeparadorFinal() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);

        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String resultado = retorno.getValorString();
        assertTrue(resultado.contains("|"), "El listado debe usar '|' como separador entre registros");
        assertFalse(resultado.endsWith("|"), "El listado NO debe terminar con '|'");
    }

    @Test
    void listar_Lexicografico_NoNumerico() {
        s.registrarMedicamento("C1", "M1", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("C10", "M10", "2026-09-02", Categoria.RECETA_COMUN);
        s.registrarMedicamento("C2", "M2", "2026-09-03", Categoria.RECETA_CONTROLADA);

        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String[] partes = retorno.getValorString().split("\\|");
        assertEquals(3, partes.length, "Deben listarse 3 medicamentos");
        assertTrue(partes[0].startsWith("C1;"), "Primero debe ser C1");
        assertTrue(partes[1].startsWith("C10;"), "Segundo debe ser C10 por orden lexicográfico");
        assertTrue(partes[2].startsWith("C2;"), "Tercero debe ser C2");
    }

    @Test
    void listar_MuchosElementosOrdenCorrecto() {
        String[] codigos = {"M08","M03","M15","M01","M12","M05","M02","M10","M07","M14","M04","M11","M06","M09","M13"};
        for (String c : codigos) {
            s.registrarMedicamento(c, "Nombre" + c, "2026-09-01", Categoria.VENTA_LIBRE);
        }

        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String[] out = retorno.getValorString().split("\\|");
        assertEquals(codigos.length, out.length, "Deben listarse todos los medicamentos registrados");

        for (int i = 1; i < out.length; i++) {
            String codigoPrev = out[i-1].split(";", 2)[0];
            String codigoCurr = out[i].split(";", 2)[0];
            assertTrue(codigoPrev.compareTo(codigoCurr) < 0,
                    String.format("Los códigos deben estar en orden ascendente: %s < %s", codigoPrev, codigoCurr));
        }
    }

    @Test
    void listar_ConDuplicadosRegistroUnicoEsperado() {
        s.registrarMedicamento("DUP01", "Primero", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("DUP01", "Segundo", "2026-10-01", Categoria.RECETA_COMUN);

        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String listado = retorno.getValorString();
        int occurrences = listado.split("DUP01", -1).length - 1;
        assertEquals(1, occurrences, "El código DUP01 debe aparecer exactamente una vez en el listado");
    }

    @Test
    void listar_CombinacionCategoriasYFormato() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);        // Salidas.MED01
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);  // Salidas.MED02
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA); // Salidas.MED03

        retorno = s.listarMedicamentosPorCodigoAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String esperado = Salidas.MED01 + "|" + Salidas.MED02 + "|" + Salidas.MED03;
        assertEquals(esperado, retorno.getValorString());
    }

    @Test
    void listar_NoImplementada_Permitido() {
        retorno = s.listarMedicamentosPorCodigoAscendente();
        if (retorno.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA) {
            assertEquals(Retorno.Resultado.NO_IMPLEMENTADA, retorno.getResultado());
        } else {
            assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        }
    }
}
