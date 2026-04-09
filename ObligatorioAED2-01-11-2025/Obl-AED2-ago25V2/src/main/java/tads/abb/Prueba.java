package tads.abb;

public class Prueba {
    public static void main(String[] args){
      ABB<Integer> abb = new ABB<>();
      abb.insertar(2);
      abb.insertar(3);
      abb.insertar(4);

        System.out.println(abb.aplanarCreciente().serializar("|"));
    }
}
