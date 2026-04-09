package sistema.pruebasPropias;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;
import sistema.pruebasPropias.Salidas;

import static org.junit.jupiter.api.Assertions.*;

public class Test14CalcularRutaMenorTiempo {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
    }

    @Test
    void calcularRuta_Error1_ParametrosInvalidos() {
        retorno = s.calcularRutaMenorTiempo("", "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorTiempo("   ", "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorTiempo(null, "F02");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorTiempo("F01", "");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorTiempo("F01", "   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.calcularRutaMenorTiempo("F01", null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }


    @Test
    void calcularRuta_Error2_OrigenNoExiste() {
        defineGrafo1(); // crea F01..F04
        retorno = s.calcularRutaMenorTiempo("FX", "F02");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }


    @Test
    void calcularRuta_Error3_DestinoNoExiste() {
        defineGrafo1();
        retorno = s.calcularRutaMenorTiempo("F01", "FY");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }


    @Test
    void calcularRuta_Error4_NoCamino() {

        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        s.registrarConexion("F01", "F02", 5, 50, 10);
        s.registrarConexion("F03", "F04", 2, 20, 5);

        retorno = s.calcularRutaMenorTiempo("F01", "F04");
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }


    @Test
    void calcularRuta_Ok_CadenaSimple() {
        defineGrafo1();

        retorno = s.calcularRutaMenorTiempo("F01", "F04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "La ruta existe y debe devolverse OK");
        assertEquals(6, retorno.getValorInteger(), "Tiempo total debe ser suma de 1+2+3 = 6");
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04, retorno.getValorString());
    }


    @Test
    void calcularRuta_Ok_MultiplesCaminosEligeMenorTiempo() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        s.registrarConexion("F01", "F02", 1, 10, 10);
        s.registrarConexion("F02", "F04", 5, 10, 10);
        s.registrarConexion("F01", "F03", 2, 10, 10);
        s.registrarConexion("F03", "F04", 2, 10, 10);

        retorno = s.calcularRutaMenorTiempo("F01", "F04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        assertEquals(4, retorno.getValorInteger());
        assertEquals(Salidas.F01 + "|" + Salidas.F03 + "|" + Salidas.F04, retorno.getValorString());
    }


    @Test
    void calcularRuta_Ok_CaminoComplejo() {

        s.registrarFarmacia("F01","Farmacia01");
        s.registrarFarmacia("F02","Farmacia02");
        s.registrarFarmacia("F03","Farmacia03");
        s.registrarFarmacia("F04","Farmacia04");
        s.registrarFarmacia("F05","Farmacia05");

        s.registrarConexion("F01","F02",3,10,10);
        s.registrarConexion("F02","F03",3,10,10);
        s.registrarConexion("F01","F04",10,10,10);
        s.registrarConexion("F03","F04",1,10,10);
        s.registrarConexion("F04","F05",2,10,10);


        retorno = s.calcularRutaMenorTiempo("F01","F05");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(9, retorno.getValorInteger());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04 + "|" + Salidas.F05, retorno.getValorString());
    }


    @Test
    void calcularRuta_NoModificaGrafo() {
        defineGrafo1();


        retorno = s.calcularRutaMenorTiempo("F01", "F04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());


        Retorno r = s.registrarFarmacia("F05", "Farmacia05");
        assertTrue(r.getResultado() == Retorno.Resultado.OK || r.getResultado() == Retorno.Resultado.ERROR_3);

        Retorno r2 = s.registrarConexion("F04", "F05", 2, 10, 10);
        assertTrue(r2.getResultado() == Retorno.Resultado.OK || r2.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA);
    }


    private void defineGrafo1() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        s.registrarConexion("F01", "F02", 1, 10, 10); // tiempo = 1
        s.registrarConexion("F02", "F03", 2, 10, 10); // tiempo = 2
        s.registrarConexion("F03", "F04", 3, 10, 10); // tiempo = 3
    }
}
