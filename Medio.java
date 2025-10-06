public class Medio extends Tanque {
    public Medio(String codinome){
        super(codinome);
    setClasse("Medio");
    setBlindagem(70);
    setVelocidade(60);
    setPoderDeFogo(60);
    }

    @Override
    public int calcularRecarga(){
        // Tanques médios têm recarga equilibrada, mas sofrem penalidade se algum módulo estiver superaquecido
        int base = 4;
        for (Modulo m : getModulos()) {
            if (m.getStatus() == Modulo.StatusModulo.SUPERAQUECIDO) base += 2;
        }
        return base;
    }
}
