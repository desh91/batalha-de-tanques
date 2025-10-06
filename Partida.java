import java.time.LocalDateTime;
import java.util.*;

public class Partida {
    public enum Arena { DESERTO, URBANO, CAMPO_ABERTO }
    public enum Modo { TREINO, UM_VS_UM, EQUIPES }

    private Arena arena;
    private Modo modo;
    private LocalDateTime inicio;
    private int duracaoMinutos;
    private List<Tanque> tanques;

    public Partida(Arena arena, Modo modo, LocalDateTime inicio, int duracaoMinutos, List<Tanque> tanques){
        this.arena = arena;
        this.modo = modo;
        this.inicio = inicio;
        this.duracaoMinutos = duracaoMinutos;
        this.tanques = new ArrayList<>(tanques);
    }

    public Arena getArena() { return arena; }
    public Modo getModo() { return modo; }
    public LocalDateTime getInicio() { return inicio; }
    public int getDuracaoMinutos() { return duracaoMinutos; }
    public List<Tanque> getTanques() { return tanques; }

    public LocalDateTime getFim() {
        return inicio.plusMinutes(duracaoMinutos);
    }

    // Verifica se há conflito de tempo e arena
    public boolean conflitaCom(Partida outra) {
        if (this.arena != outra.arena) return false;
        return !(getFim().isBefore(outra.inicio) || inicio.isAfter(outra.getFim()));
    }

    // Verifica se algum tanque está em outra partida no mesmo horário
    public boolean tanqueEmConflito(Partida outra) {
        for (Tanque t : tanques) {
            if (outra.tanques.contains(t)) {
                if (!(getFim().isBefore(outra.inicio) || inicio.isAfter(outra.getFim()))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public String toString(){
        return "Arena: "+arena+" | Modo: "+modo+" | Início: "+inicio+" | Duração: "+duracaoMinutos+"min | Tanques: "+tanques;
    }
}
