public class Leve extends Tanque {
    public Leve(String codinome){
        super(codinome);
    setClasse("Leve");
    setBlindagem(50);
    setVelocidade(80);
    setPoderDeFogo(40);
    }

    @Override
    public int calcularRecarga(){
        // Tanques leves recarregam suas armas rapidamente, mas se algum módulo estiver superaquecido, a recarga fica mais lenta
        int base = 2;
        for (Modulo m : getModulos()) {
            if (m.getStatus() == Modulo.StatusModulo.SUPERAQUECIDO) base += 2;
        }
        return base;
    }

    // Tanques leves ganham bônus de dano ao atacar pelas laterais ou pela traseira dos inimigos (flanqueio)
    public int bonusFlanqueio(String setor) {
        if (setor.equalsIgnoreCase("lateral")) return 10;
        if (setor.equalsIgnoreCase("traseiro")) return 20;
        return 0;
    }
}
