package tads.grafo;

public class Arista {

    private boolean existe;
    private int tiempo;
    private int distancia;
    private int costo;

    public Arista() {
        this.existe = false;
        this.tiempo = 0;
        this.distancia = 0;
        this.costo = 0;
    }

    public boolean isExiste() {
        return existe;
    }

    public void setExiste(boolean existe) {
        this.existe = existe;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public int getDistancia() {
        return distancia;
    }

    public void setDistancia(int distancia) {
        this.distancia = distancia;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }
}