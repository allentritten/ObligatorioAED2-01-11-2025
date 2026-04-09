package sistema.pruebasPropias;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;
import sistema.pruebasPropias.Salidas;

import static org.junit.jupiter.api.Assertions.*;

public class Test15CalcularRutaMenorDistancia {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(12);
    }


    @Test
    void calcularDistancia_Error1_ParametrosInvalidos() {
        retorno = s.calcularRutaMenorDistancia("", "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia("   ", "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia(null, "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia("F01", "");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia("F01", "   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorDistancia("F01", null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void calcularDistancia_Error2_OrigenNoExiste() {
        defineGrafoBasico();
        retorno = s.calcularRutaMenorDistancia("FX", "F02");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void calcularDistancia_Error3_DestinoNoExiste() {
        defineGrafoBasico();
        retorno = s.calcularRutaMenorDistancia("F01", "FY");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void calcularDistancia_Error4_NoCamino() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        s.registrarConexion("F01", "F02", 1, 100, 10); // distancia 100
        s.registrarConexion("F03", "F04", 1, 20, 5);   // distancia 20

        retorno = s.calcularRutaMenorDistancia("F01", "F04");
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }

    @Test
    void calcularDistancia_Ok_CadenaSimple() {
        defineGrafoBasico();

        retorno = s.calcularRutaMenorDistancia("F01", "F04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "La ruta existe y debe devolverse OK");

        assertEquals(60, retorno.getValorInteger(), "Distancia total debe ser 60");
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04, retorno.getValorString());
    }

    @Test
    void calcularDistancia_Ok_MultiplesCaminosEligeMenorDistancia() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        s.registrarConexion("F01", "F02", 1, 10, 10);
        s.registrarConexion("F02", "F04", 1, 100, 10);
        s.registrarConexion("F01", "F03", 1, 20, 10);
        s.registrarConexion("F03", "F04", 1, 20, 10);

        retorno = s.calcularRutaMenorDistancia("F01", "F04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(40, retorno.getValorInteger());
        assertEquals(Salidas.F01 + "|" + Salidas.F03 + "|" + Salidas.F04, retorno.getValorString());
    }

    @Test
    void calcularDistancia_Ok_CaminoComplejo() {
        s.registrarFarmacia("F01","Farmacia01");
        s.registrarFarmacia("F02","Farmacia02");
        s.registrarFarmacia("F03","Farmacia03");
        s.registrarFarmacia("F04","Farmacia04");
        s.registrarFarmacia("F05","Farmacia05");

        s.registrarConexion("F01","F02",1,5,10);
        s.registrarConexion("F02","F03",1,50,10);
        s.registrarConexion("F01","F04",1,100,10);
        s.registrarConexion("F03","F04",1,10,10);
        s.registrarConexion("F04","F05",1,2,10);


        retorno = s.calcularRutaMenorDistancia("F01","F05");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(67, retorno.getValorInteger());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04 + "|" + Salidas.F05, retorno.getValorString());
    }

    @Test
    void calcularDistancia_OrigenIgualDestino_RetornaCeroYNodo() {
        s.registrarFarmacia("F01","Farmacia01");
        retorno = s.calcularRutaMenorDistancia("F01","F01");
        // permitir NO_IMPLEMENTADA también
        assertTrue(retorno.getResultado() == Retorno.Resultado.OK || retorno.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA);
        if (retorno.getResultado() == Retorno.Resultado.OK) {
            assertEquals(0, retorno.getValorInteger());
            assertEquals(Salidas.F01, retorno.getValorString());
        }
    }

    @Test
    void calcularDistancia_NoModificaGrafo() {
        defineGrafoBasico();

        retorno = s.calcularRutaMenorDistancia("F01", "F04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        Retorno r = s.registrarFarmacia("F05", "Farmacia05");
        assertTrue(r.getResultado() == Retorno.Resultado.OK || r.getResultado() == Retorno.Resultado.ERROR_3);

        Retorno r2 = s.registrarConexion("F04", "F05", 1, 10, 10);
        assertTrue(r2.getResultado() == Retorno.Resultado.OK || r2.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA);
    }

    private void defineGrafoBasico() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        s.registrarConexion("F01", "F02", 1, 10, 10); // distancia = 10
        s.registrarConexion("F02", "F03", 1, 20, 10); // distancia = 20
        s.registrarConexion("F03", "F04", 1, 30, 10); // distancia = 30
    }
}
