package sistema.pruebasPropias;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;
import sistema.pruebasPropias.Salidas;

import static org.junit.jupiter.api.Assertions.*;


public class Test12RedFarmaciasCantidadConexiones {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(30);
    }


    @Test
    void redFarmacias_Error1_CantidadNegativa() {

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", -1);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", -99);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void redFarmacias_Error2_CodigoInvalido() {
        retorno = s.redFarmaciasPorCantidadDeConexiones("", 1);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.redFarmaciasPorCantidadDeConexiones("   ", 1);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.redFarmaciasPorCantidadDeConexiones(null, 1);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void redFarmacias_Error3_OrigenNoRegistrado() {

        retorno = s.redFarmaciasPorCantidadDeConexiones("F99", 2);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());


        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        retorno = s.redFarmaciasPorCantidadDeConexiones("F03", 1);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }


    @Test
    void redFarmacias_Cantidad0_RetornaSoloOrigen() {
        s.registrarFarmacia("F01", "Farmacia01");
        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 0);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01, retorno.getValorString());
    }

    @Test
    void redFarmacias_CadenaSimple_AlcancePorSaltos() {

        s.registrarFarmacia("F01","Farmacia01");
        s.registrarFarmacia("F02","Farmacia02");
        s.registrarFarmacia("F03","Farmacia03");
        s.registrarFarmacia("F04","Farmacia04");
        s.registrarFarmacia("F05","Farmacia05");

        s.registrarConexion("F01","F02",1,1,1);
        s.registrarConexion("F02","F03",1,1,1);
        s.registrarConexion("F03","F04",1,1,1);
        s.registrarConexion("F04","F05",1,1,1);

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 0);
        assertEquals(Salidas.F01, retorno.getValorString());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 1);
        assertEquals(Salidas.F01 + "|" + Salidas.F02, retorno.getValorString());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 2);
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03, retorno.getValorString());

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 4);
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04 + "|" + Salidas.F05,
                retorno.getValorString());
    }

    @Test
    void redFarmacias_RamaYAgrupamiento_OrdenLexicografico() {

        defineGrafoEjemplo1();

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 1);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        assertEquals(Salidas.F01 + "|" + Salidas.F02, retorno.getValorString());


        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 2);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04, retorno.getValorString());
    }

    @Test
    void redFarmacias_GrafoConCiclos_NoDuplicaResultados() {

        s.registrarFarmacia("F01","Farmacia01");
        s.registrarFarmacia("F02","Farmacia02");
        s.registrarFarmacia("F03","Farmacia03");
        s.registrarFarmacia("F04","Farmacia04");

        s.registrarConexion("F01","F02",1,1,1);
        s.registrarConexion("F02","F03",1,1,1);
        s.registrarConexion("F03","F01",1,1,1);
        s.registrarConexion("F03","F04",1,1,1);


        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 2);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String out = retorno.getValorString();

        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04, out);
    }

    @Test
    void redFarmacias_NodosDesconectados_NoAparecen() {

        s.registrarFarmacia("F01","Farmacia01");
        s.registrarFarmacia("F02","Farmacia02");
        s.registrarFarmacia("F03","Farmacia03");

        s.registrarConexion("F01","F02",1,1,1);

        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 5);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01 + "|" + Salidas.F02, retorno.getValorString(), "F03 no debe aparecer porque está desconectada");
    }

    @Test
    void redFarmacias_CantidadGrande_RetornaTodasLasAlcanzables() {

        s.registrarFarmacia("F01","Farmacia01");
        s.registrarFarmacia("F02","Farmacia02");
        s.registrarFarmacia("F03","Farmacia03");
        s.registrarFarmacia("F04","Farmacia04");
        s.registrarFarmacia("F05","Farmacia05");
        s.registrarFarmacia("F06","Farmacia06");

        s.registrarConexion("F01","F02",1,1,1);
        s.registrarConexion("F02","F03",1,1,1);
        s.registrarConexion("F03","F04",1,1,1);
        s.registrarConexion("F04","F05",1,1,1);
        s.registrarConexion("F05","F06",1,1,1);


        retorno = s.redFarmaciasPorCantidadDeConexiones("F01", 100);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals(Salidas.F01 + "|" + Salidas.F02 + "|" + Salidas.F03 + "|" + Salidas.F04 + "|" + Salidas.F05 + "|" + Salidas.F06,
                retorno.getValorString());
    }

    @Test
    void redFarmacias_Lexicografico_CodigosConDiferentesLongitudes() {
        s.registrarFarmacia("F1","A");
        s.registrarFarmacia("F10","B");
        s.registrarFarmacia("F2","C");

        s.registrarConexion("F1","F10",1,1,1);
        s.registrarConexion("F10","F2",1,1,1);

        retorno = s.redFarmaciasPorCantidadDeConexiones("F1", 2);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String expF1 = "F1;A";
        String expF10 = "F10;B";
        String expF2 = "F2;C";

        String[] parts = retorno.getValorString().split("\\|");
        assertEquals(3, parts.length);
        assertEquals("F1", parts[0].split(";",2)[0]);
        assertEquals("F10", parts[1].split(";",2)[0]);
        assertEquals("F2", parts[2].split(";",2)[0]);
    }

    @Test
    void redFarmacias_NoImplementadaPermitido() {
        s.registrarFarmacia("F01","Farmacia01");
        Retorno r = s.redFarmaciasPorCantidadDeConexiones("F01", 1);
        assertTrue(r.getResultado() == Retorno.Resultado.OK || r.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA);
    }


    private void defineGrafoEjemplo1() {
        s.registrarFarmacia("F01","Farmacia01");
        s.registrarFarmacia("F02","Farmacia02");
        s.registrarFarmacia("F03","Farmacia03");
        s.registrarFarmacia("F04","Farmacia04");
        s.registrarFarmacia("F05","Farmacia05");

        s.registrarConexion("F01","F02",10,10,10);
        s.registrarConexion("F02","F03",10,10,10);
        s.registrarConexion("F02","F04",10,10,10);
        s.registrarConexion("F03","F05",10,10,10);
        s.registrarConexion("F04","F05",10,10,10);
    }
}
