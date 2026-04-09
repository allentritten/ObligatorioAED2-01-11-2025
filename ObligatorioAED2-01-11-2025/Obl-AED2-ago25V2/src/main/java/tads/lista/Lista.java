package tads.lista;

public interface Lista<T> extends Iterable<T> {

    void agregar(T dato);
    void agregarInicio(T dato);

    boolean esVacia();

    int largo();

    void vaciar();

    T obtener(int indice);

    T obtener(T dato);

    boolean existe(T dato);

    String serializar(String separador);

}