
package sistema.pruebasProfe;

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
    void registrarFarmaciaError1(){
        s.registrarFarmacia("F01","Farmacia01") ;
        s.registrarFarmacia("F02","Farmacia02") ;
        s.registrarFarmacia("F03","Farmacia03") ;
        s.registrarFarmacia("F04","Farmacia04") ;
        s.registrarFarmacia("F05","Farmacia05") ;
        retorno = s.registrarFarmacia("F06","Farmacia06") ;
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaError2() {
        retorno = s.registrarFarmacia("","Farmacia01") ;
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("  ","Farmacia01") ;
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia(null,"Farmacia01") ;
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("F01","") ;
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("F01","   ") ;
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarFarmacia("F01",null) ;
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaError3(){
        s.registrarFarmacia("F01","Farmacia01") ;
        s.registrarFarmacia("F02","Farmacia02") ;
        s.registrarFarmacia("F03","Farmacia03") ;

        retorno = s.registrarFarmacia("F01","Farmacia01") ;
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());

        retorno = s.registrarFarmacia("F02","Farmacia02") ;
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    void registrarFarmaciaOk(){
        retorno = s.registrarFarmacia("F00","Farmacia00") ;
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        s.registrarFarmacia("F01","Farmacia01") ;
        s.registrarFarmacia("F02","Farmacia02") ;
        s.registrarFarmacia("F03","Farmacia03") ;

        retorno = s.registrarFarmacia("F04","Farmacia04") ;
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }
}
