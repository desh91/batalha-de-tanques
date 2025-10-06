public class Modulo {
    public int calcularDano(Tanque atacante, Tanque alvo, String setor, String arena, int distancia) {
        int dano = this.danoBase;
        if (tipo == TipoModulo.MISSIL && distancia < 300) dano += 10;
        if (tipo == TipoModulo.METRALHADORA && arena.equalsIgnoreCase("URBANO")) dano += 10;
        if (tipo == TipoModulo.CANHAO && atacante.getClasse().equalsIgnoreCase("Leve")) dano -= 10;
        double mult = 1.0;
        if (setor.equalsIgnoreCase("frontal")) mult = 1.0;
        else if (setor.equalsIgnoreCase("lateral")) mult = 1.2;
        else if (setor.equalsIgnoreCase("traseiro")) mult = 1.4;
        dano = (int)(dano * mult);
        if (arena.equalsIgnoreCase("DESERTO") && distancia > 800) dano -= 10;
        if (dano < 0) dano = 0;
        return dano;
    }
    public enum TipoModulo { CANHAO, METRALHADORA, MISSIL }
    public enum TipoMunicao { PERFURANTE, EXPLOSIVA, FRAGMENTACAO }
    public enum StatusModulo { NORMAL, SUPERAQUECIDO, PANE }

    private TipoModulo tipo;
    private int danoBase;
    private int tempoRecarga;
    private int alcanceEficaz;
    private TipoMunicao tipoMunicao;
    private int municao;
    private StatusModulo status;

    public Modulo(TipoModulo tipo, int danoBase, int tempoRecarga, int alcanceEficaz, TipoMunicao tipoMunicao, int municao) {
        this.tipo = tipo;
        this.danoBase = danoBase;
        this.tempoRecarga = tempoRecarga;
        this.alcanceEficaz = alcanceEficaz;
        this.tipoMunicao = tipoMunicao;
        this.municao = municao;
        this.status = StatusModulo.NORMAL;
    }

    public TipoModulo getTipo() { return tipo; }
    public int getDanoBase() { return danoBase; }
    public int getTempoRecarga() { return tempoRecarga; }
    public int getAlcanceEficaz() { return alcanceEficaz; }
    public TipoMunicao getTipoMunicao() { return tipoMunicao; }
    public int getMunicao() { return municao; }
    public StatusModulo getStatus() { return status; }


    public void setStatus(StatusModulo status) { this.status = status; }
    public void setMunicao(int municao) { this.municao = municao; }
    public void setTempoRecarga(int tempoRecarga) { this.tempoRecarga = tempoRecarga; }

    @Override
    public String toString() {
        return "[" + tipo + "] Dano: " + danoBase +" Status: " + status;
    }
}
