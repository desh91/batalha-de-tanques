public class Pesado extends Tanque {
    public Pesado(String codinome){
        super(codinome);
    setClasse("Pesado");
    setBlindagem(100);
    setVelocidade(40);
    setPoderDeFogo(90);
    }

    @Override
    public int calcularRecarga(){
        // Tanques pesados demoram mais para recarregar, e a penalidade é ainda maior se algum módulo estiver superaquecido
        int base = 6;
        for (Modulo m : getModulos()) {
            if (m.getStatus() == Modulo.StatusModulo.SUPERAQUECIDO) base += 3;
        }
        return base;
    }

    // Tanques pesados têm dificuldade em terrenos macios, como o deserto, recebendo penalidade de desempenho
    public int penalidadeTerreno(String arena) {
        if (arena.equalsIgnoreCase("DESERTO")) return 10;
        return 0;
    }
}
