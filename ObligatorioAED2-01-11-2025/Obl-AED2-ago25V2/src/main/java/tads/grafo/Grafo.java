package tads.grafo;

import dominio.Farmacia;
import tads.abb.ABB;
import tads.cola.Cola;
import tads.lista.*;

public class Grafo {

    //Definir atributos
    private int cantidad;
    private int tope;
    private Farmacia[] vertices;
    private Arista[][] matAdy;
    private String ultimoCamino = "";

    public Grafo(int cantMaxDeVertices, boolean esDirigido) {
        cantidad = 0;
        tope = cantMaxDeVertices;
        vertices = new Farmacia[tope];
        matAdy = new Arista[tope][tope];
        if (esDirigido) {
            for (int i = 0; i < tope; i++) {
                for (int j = 0; j < tope; j++) {
                    matAdy[i][j] = new Arista();
                }
            }
        } else {
            for (int i = 0; i < tope; i++) {
                for (int j = i; j < tope; j++) {
                    Arista objAux = new Arista();
                    matAdy[i][j] = objAux;
                    matAdy[j][i] = objAux;
                }
            }
        }
    }

    public boolean esLleno() {
        return cantidad == tope;
    }

    public boolean esVacio() {
        return cantidad == 0;
    }

    // PRE: !esLleno()
    private int obtenerPosLibre() {
        for (int i = 0; i < tope; i++) {
            if(vertices[i] == null){
                return i;
            }
        }
        return -1;
    }

    private int obtenerPos(Farmacia vert) {
        for (int i = 0; i < tope; i++) {
            if(vert.equals(vertices[i])){
                return i;
            }
        }
        return -1;
    }

    // PRE: !esLleno && !existeVertice
    public void agregarVertice(Farmacia vert) {
        int pos = obtenerPosLibre();
        vertices[pos] = vert;
        cantidad++;
    }

    // PRE: existeVertice
    public void borrarVertice(Farmacia vert) {
        int pos = obtenerPos(vert);
        vertices[pos] = null;
        for (int k = 0; k < tope; k++) {
            matAdy[pos][k].setExiste(false);
            matAdy[k][pos].setExiste(false);
        }
        cantidad--;
    }

    public boolean existeVertice(Farmacia vert) {
        return obtenerPos(vert) != -1;
    }

    // existeVertice(origen) && existeVertice(destino) && !existeArista
    public void agregarArista(Farmacia origen, Farmacia destino, int tiempo, int distancia ,int costo) {//costo y peso son lo mismo(creo)
        int posOrigen = obtenerPos(origen);
        int posDestino = obtenerPos(destino);
        matAdy[posOrigen][posDestino].setExiste(true);
        matAdy[posOrigen][posDestino].setTiempo(tiempo);
        matAdy[posOrigen][posDestino].setDistancia(distancia);
        matAdy[posOrigen][posDestino].setCosto(costo);
    }

    // existeVertice(origen) && existeVertice(destino)
    public boolean existerArista(Farmacia origen, Farmacia destino) {
        int posOrigen = obtenerPos(origen);
        int posDestino = obtenerPos(destino);
        return matAdy[posOrigen][posDestino].isExiste();
    }

    // existeVertice(origen) && existeVertice(destino) && existeArista
    public void borrarArista(Farmacia origen, Farmacia destino) {
        int posOrigen = obtenerPos(origen);
        int posDestino = obtenerPos(destino);
        matAdy[posOrigen][posDestino].setExiste(false);
    }

    public Lista<Farmacia> verticesAdyacentes(Farmacia vert) {
        Lista<Farmacia> listaDeAdyacentes = new ListaImp<>();
        int pos = obtenerPos(vert);
        for (int j = 0; j < tope; j++) {
            if(matAdy[pos][j].isExiste()){
                listaDeAdyacentes.agregar( vertices[j] );
            }
        }
        return listaDeAdyacentes;
    }

    // Pre: existeVertice(vert)
    public Lista<Farmacia> verticesIncidentes(Farmacia vert) {
        Lista<Farmacia> lista = new ListaImp<>();
        int pos = obtenerPos(vert);
        for (int i = 0; i < tope; i++) {
            if(matAdy[i][pos].isExiste()){
                lista.agregar( vertices[i] );
            }
        }
        return lista;
    }

    //Pre existeVertice(vert)
    public void dfs(Farmacia vert){
        int posInicial = obtenerPos(vert);
        System.out.println("DFS ; inicio " + vert);
        boolean[] visitados = new boolean[tope]; //por defecto todo en false
        dfsRec(posInicial, visitados);
    }

