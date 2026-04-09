package sistema.pruebasPropias;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.*;

public class Test09ListarMedicamentosPorCategoria {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(30);
    }

    @Test
    void listarPorCategoriaErrorParametroNull() {
        retorno = s.listarMedicamentosPorCategoría(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void listarPorCategoriaVacioDevuelveCadenaVacia() {
        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());

        retorno = s.listarMedicamentosPorCategoría(Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString());
    }

    @Test
    void listarPorCategoria_UnSoloElemento() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);

        retorno = s.listarMedicamentosPorCategoría(Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED01, retorno.getValorString());
    }

    @Test
    void listarPorCategoria_VariosElementosOrdenadosPorCodigo() {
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

    @Test
    void listarPorCategoria_ComprobarSeparadorYSinSeparadorFinal() {
        s.registrarMedicamento("A01", "Alpha", "2026-09-01", Categoria.RECETA_COMUN);
        s.registrarMedicamento("A02", "Beta", "2026-09-02", Categoria.RECETA_COMUN);

        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String valor = retorno.getValorString();
        assertTrue(valor.contains("|"), "Debe usar '|' como separador");
        assertFalse(valor.endsWith("|"), "No debe terminar con '|'");
    }

    @Test
    void listarPorCategoria_LexicograficoCodigoNoNumerico() {
        s.registrarMedicamento("C1", "MedA", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("C10", "MedB", "2026-09-02", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("C2", "MedC", "2026-09-03", Categoria.VENTA_LIBRE);

        retorno = s.listarMedicamentosPorCategoría(Categoria.VENTA_LIBRE);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String[] partes = retorno.getValorString().split("\\|");
        assertEquals(3, partes.length);
        assertTrue(partes[0].startsWith("C1;"), "Primero debe ser C1");
        assertTrue(partes[1].startsWith("C10;"), "Segundo debe ser C10 por orden lexicográfico");
        assertTrue(partes[2].startsWith("C2;"), "Tercero debe ser C2");
    }

    @Test
    void listarPorCategoria_MuchosElementosSoloCategoriaFiltrada() {
        for (int i = 1; i <= 20; i++) {
            String codigo = String.format("M%02d", i);
            String nombre = "Med" + i;
            String fecha = "2026-09-" + String.format("%02d", (i % 28) + 1);
            Categoria cat = (i % 3 == 0) ? Categoria.RECETA_CONTROLADA : (i % 2 == 0) ? Categoria.RECETA_COMUN : Categoria.VENTA_LIBRE;
            s.registrarMedicamento(codigo, nombre, fecha, cat);
        }

        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        if (!retorno.getValorString().isEmpty()) {
            String[] parts = retorno.getValorString().split("\\|");
            String prevCode = parts[0].split(";", 2)[0];
            for (int i = 1; i < parts.length; i++) {
                String code = parts[i].split(";", 2)[0];
                assertTrue(prevCode.compareTo(code) < 0, "Los códigos deben estar ordenados ascendentemente por código");
                prevCode = code;
            }
        }
    }

    @Test
    void listarPorCategoria_DuplicadosMismoCodigoEsperadoUnico() {
        s.registrarMedicamento("DUP01", "Primero", "2026-09-01", Categoria.RECETA_COMUN);
        s.registrarMedicamento("DUP01", "Segundo", "2026-10-01", Categoria.RECETA_COMUN);

        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String listado = retorno.getValorString();
        int occurrences = listado.split("DUP01", -1).length - 1;
        assertEquals(1, occurrences, "El código DUP01 debe aparecer exactamente una vez si registrar reemplaza duplicados");
    }

    @Test
    void listarPorCategoria_SoloCategoriaSolicitada() {
        s.registrarMedicamento("A01", "Alpha", "2026-09-01", Categoria.RECETA_COMUN);
        s.registrarMedicamento("B01", "Beta", "2026-09-02", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("C01", "Gamma", "2026-09-03", Categoria.RECETA_CONTROLADA);

        retorno = s.listarMedicamentosPorCategoría(Categoria.RECETA_COMUN);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertTrue(retorno.getValorString().contains("A01"));
        assertFalse(retorno.getValorString().contains("B01"));
        assertFalse(retorno.getValorString().contains("C01"));
    }

    @Test
    void listarPorCategoria_NoImplementadaPermitido() {
        retorno = s.listarMedicamentosPorCategoría(Categoria.VENTA_LIBRE);
        if (retorno.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA) {
            assertEquals(Retorno.Resultado.NO_IMPLEMENTADA, retorno.getResultado());
        } else {
            assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        }
    }
}
