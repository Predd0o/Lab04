package mrbet;

import java.util.*;

/**
 * Representa um campeonato com nome, número de participantes e times
 * @author Pedro Almeida
 */
public class Campeonato {
    private String nome;
    private int numeroParticipantes;
    private Set<Time> timesIncluidos;
    
    /**
     * Constrói um campeonato com nome e número de participantes.
     */
    public Campeonato(String nome, int numeroParticipantes) {
        this.nome = nome;
        this.numeroParticipantes = numeroParticipantes;
        this.timesIncluidos = new HashSet<>();
    }
    
    /**
     * Inclui um time no campeonato se houver espaço.
     */
    public boolean incluirTime(Time time) {
        if (timesIncluidos.size() >= numeroParticipantes) {
            return false; // Campeonato lotado
        }
        return timesIncluidos.add(time);
    }
    
    /**
     * Verifica se um time está incluído no campeonato.
     */
    public boolean contemTime(Time time) {
        return timesIncluidos.contains(time);
    }
    
    /**
     * Verifica se o campeonato está lotado.
     */
    public boolean estaLotado() {
        return timesIncluidos.size() >= numeroParticipantes;
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getNumeroParticipantes() {
        return numeroParticipantes;
    }
    
    public int getTimesIncluidos() {
        return timesIncluidos.size();
    }
    
    /**
     * Retorna informações do campeonato no formato: "nome - incluídos/total".
     */
    public String getInfoCampeonato() {
        return nome + " - " + timesIncluidos.size() + "/" + numeroParticipantes;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Campeonato that = (Campeonato) obj;
        return Objects.equals(nome.toLowerCase(), that.nome.toLowerCase());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase());
    }
}