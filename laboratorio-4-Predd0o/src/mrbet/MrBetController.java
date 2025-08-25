package mrbet;

import java.util.*;

public class MrBetController {
    private Map<String, Time> times;
    private Map<String, Campeonato> campeonatos;
    private List<Aposta> apostas;
    
    /**
     * Constrói o controlador.
     * @author Pedro Almeida
     */
    public MrBetController() {
        this.times = new HashMap<>();
        this.campeonatos = new HashMap<>();
        this.apostas = new ArrayList<>();
    }
    
    /**
     * Inclui um time no sistema.
     */
    public String incluirTime(String codigo, String nome, String mascote) {
        // Validação de parâmetros vazios ou nulos
        if (codigo == null || codigo.trim().isEmpty() || 
            nome == null || nome.trim().isEmpty() || 
            mascote == null || mascote.trim().isEmpty()) {
            throw new IllegalArgumentException("Nao pode adicionar o vazio");
        }
        
        if (times.containsKey(codigo)) {
            return "TIME JA EXISTE!";
        }
        times.put(codigo, new Time(codigo, nome, mascote));
        return "INCLUSAO REALIZADA!";
    }
    
    /**
     * Recupera um time pelo código.
     */
    public String recuperarTime(String codigo) {
        // Validação de parâmetro vazio ou nulo
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Nao pode adicionar o vazio");
        }
        
        Time time = times.get(codigo);
        if (time == null) {
            return "O TIME NAO EXISTE!";
        }
        return time.toString();
    }
    
    /**
     * Adiciona um campeonato ao sistema.
     */
    public String incluirCampeonato(String nome, int participantes) {
        // Validação de parâmetro vazio ou nulo
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nao pode adicionar o vazio");
        }
        
        if (campeonatos.containsKey(nome.toLowerCase())) {
            return "CAMPEONATO JA EXISTE!";
        }
        campeonatos.put(nome.toLowerCase(), new Campeonato(nome, participantes));
        return "CAMPEONATO ADICIONADO!";
    }
    
    /**
     * Adiciona um time em um campeonato.
     */
    public String incluirTimeEmCampeonato(String codigoTime, String nomeCampeonato) {
        // Validação de parâmetros vazios ou nulos
        if (codigoTime == null || codigoTime.trim().isEmpty() || 
            nomeCampeonato == null || nomeCampeonato.trim().isEmpty()) {
            throw new IllegalArgumentException("Nao pode adicionar o vazio");
        }
        
        Time time = times.get(codigoTime);
        if (time == null) {
            return "O TIME NAO EXISTE!";
        }
        
        String nomeCampeonatoLower = nomeCampeonato.toLowerCase();
        Campeonato campeonato = campeonatos.get(nomeCampeonatoLower);
        if (campeonato == null) {
            return "CAMPEONATO NAO EXISTE!";
        }
        
        if (campeonato.estaLotado()) {
            return "TODOS OS TIMES DESSE CAMPEONATO JA FORAM INCLUIDOS!";
        }
        
        // Verifica se o time já foi incluído anteriormente
        if (campeonato.contemTime(time)) {
            return "O TIME JA FOI INCLUIDO ANTERIORMENTE!";
        }
        
        campeonato.incluirTime(time);
        return "TIME INCLUIDO NO CAMPEONATO!";
    }
    
    /**
     * Verifica se um time está em um campeonato.
     */
    public String verificarTimeEmCampeonato(String codigoTime, String nomeCampeonato) {
        // Validação de parâmetros vazios ou nulos
        if (codigoTime == null || codigoTime.trim().isEmpty() || 
            nomeCampeonato == null || nomeCampeonato.trim().isEmpty()) {
            throw new IllegalArgumentException("Nao pode adicionar o vazio");
        }
        
        Time time = times.get(codigoTime);
        if (time == null) {
            return "O TIME NAO EXISTE!";
        }
        
        Campeonato campeonato = campeonatos.get(nomeCampeonato.toLowerCase());
        if (campeonato == null) {
            return "CAMPEONATO NAO EXISTE!";
        }
        
        if (campeonato.contemTime(time)) {
            return "O TIME ESTA NO CAMPEONATO!";
        }
        return "O TIME NAO ESTA NO CAMPEONATO!";
    }
    
    /**
     * Exibe campeonatos que um time participa.
     */
    public String exibirCampeonatosDoTime(String codigoTime) {
        // Validação de parâmetro vazio ou nulo
        if (codigoTime == null || codigoTime.trim().isEmpty()) {
            throw new IllegalArgumentException("Nao pode adicionar o vazio");
        }
        
        Time time = times.get(codigoTime);
        if (time == null) {
            return "O TIME NAO EXISTE!";
        }
        
        StringBuilder resultado = new StringBuilder();
        resultado.append("Time: ").append(codigoTime).append(" | ");
        resultado.append("Campeonatos do ").append(time.getNome()).append(" | ");
        
        boolean temCampeonatos = false;
        for (Campeonato campeonato : campeonatos.values()) {
            if (campeonato.contemTime(time)) {
                if (temCampeonatos) {
                    resultado.append(" | ");
                }
                resultado.append("* ").append(campeonato.getInfoCampeonato());
                temCampeonatos = true;
            }
        }
        
        if (!temCampeonatos) {
            return "O TIME NAO ESTA EM NENHUM CAMPEONATO!";
        }
        
        return resultado.toString();
    }
    
    /**
     * Registra uma aposta.
     */
    public String apostar(String codigoTime, String nomeCampeonato, int colocacao, double valor) {
        // Validação de parâmetros vazios ou nulos
        if (codigoTime == null || codigoTime.trim().isEmpty() || 
            nomeCampeonato == null || nomeCampeonato.trim().isEmpty()) {
            throw new IllegalArgumentException("Nao pode adicionar o vazio");
        }
        
        Time time = times.get(codigoTime);
        if (time == null) {
            return "O TIME NAO EXISTE!";
        }
        
        Campeonato campeonato = campeonatos.get(nomeCampeonato.toLowerCase());
        if (campeonato == null) {
            return "CAMPEONATO NAO EXISTE!";
        }
        
        if (colocacao > campeonato.getNumeroParticipantes() || colocacao <= 0) {
            return "APOSTA NAO REGISTRADA!";
        }
        
        // Não verifica se time está no campeonato para apostas - permite apostar em qualquer time
        apostas.add(new Aposta(time, campeonato, colocacao, valor));
        return "APOSTA REGISTRADA!";
    }
    
    /**
     * Exibe o status das apostas.
     */
    public String statusApostas() {
        if (apostas.isEmpty()) {
            return "NAO TEM APOSTAS REGISTRADAS!";
        }
        
        StringBuilder resultado = new StringBuilder("Apostas: | ");
        for (int i = 0; i < apostas.size(); i++) {
            resultado.append((i + 1)).append(". ").append(apostas.get(i).toString());
            
            if (i < apostas.size() - 1) {
                resultado.append(" | ");
            }
        }
        
        return resultado.toString();
    }
}