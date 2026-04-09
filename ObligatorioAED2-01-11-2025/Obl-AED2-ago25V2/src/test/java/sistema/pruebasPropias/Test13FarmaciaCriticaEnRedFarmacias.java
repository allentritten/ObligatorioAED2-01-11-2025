package sistema.pruebasPropias;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sistema.ImplementacionSistema;

import static org.junit.jupiter.api.Assertions.*;


public class Test13FarmaciaCriticaEnRedFarmacias {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {

    }


    @Test
    void analizarFarmacia_Error1_CodigoVacioONull() {
        s.inicializarSistema(3);

        retorno = s.analizarFarmacia("");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.analizarFarmacia("   ");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.analizarFarmacia(null);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    void analizarFarmacia_Error2_NoExisteFarmacia() {
        s.inicializarSistema(4);
        s.registrarFarmacia("F01", "Farmacia01");

        retorno = s.analizarFarmacia("F99");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }




    @Test
    void analizarFarmacia_Cadena_Lineal_PuntosMediosCriticos() {

        s.inicializarSistema(4);
        s.registrarFarmacia("F01","Farmacia01");
        s.registrarFarmacia("F02","Farmacia02");
        s.registrarFarmacia("F03","Farmacia03");
        s.registrarFarmacia("F04","Farmacia04");

        s.registrarConexion("F01","F02",1,1,1);
        s.registrarConexion("F02","F03",1,1,1);
        s.registrarConexion("F03","F04",1,1,1);

        retorno = s.analizarFarmacia("F01");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("NO", retorno.getValorString());

        retorno = s.analizarFarmacia("F04");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("NO", retorno.getValorString());

        retorno = s.analizarFarmacia("F02");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("SI", retorno.getValorString());

        retorno = s.analizarFarmacia("F03");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("SI", retorno.getValorString());
    }

    @Test
    void analizarFarmacia_CicloConPunta_CriticoSegunConexion() {

        s.inicializarSistema(4);
        s.registrarFarmacia("F1","A");
        s.registrarFarmacia("F2","B");
        s.registrarFarmacia("F3","C");
        s.registrarFarmacia("F4","D");

        s.registrarConexion("F1","F2",1,1,1);
        s.registrarConexion("F2","F3",1,1,1);
        s.registrarConexion("F3","F1",1,1,1);
        s.registrarConexion("F2","F4",1,1,1);

        retorno = s.analizarFarmacia("F2");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("SI", retorno.getValorString());

        retorno = s.analizarFarmacia("F1");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("NO", retorno.getValorString());
    }



    @Test
    void analizarFarmacia_Estrella_CentroCritico() {

        s.inicializarSistema(5);
        s.registrarFarmacia("F01","C");
        s.registrarFarmacia("F02","A");
        s.registrarFarmacia("F03","B");
        s.registrarFarmacia("F04","D");
        s.registrarFarmacia("F05","E");

        s.registrarConexion("F01","F02",1,1,1);
        s.registrarConexion("F01","F03",1,1,1);
        s.registrarConexion("F01","F04",1,1,1);
        s.registrarConexion("F01","F05",1,1,1);

        retorno = s.analizarFarmacia("F01");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("SI", retorno.getValorString());


        retorno = s.analizarFarmacia("F03");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("NO", retorno.getValorString());
    }



    @Test
    void analizarFarmacia_GrafoComplejo_VariosCriticosYNoCriticos() {

        s.inicializarSistema(6);
        s.registrarFarmacia("F01","1");
        s.registrarFarmacia("F02","2");
        s.registrarFarmacia("F03","3");
        s.registrarFarmacia("F04","4");
        s.registrarFarmacia("F05","5");
        s.registrarFarmacia("F06","6");

        s.registrarConexion("F01","F02",1,1,1);
        s.registrarConexion("F02","F03",1,1,1);
        s.registrarConexion("F02","F04",1,1,1);
        s.registrarConexion("F03","F05",1,1,1);
        s.registrarConexion("F04","F06",1,1,1);


        retorno = s.analizarFarmacia("F02");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("SI", retorno.getValorString());

        retorno = s.analizarFarmacia("F03");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("SI", retorno.getValorString());

        retorno = s.analizarFarmacia("F04");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("SI", retorno.getValorString());


        retorno = s.analizarFarmacia("F05");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("NO", retorno.getValorString());

        retorno = s.analizarFarmacia("F01");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("NO", retorno.getValorString());
    }

    @Test
    void analizarFarmacia_MultiplesComponentesIniciales_NoConfundirCriticidad() {

        s.inicializarSistema(5);
        s.registrarFarmacia("F1","F1");
        s.registrarFarmacia("F2","F2");
        s.registrarFarmacia("F3","F3");
        s.registrarFarmacia("G1","G1");
        s.registrarFarmacia("G2","G2");

        s.registrarConexion("F1","F2",1,1,1);
        s.registrarConexion("F2","F3",1,1,1);
        s.registrarConexion("G1","G2",1,1,1);


        retorno = s.analizarFarmacia("F2");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("SI", retorno.getValorString());


        retorno = s.analizarFarmacia("G1");
        if (retorno.getResultado() == Retorno.Resultado.OK) assertEquals("NO", retorno.getValorString());
    }
}
