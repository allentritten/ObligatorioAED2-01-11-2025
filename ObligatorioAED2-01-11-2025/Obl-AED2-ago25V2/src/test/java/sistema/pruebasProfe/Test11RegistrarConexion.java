
package sistema.pruebasProfe;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test11RegistrarConexion {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(5);
        s.registrarFarmacia("F01","Farmacia01") ;
        s.registrarFarmacia("F02","Farmacia02") ;
        s.registrarFarmacia("F03","Farmacia03") ;
        s.registrarFarmacia("F04","Farmacia04") ;
        s.registrarFarmacia("F05","Farmacia05") ;
    }

    @Test
    void registrarConexionError1(){
        retorno = s.registrarConexion("","F02",10,20,15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("   ","F02",10,20,15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion(null,"F02",10,20,15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("F01","",10,20,15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("F01","   ",10,20,15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.registrarConexion("F01",null,10,20,15);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void registrarConexionError2(){
        retorno = s.registrarConexion("F06", "F02", 10,20,11);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void registrarConexionError3(){
        retorno = s.registrarConexion("F01", "F06", 10,20,11);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void registrarConexionError4(){
        retorno = s.registrarConexion("F01","F02",0,20,15);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01","F02",-1,20,15);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01","F02",-15,20,15);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01","F02",10,0,15);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01","F02",10,-1,15);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01","F02",10,-16,15);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01","F02",10,20,0);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01","F02",10,20,-1);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());

        retorno = s.registrarConexion("F01","F02",10,20,-14);
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }

    @Test
    void registrarConexionError5(){
        s.registrarConexion("F01","F02",10,20,14);

        retorno = s.registrarConexion("F01","F02",30,10,24);
        assertEquals(Retorno.Resultado.ERROR_5, retorno.getResultado());

        retorno = s.registrarConexion("F02","F01",10,14,32);
        assertEquals(Retorno.Resultado.ERROR_5, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaOk(){
        retorno = s.registrarConexion("F01","F02",30,10,24);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());


    }
}
