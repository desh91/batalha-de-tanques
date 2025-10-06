import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sistema sistema = new Sistema();
        int opcao = -1;
        while(opcao != 0){
            System.out.println("\n=== ARENA DE BATTLE TANKS ===");
            System.out.println("1 - Cadastrar tanque");
            System.out.println("2 - Listar tanques");
            System.out.println("3 - Agendar partida");
            System.out.println("4 - Listar partidas");
            System.out.println("5 - Simular batalha");
            System.out.println("6 - Relatórios");
            System.out.println("7 - Exportar tanques (CSV)");
            System.out.println("8 - Importar tanques (CSV)");
            System.out.println("0 - Sair");
            System.out.print("> ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao){
                case 1:
                    System.out.println("\nCadastro de Tanque");
                    sistema.cadastrarTanque(sc);
                    break;
                case 2:
                    System.out.println("\nTanques cadastrados:");
                    sistema.listarTanques();
                    break;
                case 3:
                    System.out.println("\nAgendamento de Partida");
                    sistema.agendarPartida(sc);
                    break;
                case 4:
                    System.out.println("\nPartidas agendadas:");
                    sistema.listarPartidas();
                    break;
                case 5:
                    System.out.println("\nSimulação de Batalha");
                    sistema.simularBatalha(sc);
                    break;
                case 6:
                    int opRel;
                    do {
                        System.out.println("\n--- RELATÓRIOS ---");
                        System.out.println("1 - Ranking Global");
                        System.out.println("2 - Ranking por Modo");
                        System.out.println("3 - Vitória por Classe");
                        System.out.println("4 - Vitória por Piloto");
                        System.out.println("5 - Mapa de Calor");
                        System.out.println("6 - Top Armas/Munições");
                        System.out.println("7 - Frota Disponível");
                        System.out.println("0 - Voltar");
                        System.out.print("> ");
                        opRel = sc.nextInt();
                        sc.nextLine();
                        switch(opRel) {
                            case 1:
                                sistema.relatorioRankingGlobal();
                                break;
                            case 2:
                                System.out.print("Modo (1-Treino, 2-1v1, 3-Equipes 3v3): ");
                                int modo = sc.nextInt();
                                sc.nextLine();
                                Partida.Modo m;
                                switch(modo) {
                                    case 1: m = Partida.Modo.TREINO; break;
                                    case 2: m = Partida.Modo.UM_VS_UM; break;
                                    case 3: m = Partida.Modo.EQUIPES; break;
                                    default: m = Partida.Modo.TREINO;
                                }
                                sistema.relatorioRankingPorModo(m);
                                break;
                            case 3:
                                sistema.relatorioTaxaVitoriaPorClasse();
                                break;
                            case 4:
                                sistema.relatorioTaxaVitoriaPorPiloto();
                                break;
                            case 5:
                                sistema.relatorioMapaCalorArenas();
                                break;
                            case 6:
                                sistema.relatorioTopArmasMunicoes();
                                break;
                            case 7:
                                sistema.relatorioDisponibilidadeFrota();
                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Opção inválida.");
                        }
                    } while(opRel != 0);
                    break;
                case 7:
                    System.out.print("Arquivo para exportar (Ex: tanques.csv): ");
                    String arqExp = sc.nextLine();
                    sistema.exportarTanquesCSV(arqExp);
                    break;
                case 8:
                    System.out.print("Arquivo para importar (Ex: tanques.csv): ");
                    String arqImp = sc.nextLine();
                    sistema.importarTanquesCSV(arqImp);
                    break;
                case 0:
                    System.out.println("Saindo. Até a próxima!");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        sc.close();
    }
}
