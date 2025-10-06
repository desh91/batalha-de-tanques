import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Tanque {
    private static int contador = 1;
    private int id;
    private String codinome;
    private String classe;
    private int blindagem;
    private int velocidade;
    private int poderDeFogo;
    private String piloto;
    private double horaEntradaArena;

    // Representa a integridade do tanque, variando de 0 (destruído) a 100 (perfeito)
    private int integridade = 100;
    public enum StatusTanque { ATIVO, DESTRUIDO, MANUTENCAO }
    private StatusTanque status = StatusTanque.ATIVO;

    private final List<Modulo> modulos = new ArrayList<>();

    private int abates = 0;
    private int assistencias = 0;
    private int danoCausado = 0;
    private int danoRecebido = 0;
    private int tirosDisparados = 0;
    private int tirosAcertados = 0;
    private int objetivos = 0;
    private long tempoEmCombate = 0;
    private long tempoOcioso = 0;

    public int getAbates() { return abates; }
    public int getAssistencias() { return assistencias; }
    public int getDanoCausado() { return danoCausado; }
    public int getDanoRecebido() { return danoRecebido; }
    public int getTirosDisparados() { return tirosDisparados; }
    public int getTirosAcertados() { return tirosAcertados; }
    public int getObjetivos() { return objetivos; }
    public long getTempoEmCombate() { return tempoEmCombate; }
    public long getTempoOcioso() { return tempoOcioso; }

    // Lista de eventos importantes que aconteceram com o tanque durante as partidas (ex: tiros, abates, danos)
    private final List<String> eventos = new ArrayList<>();

    public void registrarEvento(String evento) {
        eventos.add(evento);
    }

    public void registrarTiro(boolean acerto, int dano, Modulo.TipoMunicao tipo) {
        tirosDisparados++;
        if (acerto) {
            tirosAcertados++;
            danoCausado += dano;
        }
        registrarEvento("Tiro disparado ("+tipo+") - Acerto: "+acerto+", Dano: "+dano);
    }

    public void registrarDanoRecebido(int dano) {
        danoRecebido += dano;
        registrarEvento("Recebeu dano: "+dano);
    }

    public void registrarAbate() {
        abates++;
        registrarEvento("Abate realizado");
    }

    public void registrarAssistencia() {
        assistencias++;
        registrarEvento("Assistência realizada");
    }

    public void registrarObjetivo(String tipo) {
        objetivos++;
        registrarEvento("Objetivo: "+tipo);
    }

    public void adicionarTempoCombate(long segundos) {
        tempoEmCombate += segundos;
    }

    public void adicionarTempoOcioso(long segundos) {
        tempoOcioso += segundos;
    }

    public double getPrecisao() {
        return tirosDisparados > 0 ? (double)tirosAcertados/tirosDisparados : 0.0;
    }

    public double getEfMunição() {
        return tirosDisparados > 0 ? (double)danoCausado/tirosDisparados : 0.0;
    }

    public int getScore() {
        int score = abates*100 + assistencias*40 + objetivos*120;
        if (getPrecisao() > 0.7) score += 50;
        if (getEfMunição() > 20) score += 30;
        return score;
    }

    public String relatorioDetalhado() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tanque: ").append(codinome).append(" (ID: ").append(id).append(")\n");
        sb.append("Abates: ").append(abates).append(", Assistências: ").append(assistencias).append(", Dano causado: ").append(danoCausado).append(", Dano recebido: ").append(danoRecebido).append("\n");
        sb.append("Precisão: ").append(String.format("%.2f", getPrecisao()*100)).append("%\n");
        sb.append("Eficiência de munição: ").append(String.format("%.2f", getEfMunição())).append(" dano/tiro\n");
        sb.append("Tiros disparados: ").append(tirosDisparados).append(", Tiros acertados: ").append(tirosAcertados).append("\n");
        sb.append("Objetivos: ").append(objetivos).append(", Tempo em combate: ").append(tempoEmCombate).append("s, Ocioso: ").append(tempoOcioso).append("s\n");
        sb.append("Score: ").append(getScore()).append("\n");
        sb.append("--- Timeline de eventos ---\n");
        for(String ev : eventos) sb.append(ev).append("\n");
        return sb.toString();
    }

    public Tanque(String codinome){
        if (codinome == null || codinome.isBlank()) throw new IllegalArgumentException("Codinome não pode ser vazio");
        this.id = contador++;
        this.codinome = codinome;
    }

    // Método auxiliar utilizado durante a importação de tanques para garantir que cada tanque tenha um ID único
    public static void atualizarContadorId(int ultimoId) {
        if (ultimoId >= contador) contador = ultimoId + 1;
    }

    /**
     * Calcula o dano causado a um alvo levando em conta diversos fatores:
     * - Qual módulo (arma) está sendo usado
     * - O tipo de munição disparada
     * - A classe do tanque atacante (Leve, Médio, Pesado)
     * - O setor do alvo atingido (frontal, lateral, traseiro) e sua blindagem
     * - O tipo de terreno da arena (ex: deserto, urbano)
     * - A distância entre o atacante e o alvo
     * Isso permite simular batalhas de forma mais realista e estratégica.
     */
    public int calcularDano(Modulo modulo, Modulo.TipoMunicao tipoMunicao, String classeAlvo, int blindagemAlvo, String setorAlvo, String arena, int distancia) {
        int dano = modulo.getDanoBase();

    // Ajusta o dano conforme o tipo de munição escolhida pelo jogador
        switch(tipoMunicao) {
            case PERFURANTE:
                dano += 10;
                break;
            case EXPLOSIVA:
                dano += 20;
                break;
            case FRAGMENTACAO:
                dano += 5;
                break;
        }

    // Tanques pesados e médios causam mais dano devido ao seu porte
        if (this.classe.equalsIgnoreCase("Pesado")) dano += 15;
        else if (this.classe.equalsIgnoreCase("Medio")) dano += 5;

    // O setor atingido influencia o dano: frontal é mais protegido, traseiro é mais vulnerável
        if (setorAlvo.equalsIgnoreCase("frontal")) dano -= (int)(blindagemAlvo * 0.5);
        else if (setorAlvo.equalsIgnoreCase("lateral")) dano -= (int)(blindagemAlvo * 0.3);
        else if (setorAlvo.equalsIgnoreCase("traseiro")) dano -= (int)(blindagemAlvo * 0.1);

    // O tipo de terreno pode dificultar ou facilitar o ataque, dependendo da arma e do local
        if (arena.equalsIgnoreCase("DESERTO")) {
            dano -= 5; // No deserto, a areia dificulta a movimentação e reduz a precisão dos disparos
        } else if (arena.equalsIgnoreCase("URBANO") && modulo.getTipo() == Modulo.TipoModulo.METRALHADORA) {
            dano += 10; // Em áreas urbanas, metralhadoras são mais eficazes devido ao ambiente fechado
        }

    // A distância entre os tanques afeta o dano: muito longe reduz, muito perto pode aumentar
        if (distancia > modulo.getAlcanceEficaz()) {
            dano -= 10;
        } else if (distancia < modulo.getAlcanceEficaz() / 2) {
            dano += 5;
        }

        if (dano < 0) dano = 0;
        return dano;
    }


    public void setPiloto(String piloto){
        if (piloto == null || piloto.isBlank()) throw new IllegalArgumentException("Piloto não pode ser vazio");
        this.piloto = piloto;
    }
    public String getPiloto(){
        return piloto;
    }

    public int getId() { return id; }
    public String getCodinome() { return codinome; }
    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }
    public int getBlindagem() { return blindagem; }
    public void setBlindagem(int blindagem) { this.blindagem = Math.max(0, blindagem); }
    public int getVelocidade() { return velocidade; }
    public void setVelocidade(int velocidade) { this.velocidade = Math.max(0, velocidade); }
    public int getPoderDeFogo() { return poderDeFogo; }
    public void setPoderDeFogo(int poderDeFogo) { this.poderDeFogo = Math.max(0, poderDeFogo); }
    public double getHoraEntradaArena() { return horaEntradaArena; }
    public void setHoraEntradaArena(double horaEntradaArena) { this.horaEntradaArena = horaEntradaArena; }

    public int getIntegridade() {
        return integridade;
    }

    public void setIntegridade(int valor) {
        this.integridade = Math.max(0, Math.min(100, valor));
        if (this.integridade == 0) this.status = StatusTanque.DESTRUIDO;
    }


    public StatusTanque getStatus() { return status; }
    public void setStatus(StatusTanque status) { this.status = status; }


    public List<Modulo> getModulos() {
        return Collections.unmodifiableList(modulos);
    }


    public void adicionarModulo(Modulo modulo) {
        if (modulo == null) throw new IllegalArgumentException("Módulo não pode ser nulo");
        modulos.add(modulo);
    }

    // Aplica o efeito de superaquecimento em um módulo, aumentando o tempo de recarga temporariamente
    public void aplicarSuperaquecimento(int indiceModulo, int tempo) {
        if (indiceModulo >= 0 && indiceModulo < modulos.size()) {
            Modulo m = modulos.get(indiceModulo);
            if (m.getStatus() == Modulo.StatusModulo.NORMAL) {
                m.setStatus(Modulo.StatusModulo.SUPERAQUECIDO);
                m.setTempoRecarga(m.getTempoRecarga() + tempo);
            }
        }
    }

    // Aplica o efeito de pane em um módulo, bloqueando seu uso por um tempo determinado
    public void aplicarPane(int indiceModulo) {
        if (indiceModulo >= 0 && indiceModulo < modulos.size()) {
            Modulo m = modulos.get(indiceModulo);
            m.setStatus(Modulo.StatusModulo.PANE);
        }
    }

    // Remove os efeitos negativos (superaquecimento ou pane) de um módulo, tornando-o utilizável novamente
    public void recuperarModulo(int indiceModulo) {
        if (indiceModulo >= 0 && indiceModulo < modulos.size()) {
            Modulo m = modulos.get(indiceModulo);
            m.setStatus(Modulo.StatusModulo.NORMAL);
        }
    }

    // Reduz a quantidade de munição disponível em um módulo após um disparo
    public boolean consumirMunicao(int indiceModulo, int quantidade) {
        if (indiceModulo >= 0 && indiceModulo < modulos.size()) {
            Modulo m = modulos.get(indiceModulo);
            if (m.getMunicao() >= quantidade && m.getStatus() == Modulo.StatusModulo.NORMAL) {
                m.setMunicao(m.getMunicao() - quantidade);
                return true;
            }
        }
        return false;
    }

    // Adiciona munição ao módulo, simulando o processo de recarga
    public void recarregarMunicao(int indiceModulo, int quantidade) {
        if (indiceModulo >= 0 && indiceModulo < modulos.size()) {
            Modulo m = modulos.get(indiceModulo);
            m.setMunicao(m.getMunicao() + quantidade);
        }
    }

    // Verifica se algum módulo está superaquecido ou em pane
    public boolean moduloIndisponivel(int indiceModulo) {
        if (indiceModulo >= 0 && indiceModulo < modulos.size()) {
            Modulo.StatusModulo st = modulos.get(indiceModulo).getStatus();
            return st == Modulo.StatusModulo.SUPERAQUECIDO || st == Modulo.StatusModulo.PANE;
        }
        return false;
    }

    public abstract int calcularRecarga();

    @Override
    public String toString(){
        return "Id: ["+id+"] Codinome: "+codinome+" Classe: ("+classe+") - Blindagem: "+blindagem+" Velocidade: "
        +velocidade+" Fogo: "+poderDeFogo +" Piloto: "+piloto +" Modulos: "+modulos;
    }
}