    private void dfsRec(int pos, boolean[] visitados){
        System.out.println( vertices[pos] );
        visitados[pos] = true;
        //obtener los adyacentes no visitados y llamar recursivo
        for (int j = 0; j < tope; j++) {
            if( matAdy[pos][j].isExiste() && !visitados[j]){
                dfsRec(j, visitados);
            }
        }
    }

    public void bfs(Farmacia vert){
        System.out.println("BFS ; inicio " + vert);
        Cola<Integer> cola = new Cola<>();
        int inicio = obtenerPos(vert);
        boolean[] visitados = new boolean[tope];
        cola.encolar(inicio);
        visitados[inicio] = true;
        while( !cola.esVacia() ){
            int pos = cola.desencolar();
            System.out.println( vertices[pos] );
            for (int j = 0; j < tope; j++) {
                if( matAdy[pos][j].isExiste() && !visitados[j]){
                    cola.encolar(j);
                    visitados[j]=true;
                }
            }
        }
    }

    public void bfs2(Farmacia vert){
        System.out.println("BFS ; inicio " + vert);
        Cola<Tupla> cola = new Cola<>();
        int inicio = obtenerPos(vert);
        boolean[] visitados = new boolean[tope];
        cola.encolar(new Tupla(inicio,0));
        visitados[inicio] = true;
        while( !cola.esVacia() ){
            Tupla tupla = cola.desencolar();
            int pos = tupla.getPos();
            int nivel = tupla.getNivel();
            System.out.println( vertices[pos] +  " : " + nivel );
            for (int j = 0; j < tope; j++) {
                if( matAdy[pos][j].isExiste() && !visitados[j]){
                    cola.encolar(new Tupla(j,nivel+1));
                    visitados[j]=true;
                }
            }
        }
    }

    public ABB<Farmacia> bfsConMaxConexiones(Farmacia vert, int maxConexiones) {
        ABB<Farmacia> farmacias = new ABB<>();
        Cola<Tupla> cola = new Cola<>();
        int inicio = obtenerPos(vert);
        boolean[] visitados = new boolean[tope];

        cola.encolar(new Tupla(inicio, 0));
        visitados[inicio] = true;

        while (!cola.esVacia()) {
            Tupla tupla = cola.desencolar();
            int pos = tupla.getPos();
            int nivel = tupla.getNivel();

            farmacias.insertar(vertices[pos]);

            if (nivel < maxConexiones) {
                for (int j = 0; j < tope; j++) {
                    if (matAdy[pos][j].isExiste() && !visitados[j]) {
                        cola.encolar(new Tupla(j, nivel + 1));
                        visitados[j] = true;
                    }
                }
            }
        }
        return farmacias;
    }

    public boolean esPuntoDeArticulacion(Farmacia vert){
        //verificar que tenga adyacentes pq si no tiene no puede ser punto de articulación así q return false
        Lista<Farmacia> listaAdyacentes = verticesAdyacentes(vert);
        if(listaAdyacentes.esVacia()){
            return false;
        }

        //recorrer y determinar red (traer array de visitados que quedan en true)
        int inicio = obtenerPos(vert);
        boolean[] visitados = bfsVisitados(inicio, -1); //le paso -1 para que no se elimine ninguno del array de visitados

        Farmacia ady = listaAdyacentes.obtener(0);
        int posInicio2 = obtenerPos(ady); //ahora mi nuevo inicio es el siguiente adyacente y recorro por el adyacente
        boolean[] visitadosSinVert = bfsVisitados(posInicio2, inicio);

        //comprobar que queden los mismos true en el array de visitados, si es crítico algún true va a desaparecer
        for (int i = 0; i < tope; i++){
            if(i != inicio && visitados[i] && !visitadosSinVert[i]){
                return true;
            }
        }

        return false;
    }

    //hago un bfs pero que me devuelva los visitados y que no agregue el vértice inicial
    private boolean[] bfsVisitados(int inicio, int eliminado) {
        boolean[] visitados = new boolean[tope];
        if (inicio == eliminado) return visitados;

        Cola<Integer> cola = new Cola<>();
        cola.encolar(inicio);
        visitados[inicio] = true;

        while (!cola.esVacia()) {
            int pos = cola.desencolar();
            for (int j = 0; j < tope; j++) {
                if (j != eliminado && matAdy[pos][j].isExiste() && !visitados[j]) {
                    cola.encolar(j);
                    visitados[j] = true;
                }
            }
        }
        return visitados;
    }

