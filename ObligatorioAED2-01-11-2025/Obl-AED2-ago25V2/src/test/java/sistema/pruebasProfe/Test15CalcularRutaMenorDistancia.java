
package sistema.pruebasProfe;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test15CalcularRutaMenorDistancia {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(5);
    }

    @Test
    void calcularRutaMenorDistanciaError1() {
        retorno = s.calcularRutaMenorDistancia("", "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia("    ", "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia(null, "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia("F01", "");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia("F01", "    ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia("F01", null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void calcularRutaMenorDistanciaError2() {
        defineGrafo1();

        retorno = s.calcularRutaMenorDistancia("F08", "F02");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void calcularRutaMenorDistanciaError3() {
        defineGrafo1();

        retorno = s.calcularRutaMenorDistancia("F01", "F08");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void calcularRutaMenorDistanciaError4() {
        defineGrafo1();
        s.registrarFarmacia("F05", "Farmacia05");

        retorno = s.calcularRutaMenorTiempo("F01", "F05");
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }

    @Test
    void calcularRutaMenorDistanciaOk() {
        defineGrafo1();

        retorno = s.calcularRutaMenorDistancia("F01", "F04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(60, retorno.getValorInteger());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04, retorno.getValorString());
    }


    private void defineGrafo1() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        s.registrarConexion("F01", "F02", 1, 10, 10);
        s.registrarConexion("F02", "F03", 2, 20, 10);
        s.registrarConexion("F03", "F04", 3, 30, 10);
    }
}
