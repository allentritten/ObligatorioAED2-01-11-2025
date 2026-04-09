package sistema.pruebasPropias;

import interfaz.Retorno;
import interfaz.Sistema;
import interfaz.Categoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.*;


public class Test11RegistrarConexion {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");
        s.registrarFarmacia("F05", "Farmacia05");
    }


    @Test
    void registrarConexionError1_CodigosInvalidos() {
        retorno = s.registrarConexion("", "F02", 10, 20, 15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("   ", "F02", 10, 20, 15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion(null, "F02", 10, 20, 15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("F01", "", 10, 20, 15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("F01", "   ", 10, 20, 15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("F01", null, 10, 20, 15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void registrarConexionError1_ParametrosInvalidosNoDestruyenEstado() {

        retorno = s.registrarConexion("", "F02", 10, 20, 15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());


        retorno = s.registrarConexion("F01", "F02", 10, 20, 15);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }


    @Test
    void registrarConexionError2_OrigenNoExiste() {
        retorno = s.registrarConexion("F99", "F02", 10, 20, 11);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());


        retorno = s.registrarConexion("XYZ", "F02", 5, 5, 5);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }


    @Test
    void registrarConexionError3_DestinoNoExiste() {
        retorno = s.registrarConexion("F01", "F99", 10, 20, 11);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());

        retorno = s.registrarConexion("F01", "ZZZ", 3, 4, 5);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }


    @Test
    void registrarConexionError4_ParametrosPositivosRequeridos() {

        retorno = s.registrarConexion("F01", "F02", 0, 10, 10);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
        retorno = s.registrarConexion("F01", "F02", -1, 10, 10);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());


        retorno = s.registrarConexion("F01", "F02", 10, 0, 10);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
        retorno = s.registrarConexion("F01", "F02", 10, -5, 10);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());


        retorno = s.registrarConexion("F01", "F02", 10, 10, 0);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
        retorno = s.registrarConexion("F01", "F02", 10, 10, -100);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }

    @Test
    void registrarConexionError4_ParametrosGrandesAceptados() {

        retorno = s.registrarConexion("F01", "F03", Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);

        assertTrue(retorno.getResultado() == Retorno.Resultado.OK ||
                retorno.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA);
    }

    @Test
    void registrarConexionError5_DuplicadosYMismoSentido() {
        retorno = s.registrarConexion("F01", "F02", 10, 20, 14);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());


        retorno = s.registrarConexion("F01", "F02", 30, 40, 50);
        assertEquals(Retorno.Resultado.ERROR_5, retorno.getResultado());
    }

    @Test
    void registrarConexionError5_SentidoInversoDebeConsiderarseDuplicado() {
        retorno = s.registrarConexion("F03", "F04", 7, 70, 700);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarConexion("F04", "F03", 10, 100, 1000);
        assertEquals(Retorno.Resultado.ERROR_5, retorno.getResultado());
    }

    @Test
    void registrarConexionError5_NoSeCreaTrasFallo() {
        retorno = s.registrarConexion("F01", "F02", -1, 10, 10);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01", "F02", 12, 120, 1200);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarConexion("F02", "F01", 12, 120, 1200);
        assertEquals(Retorno.Resultado.ERROR_5, retorno.getResultado());
    }

    @Test
    void registrarConexionOk_SimpleYMultiples() {
        retorno = s.registrarConexion("F01", "F02", 10, 20, 14);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarConexion("F01", "F03", 5, 50, 70);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarConexion("F02", "F04", 15, 150, 100);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarConexionOk_DistintasConexionesNoConflictan() {
        retorno = s.registrarConexion("F01", "F02", 10, 20, 14);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        retorno = s.registrarConexion("F03", "F04", 10, 20, 14);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarConexionOk_IntentosFallidosNoGeneranConexiones() {
        retorno = s.registrarConexion("", "F02", 10, 10, 10);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("F01", "F02", 9, 9, 9);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarConexionNoImplementadaPermitido() {
        Retorno r = s.registrarConexion("F01", "F02", 10, 20, 15);
        if (r.getResultado() == Retorno.Resultado.NO_IMPLEMENTADA) {
            assertEquals(Retorno.Resultado.NO_IMPLEMENTADA, r.getResultado());
        } else {
            assertEquals(Retorno.Resultado.OK, r.getResultado());
        }
    }
}
