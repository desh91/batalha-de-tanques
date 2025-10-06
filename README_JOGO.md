# Guia de Jogo: Batalha de Tanques

Este guia explica como jogar o simulador de batalhas de tanques, desde a criação de tanques até a simulação de partidas.

## Passo 1: Iniciar o Jogo

1. Certifique-se de que o projeto foi compilado e está pronto para execução.
2. No terminal, execute o comando para iniciar o jogo:

   **No Windows:**
   ```powershell
   java -cp bin Main
   ```
   **No Linux/Mac:**
   ```bash
   java -cp bin Main
   ```

3. O menu principal será exibido com as opções disponíveis.

## Passo 2: Criar um Tanque

1. Escolha a opção `1 - Cadastrar tanque` no menu principal.
2. Insira as informações solicitadas:
   - **Codinome:** Nome do tanque (exemplo: "Furacão").
   - **Classe:** Escolha entre `Leve`, `Médio` ou `Pesado`.
   - **Piloto:** Nome do piloto responsável pelo tanque.
3. Adicione módulos ao tanque:
   - Escolha até 3 módulos (exemplo: Canhão, Metralhadora, Míssil).
   - Cada módulo tem características específicas, como dano, alcance e tipo de munição.
4. Após preencher todas as informações, o tanque será cadastrado com sucesso.

## Passo 3: Listar Tanques

1. Escolha a opção `2 - Listar tanques` no menu principal.
2. Todos os tanques cadastrados serão exibidos com suas informações detalhadas.

## Passo 4: Agendar uma Partida

1. Escolha a opção `3 - Agendar partida` no menu principal.
2. Insira as informações solicitadas:
   - **Arena:** Escolha entre `Deserto`, `Urbano` ou `Campo Aberto`.
   - **Modo:** Escolha entre `Treino`, `1v1` ou `Equipes 3v3`.
   - **Horário de início:** Informe a hora (0-23).
   - **Duração:** Informe a duração da partida em minutos.
3. Selecione os tanques participantes:
   - Para `1v1`, selecione exatamente 2 tanques.
   - Para `3v3`, selecione exatamente 6 tanques.
   - Para `Treino`, selecione pelo menos 2 tanques.
4. Confirme o agendamento. A partida será salva com sucesso.

## Passo 5: Listar Partidas

1. Escolha a opção `4 - Listar partidas` no menu principal.
2. Todas as partidas agendadas serão exibidas com seus detalhes.

## Passo 6: Simular uma Batalha

1. Escolha a opção `5 - Simular batalha` no menu principal.
2. Selecione a partida que deseja simular.
3. A simulação será executada automaticamente, e o relatório final será exibido com os resultados:
   - Tanques destruídos
   - Dano causado
   - Abates e assistências
   - Estatísticas detalhadas

## Dicas de Jogo

- **Escolha estratégica de tanques:** Tanques leves são rápidos, médios são equilibrados e pesados têm alta resistência.
- **Aproveite os bônus de terreno:** Certos módulos e tanques têm vantagens em terrenos específicos.
- **Gerencie os módulos:** Certifique-se de que os tanques têm munição suficiente e evite superaquecimento.

---
Divirta-se jogando Batalha de Tanques!