    public int dijkstra(Farmacia origen, Farmacia destino, boolean medirConTiempo){

        int posOrigen = obtenerPos(origen);
        int posDestino = obtenerPos(destino);

        //Inicializar estructuras
        boolean[] visitados = new boolean[tope];//le ponemos tope porque puede haber huecos, puedo tener 3 nodos y que el tope sea 15, pero esos nodos estan guardados en la posicion 0, 5 y 7
        int[] costos = new int[tope];//por lo mismo q arriba
        String[] anterior = new String[tope];//por lo mismo q arriba


        for(int i = 0; i < tope; i++){
            costos[i] = Integer.MAX_VALUE;//costos(int) por defecto se inicializa en 0, y como quiero encontrar minimos no me sirve, por eso hacemos max value. En este caso al ponerlos a todos como max value es como que por defecto ninguno fuera alcanzable
            anterior[i] = "-";//le ponemos el - para que no quede en null nomas
        }
        //Marcar el origen con costo cero
        costos[posOrigen] = 0;
        for(int i = 0; i < cantidad; i++){//se recorre cantidad y no tope porque ahora estamos recorriendo la cantidad de nodos reales que tenemos en el grafo, si ponemos tope recorreriamos cosas en null al pedo
            //1.- obtener vertice no visitado de menor costo
            int pos = obtenerVerticeNoVisitadoDeMenorCosto(visitados, costos);
            if(pos != -1) {//preguntamos si pos es -1 por lo que esta anotado en el metodo "obtenerVerticeNoVisitadoDeMenorCosto" para que no tire excepcion
                //2.- visitarlo
                visitados[pos] = true;
                //3.- actualizar el costo de los adyacentes "si corresponde"
                for(int j = 0; j < tope; j++){
                    if(matAdy[pos][j].isExiste() && !visitados[j]){//Si existe una arista entre el nodo actual (pos) y el nodo j, y  el nodo j no fue visitado
                        int nuevoCosto = 0;
                        if(medirConTiempo){
                            nuevoCosto = costos[pos] + matAdy[pos][j].getTiempo();//pos es el nodo actual. "costo acumulado de todos los nodos(costos[pos]) + el costo de la arista que conecta pos con j(matAdy[pos][j].getTiempo())"
                        }else{
                            nuevoCosto = costos[pos] + matAdy[pos][j].getDistancia();
                        }

                        if(nuevoCosto < costos[j]){//si el nuevo costo para llegar a j pasando por pos es MENOR al costo que ya tenía registrado para j
                            costos[j] = nuevoCosto;//actualizo el costo mínimo para llegar a j (ahora la mejor forma de llegar a j es pasando por pos)
                            anterior[j] = vertices[pos].getCodigo();// guardo el código del vértice anterior (pos) para poder reconstruir el camino después
                        }
                    }
                }
            }
        }
        ultimoCamino = reconstruirCamino(anterior, posOrigen, posDestino);//tiramos las magias para reconstruir el camino

        return costos[posDestino];//devolvemos la distancia/costo minima/o entre origen y destino
    }

    //metodo auxiliar vertice no visitado de menor costo
    private int obtenerVerticeNoVisitadoDeMenorCosto(boolean[] visitados, int[] costos){
        int min = Integer.MAX_VALUE;
        int posMin = -1;
        for(int i = 0; i < tope; i++){
            if (!visitados[i]  && costos[i] < min) {//si no esta visitado y costos de la posicion i es menor a mi minimo
                min = costos[i];
                posMin = i;//lo malo de esto es que si no tenemos todo el grafo conectado nos va a devolver -1, pero tranqui que se soluciona con un if :)
            }
        }
        return posMin;
    }

    //metodos para reconstruir el camino
    private String reconstruirCamino(String[] anterior, int posOrigen, int posDestino) {
        if (anterior == null) return "";

        StringBuilder sb = new StringBuilder();

        // reconstruir recursivamente el camino
        reconstruirRec(anterior, posOrigen, posDestino, sb);

        return sb.toString();
    }

    private void reconstruirRec(String[] anterior, int posOrigen, int actual, StringBuilder sb) {
        if (actual == -1) return;

        String codigoAnterior = anterior[actual];
        if (codigoAnterior != null) {
            int posAnt = obtenerPos(new Farmacia(codigoAnterior, ""));
            if (posAnt != -1) {
                reconstruirRec(anterior, posOrigen, posAnt, sb);
            }
        }

        if (vertices[actual] != null) {
            sb.append(vertices[actual].toString()).append("|");
        }
    }

    public String getUltimoCamino() {
        if (ultimoCamino.endsWith("|")) {
            return ultimoCamino.substring(0, ultimoCamino.length() - 1);
        }
        return ultimoCamino;
    }


}
