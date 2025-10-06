# Batalha de Tanques

Este projeto é um simulador de batalhas de tanques em Java, com menu interativo, cadastro de tanques, agendamento de partidas, simulação de batalhas e exportação/importação de dados via CSV.

## Pré-requisitos

- **Java JDK 11** ou superior instalado
- Um editor de código (VS Code, IntelliJ, Eclipse, etc.)
- (Opcional) Terminal para executar comandos

## Estrutura do Projeto

```
BatalhaDeTanques/
├── src/         # Código-fonte Java (.java)
├── bin/         # Classes compiladas (.class)
├── lib/         # (Opcional) Bibliotecas externas
├── a.csv        # Exemplo de arquivo CSV
```

## Como compilar o projeto

1. Abra o terminal na pasta `BatalhaDeTanques`.
2. Compile todos os arquivos Java do diretório `src` para o diretório `bin`:

   **No Windows:**
   ```powershell
   javac -d bin src/*.java
   ```
   **No Linux/Mac:**
   ```bash
   javac -d bin src/*.java
   ```

## Como executar o projeto

1. No terminal, ainda na pasta `BatalhaDeTanques`, execute:

   **No Windows:**
   ```powershell
   java -cp bin Main
   ```
   **No Linux/Mac:**
   ```bash
   java -cp bin Main
   ```

2. O menu interativo será exibido. Siga as instruções na tela para cadastrar tanques, agendar partidas, simular batalhas, exportar/importar dados, etc.

## Importação/Exportação de CSV
- Para importar tanques, use a opção do menu e informe o caminho do arquivo CSV (exemplo: `a.csv`).
- Para exportar, escolha a opção correspondente e informe o nome do arquivo de destino.

## Observações
- Os arquivos `.class` são gerados automaticamente na compilação. Não edite manualmente.
- O projeto não depende de bibliotecas externas.
- Para dúvidas consulte os comentários no código-fonte.

---
Desenvolvido por Rafael Arruda sales e Gustavo Alencar Saboia lobato para fins didáticos e de simulação.
"# batalha-de-tanques" 
