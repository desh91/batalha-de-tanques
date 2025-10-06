public class TanqueFactory {
    public static Tanque criarTanque(String classe, String codinome, String piloto) {
        Tanque t;
        switch (classe) {
            case "Leve":
                t = new Leve(codinome);
                break;
            case "Medio":
                t = new Medio(codinome);
                break;
            case "Pesado":
                t = new Pesado(codinome);
                break;
            default:
                throw new IllegalArgumentException("Classe de tanque inválida: " + classe);
        }
        t.setPiloto(piloto);
        return t;
    }
}
