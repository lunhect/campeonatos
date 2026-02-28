package es.fplumara.dam1.campeonato.model;

public class Resultado implements Puntuable{
    private String id;
    private String idPrueba;
    private TipoPrueba tipoPrueba;
    private String idDeportista;
    private int posicion;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdDeportista() {
        return idDeportista;
    }

    public void setIdDeportista(String idDeportista) {
        this.idDeportista = idDeportista;
    }

    public String getIdPrueba() {
        return idPrueba;
    }

    public void setIdPrueba(String idPrueba) {
        this.idPrueba = idPrueba;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    public TipoPrueba getTipoPrueba() {
        return tipoPrueba;
    }

    public void setTipoPrueba(TipoPrueba tipoPrueba) {
        this.tipoPrueba = tipoPrueba;
    }

    public Resultado(String id, String idDeportista, String idPrueba, int posicion, TipoPrueba tipoPrueba) {
        this.id = id;
        this.idDeportista = idDeportista;
        this.idPrueba = idPrueba;
        this.posicion = posicion;
        this.tipoPrueba = tipoPrueba;
    }

    @Override
    public int getPuntos() {
       if (posicion == 1 ){

       return 5;

       } else if (posicion == 2){return 3; } else if (posicion == 3) {

       return 1; } else {return 0;}



    }
}
