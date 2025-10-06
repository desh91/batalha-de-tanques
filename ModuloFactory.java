public class ModuloFactory {
    public static Modulo criarModulo(Modulo.TipoModulo tipoModulo, int danoBase, int tempoRecarga, int alcance, Modulo.TipoMunicao tipoMunicao, int municao) {
        return new Modulo(tipoModulo, danoBase, tempoRecarga, alcance, tipoMunicao, municao);
    }
}
