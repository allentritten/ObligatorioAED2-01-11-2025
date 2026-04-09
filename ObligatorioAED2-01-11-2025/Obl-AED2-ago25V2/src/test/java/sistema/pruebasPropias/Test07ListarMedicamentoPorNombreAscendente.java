package sistema.pruebasPropias;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;
import sistema.pruebasPropias.Salidas;

import static org.junit.jupiter.api.Assertions.*;

public class Test07ListarMedicamentoPorNombreAscendente {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(20);
    }

    @Test
    void listar_Vacio() {
        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("", retorno.getValorString(), "Listado vacío debe devolver cadena vacía");
    }

    @Test
    void listar_UnSoloMedicamento() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.MED01, retorno.getValorString());
    }

    @Test
    void listar_VariosIngresoOrdenado() {
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        s.registrarMedicamento("COD04", "Memorix", "2026-09-04", Categoria.VENTA_LIBRE);

        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.LISTAR_MED01_ME04_NOMBRE_ASC, retorno.getValorString());
    }

    @Test
    void listar_VariosIngresoNoOrdenado() {
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA);
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD04", "Memorix", "2026-09-04", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);

        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.LISTAR_MED01_ME04_NOMBRE_ASC, retorno.getValorString());
    }

    @Test
    void listar_ComprobarSeparadorYSinSeparadorFinal() {
        s.registrarMedicamento("COD01", "Alpha", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("COD02", "Beta", "2026-09-02", Categoria.RECETA_COMUN);

        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String resultado = retorno.getValorString();
        assertTrue(resultado.contains("|"), "El listado debe usar '|' como separador entre registros");
        assertFalse(resultado.endsWith("|"), "El listado NO debe terminar con '|'");
    }

    @Test
    void listar_Lexicografico_NoNumerico() {
        s.registrarMedicamento("X01", "A1", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("X10", "A10", "2026-09-02", Categoria.RECETA_COMUN);
        s.registrarMedicamento("X02", "A2", "2026-09-03", Categoria.RECETA_CONTROLADA);

        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String[] partes = retorno.getValorString().split("\\|");
        assertEquals(3, partes.length, "Deben listarse 3 medicamentos");
        assertTrue(partes[0].contains("A1"), "Primero debe ser A1");
        assertTrue(partes[1].contains("A10"), "Segundo debe ser A10 por orden lexicográfico");
        assertTrue(partes[2].contains("A2"), "Tercero debe ser A2");
    }

    @Test
    void listar_MuchosElementosOrdenCorrecto() {
        String[] nombres = {"Zeta","Gamma","Alpha","Omega","Beta","Delta","Epsilon","Kappa","Iota","Theta","Lambda","Sigma"};
        for (int i = 0; i < nombres.length; i++) {
            String codigo = String.format("N%02d", i+1);
            s.registrarMedicamento(codigo, nombres[i], "2026-09-01", Categoria.VENTA_LIBRE);
        }

        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String[] out = retorno.getValorString().split("\\|");
        assertEquals(nombres.length, out.length, "Deben listarse todos los medicamentos registrados");

        for (int i = 1; i < out.length; i++) {
            String nombrePrev = out[i-1].split(";", 3)[1];
            String nombreCurr = out[i].split(";", 3)[1];
            assertTrue(nombrePrev.compareTo(nombreCurr) < 0,
                    String.format("Los nombres deben estar en orden ascendente: %s < %s", nombrePrev, nombreCurr));
        }
    }

    @Test
    void listar_NombresConEspaciosYCaracteres() {
        s.registrarMedicamento("A01", "Ácido Acetilsalicílico", "2026-09-01", Categoria.VENTA_LIBRE);
        s.registrarMedicamento("A02", "Ibuprofeno 400mg", "2026-09-02", Categoria.RECETA_COMUN);
        s.registrarMedicamento("A03", "Paracetamol Forte", "2026-09-03", Categoria.RECETA_CONTROLADA);

        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String[] parts = retorno.getValorString().split("\\|");
        assertEquals(3, parts.length);
        // Check order lexicográfico simple
        String n0 = parts[0].split(";",2)[1];
        String n1 = parts[1].split(";",2)[1];
        String n2 = parts[2].split(";",2)[1];
        assertTrue(n0.compareTo(n1) < 0);
        assertTrue(n1.compareTo(n2) < 0);
    }

    @Test
    void listar_CombinacionCategoriasYFormato() {
        s.registrarMedicamento("COD03", "Antiestresol", "2026-09-03", Categoria.RECETA_CONTROLADA); // MED03
        s.registrarMedicamento("COD01", "Dolorín", "2026-09-01", Categoria.VENTA_LIBRE);         // MED01
        s.registrarMedicamento("COD02", "Resfríoflash", "2026-09-02", Categoria.RECETA_COMUN);   // MED02

        retorno = s.listarMedicamentosPorNombreAscendente();
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String esperado = Salidas.MED03 + "|" + Salidas.MED01 + "|" + Salidas.MED02;
        assertEquals(esperado, retorno.getValorString());
    }

    @Test
    void listar_NoImplementada_Permitido() {
        retorno = s.listarMedicamentosPorNombreAscendente();
        if (retorno.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA) {
            assertEquals(Retorno.Resultado.NO_IMPLEMENTADA, retorno.getResultado());
        } else {
            assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        }
    }
}
