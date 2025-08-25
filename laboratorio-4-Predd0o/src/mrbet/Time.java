package mrbet;

import java.util.*;

/**
 * Representa um time com código identificador, nome e mascote.
 * @author Pedro Almeida
 */
public class Time {
    private String codigo;
    private String nome;
    private String mascote;
    
    /**
     * Constrói um time com código, nome e mascote.
     */
    public Time(String codigo, String nome, String mascote) {
        this.codigo = codigo;
        this.nome = nome;
        this.mascote = mascote;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public String getNome() {
        return nome;
    }
    
    public String getMascote() {
        return mascote;
    }
    
    @Override
    public String toString() {
        return "[" + codigo + "] " + nome + " / " + mascote;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Time time = (Time) obj;
        return Objects.equals(codigo, time.codigo);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}