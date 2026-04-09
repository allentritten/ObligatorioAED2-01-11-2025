
package sistema.pruebasProfe;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test12RedFarmaciasCantidadConexiones {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(5);
    }

    @Test
    void redFarmaciasPorCantidadConexionesError1() {
        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", -1);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", -13);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void redFarmaciasPorCantidadConexionesError2() {
        retorno = s.redFarmaciasPorCantidadDeConexiones("", 3);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.redFarmaciasPorCantidadDeConexiones("   ", 3);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.redFarmaciasPorCantidadDeConexiones(null, 3);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void redFarmaciasPorCantidadConexionesError3() {
        retorno = s.redFarmaciasPorCantidadDeConexiones("F06", 11);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void redFarmaciasPorCantidadConexionesOk() {
        defineGrafo1();

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 0);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01, retorno.getValorString());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 1);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01 + "|" + Salidas.F02, retorno.getValorString());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 2);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04, retorno.getValorString());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 3);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04 + "|" + Salidas.F05, retorno.getValorString());

        s.inicializarSistema(7);
        defineGrafo2();

        retorno = s.redFarmaciasPorCantidadDeConexiones("F05", 0);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F05, retorno.getValorString());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F05", 1);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F05 + "|" + Salidas.F06, retorno.getValorString());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F05", 2);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04 + "|" + Salidas.F05 + "|" + Salidas.F06, retorno.getValorString());

    }

    private void defineGrafo1() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");
        s.registrarFarmacia("F05", "Farmacia05");

        s.registrarConexion("F01", "F02", 10, 10, 10);
        s.registrarConexion("F02", "F03", 10, 10, 10);
        s.registrarConexion("F02", "F04", 10, 10, 10);
        s.registrarConexion("F03", "F05", 10, 10, 10);
        s.registrarConexion("F04", "F05", 10, 10, 10);
    }

    private void defineGrafo2() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");
        s.registrarFarmacia("F05", "Farmacia05");
        s.registrarFarmacia("F06", "Farmacia06");
        s.registrarFarmacia("F07", "Farmacia07");

        s.registrarConexion("F01", "F05", 10, 10, 10);
        s.registrarConexion("F01", "F03", 10, 10, 10);
        s.registrarConexion("F03", "F07", 10, 10, 10);
        s.registrarConexion("F05", "F06", 10, 10, 10);
        s.registrarConexion("F05", "F02", 10, 10, 10);
        s.registrarConexion("F06", "F02", 10, 10, 10);
        s.registrarConexion("F06", "F04", 10, 10, 10);
        s.registrarConexion("F04", "F02", 10, 10, 10);
    }
}
