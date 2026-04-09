package sistema.pruebasPropias;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test10RegistrarFarmacia {

    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(5);
    }


    @Test
    void registrarFarmaciaError1_SistemaLleno() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");
        s.registrarFarmacia("F05", "Farmacia05");


        retorno = s.registrarFarmacia("F06", "Farmacia06");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaError1_ExactamenteMaximoPermitido() {

        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");
        retorno = s.registrarFarmacia("F05", "Farmacia05");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }


    @Test
    void registrarFarmaciaError2_DatosInvalidos() {

        retorno = s.registrarFarmacia("", "Farmacia01");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("   ", "Farmacia01");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia(null, "Farmacia01");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("F01", "");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("F01", "   ");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("F01", null);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaError2_ValidacionIndependiente() {
        retorno = s.registrarFarmacia("F01", "");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia(" ", "Farmacia01");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaError3_CodigoDuplicado() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");

        retorno = s.registrarFarmacia("F01", "FarmaciaDuplicada");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());

        retorno = s.registrarFarmacia("F02", "OtraFarmacia");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaError3_CodigoDuplicado_CaseSensitive() {
        s.registrarFarmacia("F01", "Farmacia01");

        retorno = s.registrarFarmacia("f01", "FarmaciaMinuscula");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaError3_NombreRepetidoPeroCodigoDistinto() {
        s.registrarFarmacia("F01", "FarmaciaCentral");

        retorno = s.registrarFarmacia("F02", "FarmaciaCentral");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaOk_Simple() {
        retorno = s.registrarFarmacia("F01", "FarmaciaPrincipal");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaOk_MultiplesRegistros() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        retorno = s.registrarFarmacia("F05", "Farmacia05");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaOk_ValidacionNoAfectaSistema() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");

        retorno = s.registrarFarmacia("", "FarmaciaInvalida");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("F03", "Farmacia03");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaOk_NombresSimilaresPeroDistintos() {
        s.registrarFarmacia("F01", "Farmacia Centro");
        retorno = s.registrarFarmacia("F02", "Farmacia Centro Norte");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }
}
