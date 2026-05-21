package Projeto;

public class EspacoComum extends Piso {

    private String idEspacoComum;
    private String nomeEspaco;
    private String descricaoEspaco;
    private int capacidadeMaxima;

    public EspacoComum(String idEspacoComum, String nomeEspaco, String descricaoEspaco, int capacidadeMaxima) {

        super();
        this.idEspacoComum = idEspacoComum;
        this.nomeEspaco = nomeEspaco;
        this.descricaoEspaco = descricaoEspaco;
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public String toString() {
        return idEspacoComum + nomeEspaco + " serve para " + descricaoEspaco + " com capacidade para " + capacidadeMaxima + " pessoas. ";
    }
}
