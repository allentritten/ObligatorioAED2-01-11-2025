
package sistema.pruebasProfe;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test13AnalizarFarmacia {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(5);
    }

    @Test
    void analizarFarmaciaError1() {
        retorno = s.analizarFarmacia("");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.analizarFarmacia("   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.analizarFarmacia(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void analizarFarmaciaError2() {
        defineGrafo1();

        retorno = s.analizarFarmacia("F05");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void analizarFarmaciaOk() {
        defineGrafo1();

        retorno = s.analizarFarmacia("F01");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("NO",retorno.getValorString());

        retorno = s.analizarFarmacia("F02");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("SI",retorno.getValorString());

        retorno = s.analizarFarmacia("F03");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("SI",retorno.getValorString());

        retorno = s.analizarFarmacia("F04");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("NO",retorno.getValorString());
    }

    private void defineGrafo1() {
        s.registrarFarmacia("F01", "Farmacia01");
        s.registrarFarmacia("F02", "Farmacia02");
        s.registrarFarmacia("F03", "Farmacia03");
        s.registrarFarmacia("F04", "Farmacia04");

        s.registrarConexion("F01", "F02", 10, 10, 10);
        s.registrarConexion("F02", "F03", 10, 10, 10);
        s.registrarConexion("F03", "F04", 10, 10, 10);
    }
}
