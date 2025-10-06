import java.util.*;

public class Sistema {
    public void exportarTanquesCSV(String caminho) {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(caminho)) {
            pw.println("id;codinome;classe;blindagem;velocidade;poderDeFogo;piloto;horaEntradaArena;integridade;status;abates;assistencias;danoCausado;danoRecebido;tirosDisparados;tirosAcertados;objetivos;tempoEmCombate;tempoOcioso;score;precisao;eficienciaMunicao;modulos;eventos");
            for (Tanque t : tanques) {
                StringBuilder modulosStr = new StringBuilder();
                for (Modulo m : t.getModulos()) {
                    if (modulosStr.length() > 0) modulosStr.append("|");
                    modulosStr.append(m.getTipo()).append(",")
                        .append(m.getStatus()).append(",")
                        .append(m.getMunicao()).append(",")
                        .append(m.getTipoMunicao()).append(",")
                        .append(m.getTempoRecarga()).append(",")
                        .append(m.getAlcanceEficaz()).append(",")
                        .append(m.getDanoBase());
                }
                StringBuilder eventosStr = new StringBuilder();
                try {
                    java.lang.reflect.Field eventosF = t.getClass().getDeclaredField("eventos");
                    eventosF.setAccessible(true);
                    @SuppressWarnings("unchecked")
                    java.util.List<String> eventos = (java.util.List<String>) eventosF.get(t);
                    for (String ev : eventos) {
                        if (eventosStr.length() > 0) eventosStr.append("|");
                        eventosStr.append(ev.replace(";", ",").replace("\"", "'"));
                    }
                } catch (Exception e) {}
                pw.println(
                    t.getId()+";"
                    + '"'+t.getCodinome()+'"' + ";"
                    + '"'+t.getClasse()+'"' + ";"
                    + t.getBlindagem()+";"
                    + t.getVelocidade()+";"
                    + t.getPoderDeFogo()+";"
                    + '"'+t.getPiloto()+'"' + ";"
                    + t.getHoraEntradaArena()+";"
                    + t.getIntegridade()+";"
                    + t.getStatus()+";"
                    + t.getAbates()+";"
                    + t.getAssistencias()+";"
                    + t.getDanoCausado()+";"
                    + t.getDanoRecebido()+";"
                    + t.getTirosDisparados()+";"
                    + t.getTirosAcertados()+";"
                    + t.getObjetivos()+";"
                    + t.getTempoEmCombate()+";"
                    + t.getTempoOcioso()+";"
                    + t.getScore()+";"
                    + String.format("%.2f", t.getPrecisao()*100)+";"
                    + String.format("%.2f", t.getEfMunição())+";"
                    + '"'+modulosStr.toString()+'"' + ";"
                    + '"'+eventosStr.toString()+'"'
                );
            }
            System.out.println("Tanques exportados para " + caminho);
        } catch (Exception e) {
            System.out.println("Erro ao exportar: " + e.getMessage());
        }
    }

    public void importarTanquesCSV(String caminho) {
        int maiorId = 0;
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(caminho))) {
            String linha = br.readLine();
            while ((linha = br.readLine()) != null) {
                java.util.List<String> vList = new java.util.ArrayList<>();
                boolean inQuotes = false;
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < linha.length(); i++) {
                    char c = linha.charAt(i);
                    if (c == '"') inQuotes = !inQuotes;
                    else if (c == ';' && !inQuotes) {
                        vList.add(sb.toString());
                        sb.setLength(0);
                    } else {
                        sb.append(c);
                    }
                }
                vList.add(sb.toString());
                String[] v = vList.toArray(new String[0]);
                if (v.length < 23) continue;
                Tanque t;
                String codinome = v[1].replaceAll("^\"|\"$", "");
                switch (v[2].replaceAll("^\"|\"$", "")) {
                    case "Leve": t = new Leve(codinome); break;
                    case "Medio": t = new Medio(codinome); break;
                    case "Pesado": t = new Pesado(codinome); break;
                    default: continue;
                }
                int id = Integer.parseInt(v[0]);
                t.setBlindagem(Integer.parseInt(v[3]));
                t.setVelocidade(Integer.parseInt(v[4]));
                t.setPoderDeFogo(Integer.parseInt(v[5]));
                t.setPiloto(v[6].replaceAll("^\"|\"$", ""));
                try {
                    java.lang.reflect.Field horaF = Tanque.class.getDeclaredField("horaEntradaArena");
                    horaF.setAccessible(true);
                    horaF.setDouble(t, Double.parseDouble(v[7]));
                } catch (Exception e) {}
                t.setIntegridade(Integer.parseInt(v[8]));
                t.setStatus(Tanque.StatusTanque.valueOf(v[9]));
                try {
                    java.lang.reflect.Field abatesF = Tanque.class.getDeclaredField("abates");
                    abatesF.setAccessible(true);
                    abatesF.setInt(t, Integer.parseInt(v[10]));
                    java.lang.reflect.Field assistF = Tanque.class.getDeclaredField("assistencias");
                    assistF.setAccessible(true);
                    assistF.setInt(t, Integer.parseInt(v[11]));
                    java.lang.reflect.Field danoCausadoF = Tanque.class.getDeclaredField("danoCausado");
                    danoCausadoF.setAccessible(true);
                    danoCausadoF.setInt(t, Integer.parseInt(v[12]));
                    java.lang.reflect.Field danoRecebidoF = Tanque.class.getDeclaredField("danoRecebido");
                    danoRecebidoF.setAccessible(true);
                    danoRecebidoF.setInt(t, Integer.parseInt(v[13]));
                    java.lang.reflect.Field tirosDisparadosF = Tanque.class.getDeclaredField("tirosDisparados");
                    tirosDisparadosF.setAccessible(true);
                    tirosDisparadosF.setInt(t, Integer.parseInt(v[14]));
                    java.lang.reflect.Field tirosAcertadosF = Tanque.class.getDeclaredField("tirosAcertados");
                    tirosAcertadosF.setAccessible(true);
                    tirosAcertadosF.setInt(t, Integer.parseInt(v[15]));
                    java.lang.reflect.Field objetivosF = Tanque.class.getDeclaredField("objetivos");
                    objetivosF.setAccessible(true);
                    objetivosF.setInt(t, Integer.parseInt(v[16]));
                    java.lang.reflect.Field tempoCombateF = Tanque.class.getDeclaredField("tempoEmCombate");
                    tempoCombateF.setAccessible(true);
                    tempoCombateF.setLong(t, Long.parseLong(v[17]));
                    java.lang.reflect.Field tempoOciosoF = Tanque.class.getDeclaredField("tempoOcioso");
                    tempoOciosoF.setAccessible(true);
                    tempoOciosoF.setLong(t, Long.parseLong(v[18]));
                } catch (Exception e) {}
                if (v.length > 22) {
                    String mods = v[22].replaceAll("^\"|\"$", "");
                    System.out.println("[DEBUG] Campo modulos lido: '" + mods + "'");
                    if (!mods.isBlank()) {
                        try {
                            java.lang.reflect.Field modulosF = Tanque.class.getDeclaredField("modulos");
                            modulosF.setAccessible(true);
                            @SuppressWarnings("unchecked")
                            java.util.List<Modulo> lista = (java.util.List<Modulo>) modulosF.get(t);
                            lista.clear();
                        } catch (Exception ex) {
                            System.out.println("Erro ao limpar módulos do tanque: " + ex.getMessage());
                        }
                        String[] modArr = mods.split("\\|");
                        for (String modStr : modArr) {
                            String[] campos = modStr.split(",");
                            if (campos.length >= 7) {
                                try {
                                    Modulo.TipoModulo tipoModulo = Modulo.TipoModulo.valueOf(campos[0]);
                                    Modulo.StatusModulo statusModulo = Modulo.StatusModulo.valueOf(campos[1]);
                                    int municao = Integer.parseInt(campos[2]);
                                    Modulo.TipoMunicao tipoMunicao = Modulo.TipoMunicao.valueOf(campos[3]);
                                    int tempoRecarga = Integer.parseInt(campos[4]);
                                    int alcance = Integer.parseInt(campos[5]);
                                    int danoBase = Integer.parseInt(campos[6]);
                                    Modulo m = new Modulo(tipoModulo, danoBase, tempoRecarga, alcance, tipoMunicao, municao);
                                    m.setStatus(statusModulo);
                                    t.adicionarModulo(m);
                                } catch (Exception ex) {
                                    System.out.println("Erro ao importar módulo: " + modStr + " - " + ex.getMessage());
                                }
                            } else {
                            }
                        }
                    }
                }
                if (v.length > 21) {
                    String eventos = v[21].replaceAll("^\"|\"$", "");
                    if (!eventos.isBlank()) {
                        String[] eventosArr = eventos.split("\\|");
                        try {
                            java.lang.reflect.Field eventosF = Tanque.class.getDeclaredField("eventos");
                            eventosF.setAccessible(true);
                            @SuppressWarnings("unchecked")
                            java.util.List<String> listaEv = (java.util.List<String>) eventosF.get(t);
                            for (String ev : eventosArr) {
                                listaEv.add(ev);
                            }
                        } catch (Exception e) {}
                    }
                }
                java.lang.reflect.Field idField = Tanque.class.getDeclaredField("id");
                idField.setAccessible(true);
                idField.setInt(t, id);
                if (id > maiorId) maiorId = id;
                tanques.add(t);
            }
            Tanque.atualizarContadorId(maiorId);
            System.out.println("Importação concluída: tanques carregados de '" + caminho + "'.");
        } catch (Exception e) {
            System.out.println("Falha ao importar tanques: " + e.getMessage());
        }
    }
    public void relatorioRankingGlobal() {
        System.out.println("\n--- Ranking Global de Tanques ---");
        tanques.stream()
            .sorted((a, b) -> Integer.compare(b.getScore(), a.getScore()))
            .limit(10)
            .forEach(t -> System.out.println("# " + t.getCodinome() + " (" + t.getClasse() + ") | Piloto: " + t.getPiloto() + " | Score: " + t.getScore()));
    }

    public void relatorioRankingPorModo(Partida.Modo modo) {
        System.out.println("\n--- Ranking por Modo: " + modo + " ---");
        java.util.List<Tanque> usados = new java.util.ArrayList<>();
        for (Partida p : partidas) {
            if (p.getModo() == modo) usados.addAll(p.getTanques());
        }
        usados.stream()
            .distinct()
            .sorted((a, b) -> Integer.compare(b.getScore(), a.getScore()))
            .limit(10)
            .forEach(t -> System.out.println("# " + t.getCodinome() + " (" + t.getClasse() + ") | Piloto: " + t.getPiloto() + " | Score: " + t.getScore()));
    }

    public void relatorioTaxaVitoriaPorClasse() {
        System.out.println("\n--- Taxa de Vitória por Classe ---");
        java.util.Map<String, Integer> vitorias = new java.util.HashMap<>();
        java.util.Map<String, Integer> total = new java.util.HashMap<>();
        for (Tanque t : tanques) {
            total.put(t.getClasse(), total.getOrDefault(t.getClasse(), 0) + 1);
            if (t.getAbates() > 0) vitorias.put(t.getClasse(), vitorias.getOrDefault(t.getClasse(), 0) + 1);
        }
        for (String classe : total.keySet()) {
            int tot = total.get(classe);
            int vit = vitorias.getOrDefault(classe, 0);
            System.out.println(classe + ": " + (tot > 0 ? (100*vit/tot) : 0) + "% de vitória");
        }
    }

    public void relatorioTaxaVitoriaPorPiloto() {
        System.out.println("\n--- Taxa de Vitória por Piloto ---");
        java.util.Map<String, Integer> vitorias = new java.util.HashMap<>();
        java.util.Map<String, Integer> total = new java.util.HashMap<>();
        for (Tanque t : tanques) {
            total.put(t.getPiloto(), total.getOrDefault(t.getPiloto(), 0) + 1);
            if (t.getAbates() > 0) vitorias.put(t.getPiloto(), vitorias.getOrDefault(t.getPiloto(), 0) + 1);
        }
        for (String piloto : total.keySet()) {
            int tot = total.get(piloto);
            int vit = vitorias.getOrDefault(piloto, 0);
            System.out.println(piloto + ": " + (tot > 0 ? (100*vit/tot) : 0) + "% de vitória");
        }
    }

    public void relatorioMapaCalorArenas() {
        System.out.println("\n--- Mapa de Calor das Arenas ---");
        java.util.Map<String, int[]> mapa = new java.util.HashMap<>();
        for (Partida p : partidas) {
            String arena = p.getArena().toString();
            int hora = p.getInicio().getHour();
            mapa.putIfAbsent(arena, new int[24]);
            mapa.get(arena)[hora]++;
        }
        for (String arena : mapa.keySet()) {
            System.out.print(arena + ": ");
            int[] horas = mapa.get(arena);
            for (int h = 0; h < 24; h++) {
                if (horas[h] > 0) System.out.print(h + "h(" + horas[h] + ") ");
            }
            System.out.println();
        }
    }

    public void relatorioTopArmasMunicoes() {
        System.out.println("\n--- Top Armas e Munições ---");
        java.util.Map<String, Integer> danoPorArma = new java.util.HashMap<>();
        java.util.Map<String, Integer> tirosPorArma = new java.util.HashMap<>();
        java.util.Map<String, Integer> acertosPorArma = new java.util.HashMap<>();
        for (Tanque t : tanques) {
            for (Modulo m : t.getModulos()) {
                String key = m.getTipo() + "/" + m.getTipoMunicao();
                danoPorArma.put(key, danoPorArma.getOrDefault(key, 0) + t.getDanoCausado());
                tirosPorArma.put(key, tirosPorArma.getOrDefault(key, 0) + t.getTirosDisparados());
                acertosPorArma.put(key, acertosPorArma.getOrDefault(key, 0) + t.getTirosAcertados());
            }
        }
        danoPorArma.entrySet().stream()
            .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
            .limit(5)
            .forEach(e -> {
                String key = e.getKey();
                int tiros = tirosPorArma.getOrDefault(key, 0);
                int acertos = acertosPorArma.getOrDefault(key, 0);
                double precisao = tiros > 0 ? (100.0 * acertos / tiros) : 0.0;
                System.out.println(key + " | Dano total: " + e.getValue() + " | Precisão: " + String.format("%.2f", precisao) + "%");
            });
    }

    public void relatorioDisponibilidadeFrota() {
        System.out.println("\n--- Disponibilidade da Frota ---");
        tanques.stream()
            .sorted((a, b) -> Integer.compare(b.getObjetivos() + b.getAbates(), a.getObjetivos() + a.getAbates()))
            .limit(10)
            .forEach(t -> System.out.println("# " + t.getCodinome() + " (" + t.getClasse() + ") | Piloto: " + t.getPiloto() + " | Usos: " + (t.getObjetivos() + t.getAbates()) + " | Status: " + t.getStatus()));
    }
    public void listarPartidas() {
        if (partidas.isEmpty()) {
            System.out.println("Nenhuma partida agendada no momento.");
            return;
        }
        for (Partida p : partidas) {
            System.out.println(p);
        }
    }

    public void simularBatalha(Scanner sc) {
        if (partidas.isEmpty()) {
            System.out.println("Não há partidas agendadas para simulação.");
            return;
        }
        System.out.println("Selecione a partida para simular:");
        for (int i = 0; i < partidas.size(); i++) {
            System.out.println((i+1) + " - " + partidas.get(i));
        }
        System.out.print("Digite o número da partida: ");
        int idx = sc.nextInt() - 1;
        sc.nextLine();
        if (idx < 0 || idx >= partidas.size()) {
            System.out.println("Número de partida inválido.");
            return;
        }
        Partida partida = partidas.get(idx);
        java.util.List<Tanque> tanquesPartida = partida.getTanques();
        if (tanquesPartida.size() < 2) {
            System.out.println("A partida precisa de pelo menos 2 tanques para simulação.");
            return;
        }
        System.out.println("Iniciando simulação da batalha...");
        java.util.Random rand = new java.util.Random();
        for (int rodada = 1; rodada <= 5; rodada++) {
            System.out.println("Rodada " + rodada + ":");
            for (Tanque atacante : tanquesPartida) {
                Tanque alvo;
                do {
                    alvo = tanquesPartida.get(rand.nextInt(tanquesPartida.size()));
                } while (alvo == atacante);
                if (atacante.getModulos().isEmpty()) continue;
                Modulo modulo = atacante.getModulos().get(rand.nextInt(atacante.getModulos().size()));
                if (modulo.getMunicao() <= 0) continue;
                int distancia = 200 + rand.nextInt(1000);
                String[] setores = {"frontal","lateral","traseiro"};
                String setor = setores[rand.nextInt(3)];
                int dano = modulo.calcularDano(atacante, alvo, setor, partida.getArena().toString(), distancia);
                if (atacante instanceof Leve leve) dano += leve.bonusFlanqueio(setor);
                if (atacante instanceof Pesado pesado) dano -= pesado.penalidadeTerreno(partida.getArena().toString());
                boolean acerto = rand.nextDouble() < 0.7;
                atacante.registrarTiro(acerto, acerto ? dano : 0, modulo.getTipoMunicao());
                atacante.consumirMunicao(atacante.getModulos().indexOf(modulo), 1);
                if (acerto) {
                    alvo.registrarDanoRecebido(dano);
                    alvo.setIntegridade(alvo.getIntegridade() - dano);
                    if (alvo.getIntegridade() <= 0 && alvo.getStatus() == Tanque.StatusTanque.DESTRUIDO) {
                        atacante.registrarAbate();
                    }
                }
            }
        }
        System.out.println("\nBatalha finalizada! Relatório dos tanques:");
        for (Tanque t : tanquesPartida) {
            System.out.println(t.relatorioDetalhado());
        }
    }
    public void listarTanques() {
        if (tanques.isEmpty()) {
            System.out.println("Nenhum tanque cadastrado no momento.");
            return;
        }
        for (Tanque t : tanques) {
            System.out.println(t);
        }
    }

    public void agendarPartida(Scanner sc) {
        try {
            System.out.println("\n--- Agendamento de Partida ---");
            Partida.Arena arena = null;
            while (arena == null) {
                System.out.print("Escreva a arena desejada(DESERTO, URBANO, CAMPO_ABERTO): ");
                String arenaStr = sc.nextLine();
                if (arenaStr.equalsIgnoreCase("cancelar")) {
                    System.out.println("Agendamento cancelado pelo usuário.");
                    return;
                }
                try {
                    arena = Partida.Arena.valueOf(arenaStr.trim().toUpperCase());
                } catch (Exception ex) {
                    System.out.println("Arena inválida. Opções: " + Arrays.toString(Partida.Arena.values()));
                }
            }

            Partida.Modo modo = null;
            while (modo == null) {
                System.out.println("Modo: 1-Treino, 2-1v1, 3-Equipes 3v3 (ou 0 para cancelar)");
                int modoInt = sc.nextInt();
                sc.nextLine();
                if (modoInt == 0) {
                    System.out.println("Agendamento cancelado pelo usuário.");
                    return;
                }
                modo = switch(modoInt) {
                    case 1 -> Partida.Modo.TREINO;
                    case 2 -> Partida.Modo.UM_VS_UM;
                    case 3 -> Partida.Modo.EQUIPES;
                    default -> null;
                };
                if (modo == null) System.out.println("Modo inválido. Escolha 1, 2 ou 3.");
            }

            Integer hora = null;
            while (hora == null) {
                System.out.print("Início (hora: 0-23, ou -1 para cancelar): ");
                try {
                    hora = sc.nextInt();
                    sc.nextLine();
                    if (hora == -1) {
                        System.out.println("Agendamento cancelado pelo usuário.");
                        return;
                    }
                    if (hora < 0 || hora > 23) {
                        System.out.println("Hora inválida. Informe um valor entre 0 e 23.");
                        hora = null;
                    }
                } catch (Exception ex) {
                    System.out.println("Valor inválido. Informe um número inteiro.");
                    sc.nextLine();
                }
            }
            java.time.LocalDateTime inicio = java.time.LocalDateTime.now().withHour(hora).withMinute(0).withSecond(0).withNano(0);

            Integer duracao = null;
            while (duracao == null) {
                System.out.print("Duração (minutos, >0, ou -1 para cancelar): ");
                try {
                    duracao = sc.nextInt();
                    sc.nextLine();
                    if (duracao == -1) {
                        System.out.println("Agendamento cancelado pelo usuário.");
                        return;
                    }
                    if (duracao <= 0) {
                        System.out.println("Duração inválida. Informe um valor maior que zero.");
                        duracao = null;
                    }
                } catch (Exception ex) {
                    System.out.println("Valor inválido. Informe um número inteiro.");
                    sc.nextLine();
                }
            }

            java.util.List<Tanque> tanquesPartida = new java.util.ArrayList<>();
            System.out.println("Selecione os tanques para a partida (digite o número, -1 para cancelar):");
            for (int i = 0; i < tanques.size(); i++) {
                System.out.println((i+1) + " - " + tanques.get(i));
            }
            while (true) {
                if (modo == Partida.Modo.UM_VS_UM && tanquesPartida.size() == 2) {
                    System.out.println("Limite de 2 tanques atingido para o modo 1v1.");
                    break;
                }
                if (modo == Partida.Modo.EQUIPES && tanquesPartida.size() == 6) {
                    System.out.println("Limite de 6 tanques atingido para o modo 3v3.");
                    break;
                }
                System.out.print("Tanque #: ");
                int idx = sc.nextInt();
                sc.nextLine();
                if (idx == -1) {
                    System.out.println("Agendamento cancelado pelo usuário.");
                    return;
                }
                if (idx == 0) break;
                if (idx < 1 || idx > tanques.size()) {
                    System.out.println("Número de tanque inválido.");
                    continue;
                }
                Tanque t = tanques.get(idx-1);
                if (!tanquesPartida.contains(t)) tanquesPartida.add(t);
                if (modo == Partida.Modo.UM_VS_UM && tanquesPartida.size() == 2) {
                    System.out.println("2 tanques selecionados para o modo 1v1.");
                    break;
                }
                if (modo == Partida.Modo.EQUIPES && tanquesPartida.size() == 6) {
                    System.out.println("6 tanques selecionados para o modo 3v3.");
                    break;
                }
            }
            if (modo == Partida.Modo.UM_VS_UM && tanquesPartida.size() != 2) {
                System.out.println("É necessário selecionar exatamente 2 tanques para o modo 1v1.");
                return;
            }
            if (modo == Partida.Modo.EQUIPES && tanquesPartida.size() != 6) {
                System.out.println("É necessário selecionar exatamente 6 tanques para o modo 3v3.");
                return;
            }
            if (modo == Partida.Modo.TREINO && tanquesPartida.size() < 2) {
                System.out.println("É necessário selecionar pelo menos 2 tanques para agendar uma partida.");
                return;
            }

            System.out.println("\nResumo da partida a ser agendada:");
            System.out.println("Arena: " + arena);
            System.out.println("Modo: " + modo);
            System.out.println("Início: " + inicio.getHour() + ":00");
            System.out.println("Duração: " + duracao + " minutos");
            System.out.println("Tanques:");
            for (Tanque t : tanquesPartida) {
                System.out.println("- " + t);
            }
            System.out.print("Confirmar agendamento? (s/n): ");
            String conf = sc.nextLine();
            if (!conf.trim().equalsIgnoreCase("s")) {
                System.out.println("Agendamento cancelado pelo usuário.");
                return;
            }

            Partida nova = new Partida(arena, modo, inicio, duracao, tanquesPartida);
            for (Partida p : partidas) {
                if (nova.conflitaCom(p)) {
                    System.out.println("Conflito: já existe uma partida agendada nesta arena para esse horário!");
                    return;
                }
                if (nova.tanqueEmConflito(p)) {
                    System.out.println("Conflito: algum tanque já está agendado em outra partida nesse horário!");
                    return;
                }
            }
            partidas.add(nova);
            System.out.println("Partida agendada com sucesso!");
        } catch (Exception e) {
            System.out.println("Falha ao agendar partida: " + e.getMessage());
        }
    }
    private final List<Tanque> tanques = new ArrayList<>();
    private final List<Partida> partidas = new ArrayList<>();

    public void cadastrarTanque(Scanner sc){
        if (tanques.size() >= 12) {
            System.out.println("Limite máximo de tanques atingido (12).");
            return;
        }
        try {
            String nome = solicitarString(sc, "Codinome: ");
            String classe = solicitarClasse(sc);
            String piloto = solicitarString(sc, "Nome do piloto: ");
            Tanque tanque = TanqueFactory.criarTanque(classe, nome, piloto);
            adicionarModulosAoTanque(sc, tanque, classe);
            tanques.add(tanque);
            System.out.println("Tanque cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Falha ao cadastrar tanque: " + e.getMessage());
        }
    }

    private String solicitarString(Scanner sc, String mensagem) {
        System.out.print(mensagem);
        String valor = sc.nextLine();
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("Campo obrigatório: " + mensagem.trim());
        return valor;
    }

    private String solicitarClasse(Scanner sc) {
        System.out.println("Escolha a classe do tanque:");
        System.out.println("1 - Leve (Blindagem: 50, Velocidade: 80, Poder de Fogo: 40)");
        System.out.println("2 - Médio (Blindagem: 70, Velocidade: 60, Poder de Fogo: 60)");
        System.out.println("3 - Pesado (Blindagem: 100, Velocidade: 40, Poder de Fogo: 90)");
        System.out.print("Classe (1-Leve, 2-Médio, 3-Pesado): ");
        int tipo = sc.nextInt();
        sc.nextLine(); // limpar buffer
        if (tipo == 1) return "Leve";
        if (tipo == 2) return "Medio";
        if (tipo == 3) return "Pesado";
        throw new IllegalArgumentException("Classe inválida! Informe 1, 2 ou 3.");
    }

    private void adicionarModulosAoTanque(Scanner sc, Tanque t, String classe) {
        System.out.println("Selecione até 3 módulos para o tanque:");
        int tipo = classe.equals("Leve") ? 1 : classe.equals("Medio") ? 2 : 3;
        for (int i = 0; i < 3; i++) {
            System.out.println("1 - Canhão (Dano Base: " + ((tipo == 3) ? 90 : (tipo == 2) ? 60 : 40) + ", Tempo de Recarga: " + ((tipo == 3) ? 6 : (tipo == 2) ? 4 : 2) + "s, Alcance: 1000m, Munição: 10, Tipo: Perfurante)");
            System.out.println("2 - Metralhadora (Dano Base: " + ((tipo == 3) ? 30 : (tipo == 2) ? 20 : 15) + ", Tempo de Recarga: 1s, Alcance: 400m, Munição: 100, Tipo: Fragmentação)");
            System.out.println("3 - Míssil (Dano Base: " + ((tipo == 3) ? 120 : (tipo == 2) ? 80 : 60) + ", Tempo de Recarga: 8s, Alcance: 1500m, Munição: 5, Tipo: Explosiva)");
            System.out.print("Escolha o tipo do módulo (ou 0 para parar): ");
            int mod = sc.nextInt();
            sc.nextLine();
            if (mod == 0) break;
            Modulo.TipoModulo tipoModulo;
            Modulo.TipoMunicao tipoMunicao;
            int danoBase = 0, tempoRecarga = 0, alcance = 0, municao = 0;
            switch (mod) {
                case 1: // Canhão
                    tipoModulo = Modulo.TipoModulo.CANHAO;
                    danoBase = (tipo == 3) ? 90 : (tipo == 2) ? 60 : 40;
                    tempoRecarga = (tipo == 3) ? 6 : (tipo == 2) ? 4 : 2;
                    alcance = 1000;
                    municao = 10;
                    tipoMunicao = Modulo.TipoMunicao.PERFURANTE;
                    break;
                case 2: // Metralhadora
                    tipoModulo = Modulo.TipoModulo.METRALHADORA;
                    danoBase = (tipo == 3) ? 30 : (tipo == 2) ? 20 : 15;
                    tempoRecarga = 1;
                    alcance = 400;
                    municao = 100;
                    tipoMunicao = Modulo.TipoMunicao.FRAGMENTACAO;
                    break;
                case 3: // Míssil
                    tipoModulo = Modulo.TipoModulo.MISSIL;
                    danoBase = (tipo == 3) ? 120 : (tipo == 2) ? 80 : 60;
                    tempoRecarga = 8;
                    alcance = 1500;
                    municao = 5;
                    tipoMunicao = Modulo.TipoMunicao.EXPLOSIVA;
                    break;
                default:
                    continue;
            }
            Modulo modulo = ModuloFactory.criarModulo(tipoModulo, danoBase, tempoRecarga, alcance, tipoMunicao, municao);
            t.adicionarModulo(modulo);
        }
    }
}
