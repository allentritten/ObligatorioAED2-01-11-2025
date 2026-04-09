package sistema.pruebasPropias;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test01InicializarSistema {

    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @Test
    void inicializarSistema_ok_valoresBasicosYModerados() {
        retorno = s.inicializarSistema(4);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "4 debe inicializar OK");

        retorno = s.inicializarSistema(5);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "5 debe inicializar OK");

        retorno = s.inicializarSistema(10);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "10 debe inicializar OK");

        retorno = s.inicializarSistema(50);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "50 debe inicializar OK");

        retorno = s.inicializarSistema(100);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "100 debe inicializar OK");
    }

    @Test
    void inicializarSistema_error1_valoresInvalidosYLímitesInferiores() {
        retorno = s.inicializarSistema(3);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "3 debe devolver ERROR_1");

        retorno = s.inicializarSistema(2);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "2 debe devolver ERROR_1");

        retorno = s.inicializarSistema(1);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "1 debe devolver ERROR_1");

        retorno = s.inicializarSistema(0);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "0 debe devolver ERROR_1");

        retorno = s.inicializarSistema(-1);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "-1 debe devolver ERROR_1");
    }

    @Test
    void inicializarSistema_reinicializar_y_comportamientoEsperado() {
        retorno = s.inicializarSistema(6);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "Primera inicialización con 6 debe OK");

        retorno = s.inicializarSistema(6);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "Re-inicialización con 6 debe OK");

        retorno = s.inicializarSistema(8);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "Inicialización con 8 debe OK");

        retorno = s.inicializarSistema(3);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado(), "Inicializar con 3 debe ERROR_1 aun después de OK");

        retorno = s.inicializarSistema(10);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado(), "Volver a inicializar con 10 debe OK");
    }
}
