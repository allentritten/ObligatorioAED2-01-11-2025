package sistema;

import dominio.Farmacia;
import dominio.Medicamento;
import dominio.WrapperMedicamento;
import interfaz.*;
import tads.abb.ABB;
import tads.grafo.Arista;
import tads.grafo.Grafo;
import tads.lista.Lista;
import tads.lista.ListaImp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ImplementacionSistema implements Sistema  {

    /*
    * Alina Reyes Acosta(325451)
    * Guillermo Sebastian Ormazabal Migues (265887)
    */




    ABB<Medicamento> medicamentosPorCodigo;
    ABB<WrapperMedicamento> medicamentosPorNombre;
    Grafo farmacias;

    @Override
    public Retorno inicializarSistema(int maxFarmacias) {
        if(maxFarmacias <= 3 ) return Retorno.error1("El máximo de farmacias debe ser mayor a 3");
        medicamentosPorCodigo = new ABB<>();
        medicamentosPorNombre = new ABB<>();
        farmacias = new Grafo(maxFarmacias, false);
        return Retorno.ok();
    }

    @Override
    public Retorno registrarMedicamento(String codigo, String nombre, String fechaVencimiento, Categoria categoria) {
        Medicamento medicamento = new Medicamento(codigo, nombre, fechaVencimiento, categoria);
        WrapperMedicamento medicamentoName = new WrapperMedicamento(medicamento);
        //.trim() lo que hace es eliminar los espacios en blanco, asi ya no da error si el codigo viene asi "   "
        if(codigo == null || codigo.trim().isEmpty() ||nombre == null || nombre.trim().isEmpty() || fechaVencimiento == null || fechaVencimiento.trim().isEmpty() || categoria == null || categoria.toString().trim().isEmpty()){
            return Retorno.error1("Los datos no pueden ser vacíos");
        }
        if(!medicamento.validarFecha(fechaVencimiento)){
            return Retorno.error2("El formato de la fecha no es valido");
        }
        if(medicamentosPorCodigo.existe(medicamento)){
            return Retorno.error3("Ya existe un medicamento registrado con ese codigo");
        }
        if(medicamentosPorNombre.existe(medicamentoName)){
            return Retorno.error4("Ya existe un medicamento registrado con ese nombre");
        }
        medicamentosPorCodigo.insertar(medicamento);
        medicamentosPorNombre.insertar(medicamentoName);
        return Retorno.ok();
    }



    @Override
    public Retorno buscarMedicamentoPorCodigo(String codigo) {
        Medicamento auxMedicamento = new Medicamento(codigo, "", "", null);

        if(codigo == null || codigo.trim().isEmpty()) {
            return Retorno.error1("El codigo esta vacio");
        }

        if(!medicamentosPorCodigo.existe(auxMedicamento)){
            return Retorno.error2("el medicamento con ese codigo no existe");
        }

        Medicamento med = medicamentosPorCodigo.obtener(auxMedicamento);
        return Retorno.ok(medicamentosPorCodigo.getCantidadRecorridas(), med.toString());
    }

    @Override
    public Retorno listarMedicamentosPorCodigoAscendente() {
        return Retorno.ok(medicamentosPorCodigo.aplanarCreciente().serializar("|"));
    }

    @Override
    public Retorno listarMedicamentosPorCodigoDescendente() {
        return Retorno.ok(medicamentosPorCodigo.aplanarDecreciente().serializar("|"));
    }

    @Override
    public Retorno buscarMedicamentoPorNombre(String nombre) {
        if(nombre == null || nombre.trim().isEmpty()) {
            return Retorno.error1("El nombre no puede ser vacío");
        }

        //medicamento auxiliar, solo para la búsqueda
        WrapperMedicamento medicamentAux = new WrapperMedicamento(nombre);
        WrapperMedicamento encontrado = medicamentosPorNombre.obtener(medicamentAux);

        if (encontrado == null){
            return Retorno.error2("No se encontró el medicamento");
        }else{
            //busco el medicamento real para devolver todos los datos
            Medicamento res = encontrado.getMedicamento();
            int contador = medicamentosPorNombre.getCantidadRecorridas();
            return Retorno.ok(contador, res.toString());
        }

    }

    @Override
    public Retorno listarMedicamentosPorNombreAscendente() {
        return Retorno.ok(medicamentosPorNombre.aplanarCreciente().serializar("|"));
    }

    @Override
    public Retorno listarMedicamentosPorNombreDescendente() {
        return Retorno.ok(medicamentosPorNombre.aplanarDecreciente().serializar("|"));
    }

    @Override
    public Retorno listarMedicamentosPorCategoría(Categoria unaCategoria) {
        if(unaCategoria == null){
            return Retorno.error1("La categoría no puede ser vacía");
        }

        Lista<Medicamento> lista = medicamentosPorCodigo.aplanarCreciente();
        Lista<Medicamento> listaFiltrada = new ListaImp<>();
        for (Medicamento m : lista){
            if (m.getCategoria().equals(unaCategoria)){
                listaFiltrada.agregar(m);
            }
        }

        if(listaFiltrada.esVacia()){
            return Retorno.ok("");
        }else{
            return Retorno.ok(listaFiltrada.serializar("|"));
        }
    }

    @Override
    public Retorno registrarFarmacia(String codigo, String nombre) {
        if (farmacias.esLleno()) {
            return Retorno.error1("No se pueden registrar más farmacias en el sistema");
        }
        if (codigo == null || codigo.trim().isEmpty() || nombre == null || nombre.trim().isEmpty()) {
            return Retorno.error2("Los datos no pueden ser vacíos");
        }

        Farmacia farmaciaAux = new Farmacia(codigo, nombre);
        boolean existe = farmacias.existeVertice(farmaciaAux);
        if(existe){
            return Retorno.error3("La farmacia ya está registrada");
        }
        farmacias.agregarVertice(farmaciaAux);
        return Retorno.ok("Farmacia registrada correctamente");
    }


    /*
    1. Si alguno de los parámetros es vacío o null.
    2. Si no existe la farmacia de origen.
    3. Si no existe la farmacia de destino.
    4. Si alguno de los parámetros int es menor o igual a cero.
    5. Si ya existe una conexión entre el origen y el destino.
    */
    @Override
    public Retorno registrarConexion(String codigoOrigen, String codigoDestino, int tiempo, int distancia, int costo) {
        Farmacia farmaciaOrigen = new Farmacia(codigoOrigen, "");
        Farmacia farmaciaDestino = new Farmacia(codigoDestino, "");

        if(codigoOrigen == null || codigoOrigen.trim().isEmpty() || codigoDestino == null || codigoDestino.trim().isEmpty()){
            return Retorno.error1("alguno de los parametros esta vacio");
        }

        if(!farmacias.existeVertice(farmaciaOrigen)){
            return Retorno.error2("no existe la farmacia de origen");
        }

        if(!farmacias.existeVertice(farmaciaDestino)){
            return Retorno.error3("no existe la farmacia de destino");
        }

        if(tiempo <= 0 || distancia <= 0 || costo <= 0){
            return Retorno.error4("alguno de los parametros int es menor o igual a 0");
        }

        if(farmacias.existerArista(farmaciaOrigen, farmaciaDestino)){
            return Retorno.error5("ya hay una conexion entre el origen y el destino");
        }

        farmacias.agregarArista(farmaciaOrigen, farmaciaDestino, tiempo, distancia, costo);
        farmacias.agregarArista(farmaciaDestino, farmaciaOrigen, tiempo, distancia, costo);
        return Retorno.ok();
    }

    @Override
    public Retorno redFarmaciasPorCantidadDeConexiones(String codigoOrigen, int cantidad) {
        if(cantidad < 0){
            return Retorno.error1("La cantidad no puede ser menor a 0");
        }
        if(codigoOrigen == null || codigoOrigen.trim().isEmpty()){
            return Retorno.error2("El código no puede ser vacío");
        }
        Farmacia farmaciaAux = new Farmacia(codigoOrigen);
        if(!farmacias.existeVertice(farmaciaAux)){
            return Retorno.error3("La farmacia no está registrada en el sistema");
        }

        ABB<Farmacia> retorno = farmacias.bfsConMaxConexiones(farmaciaAux, cantidad);

        Lista<Farmacia> lista = retorno.aplanarCreciente();

        return Retorno.ok(retorno.aplanarCreciente().serializar("|"));
    }

    @Override
    public Retorno analizarFarmacia(String codigoOrigen) {
        if(codigoOrigen == null || codigoOrigen.trim().isEmpty()){
            return Retorno.error1("El código no puede ser vacío");
        }
        Farmacia farmaciaAux = new Farmacia(codigoOrigen);
        if(!farmacias.existeVertice(farmaciaAux)){
            return Retorno.error2("La farmacia no está registrada en el sistema");
        }

        boolean esCritica = farmacias.esPuntoDeArticulacion(farmaciaAux);

        if(esCritica){
            return Retorno.ok("SI");
        }else{
            return Retorno.ok("NO");
        }
    }

    public Retorno calcularRutaMenorTiempo(String codigoOrigen, String codigoDestino) {
        Farmacia fOrigen = new Farmacia(codigoOrigen, "");
        Farmacia fDestino = new Farmacia(codigoDestino, "");

        if (codigoOrigen == null || codigoOrigen.trim().isEmpty() ||
                codigoDestino == null || codigoDestino.trim().isEmpty()) {
            return Retorno.error1("los codigos de origen/destino no pueden estar vacios");
        }

        if (!farmacias.existeVertice(fOrigen)) {
            return Retorno.error2("la farmacia de origen no existe");
        }

        if (!farmacias.existeVertice(fDestino)) {
            return Retorno.error3("la farmacia de destino no existe");
        }

        int distanciaMinima = farmacias.dijkstra(fOrigen, fDestino, true);//calculamos la distancia minima entre el origen y el destino

        //nota: si no llegamos al nodo de destino por ningun flujo(camino o lo que sea) vamos a retornar el max value
        if (distanciaMinima == Integer.MAX_VALUE) {
            return Retorno.error4("no hay un camino disponible entre el origen y el destino");
        }

        String camino = farmacias.getUltimoCamino();//obtenemos el camino que hicimos para obtener el menor costo o camino mas corto como quieras decirle

        System.out.println(farmacias.getUltimoCamino());
        return Retorno.ok(distanciaMinima, camino);//retornamos la distancia minima y el camino, pero solo se muestra el camino
    }


    @Override
    public Retorno calcularRutaMenorDistancia(String codigoOrigen, String codigoDestino) {
        Farmacia fOrigen = new Farmacia(codigoOrigen, "");
        Farmacia fDestino = new Farmacia(codigoDestino, "");

        if (codigoOrigen == null || codigoOrigen.trim().isEmpty() ||
                codigoDestino == null || codigoDestino.trim().isEmpty()) {
            return Retorno.error1("los codigos de origen/destino no pueden estar vacios");
        }

        if (!farmacias.existeVertice(fOrigen)) {
            return Retorno.error2("la farmacia de origen no existe");
        }

        if (!farmacias.existeVertice(fDestino)) {
            return Retorno.error3("la farmacia de destino no existe");
        }

        int distanciaMinima = farmacias.dijkstra(fOrigen, fDestino, false);

        if (distanciaMinima == Integer.MAX_VALUE) {
            return Retorno.error4("no hay un camino disponible entre el origen y el destino");
        }

        String camino = farmacias.getUltimoCamino();

        return Retorno.ok(distanciaMinima, camino);
    }




}
