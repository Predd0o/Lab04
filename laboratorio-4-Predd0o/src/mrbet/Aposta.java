package mrbet;

public class Aposta {
    private Time time;
    private Campeonato campeonato;
    private int colocacao;
    private double valor;

    /**
     * Constrói uma aposta
     * @author Pedro Almeida
     */
    public Aposta(Time time, Campeonato campeonato, int colocacao, double valor) {
        this.time = time;
        this.campeonato = campeonato;
        this.colocacao = colocacao;
        this.valor = valor;
    }

    public Time getTime() {
        return time;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public int getColocacao() {
        return colocacao;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        // Formato esperado pelos testes: time | campeonato - colocacao/total | R$valor
        return time.toString() + " | " +
               campeonato.getNome() + " - " +
               colocacao + "/" + campeonato.getNumeroParticipantes() + " | " +
               "R$" + valor;
    }
}