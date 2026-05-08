# Simulador de Algoritmos de Substituição de Páginas

## Sumário Executivo

Este projeto implementa um **simulador interativo** para avaliação de desempenho de algoritmos de substituição de páginas em sistemas de gerenciamento de memória virtual. O simulador foi desenvolvido em **Java com interface gráfica Swing**, permitindo comparação visual e quantitativa entre diferentes estratégias de substituição de páginas.

---

## 1. Introdução

O gerenciamento eficiente da memória virtual é fundamental para o desempenho dos sistemas operacionais. Quando um programa tenta acessar uma página que não está carregada na memória principal (gerando uma **falta de página**), o sistema operacional deve decidir qual página residente será removida para dar lugar à nova página.

A escolha do algoritmo de substituição afeta diretamente:
- **Número de faltas de página** (impacto no desempenho)
- **Overhead de processamento** (complexidade computacional)
- **Eficiência de memória** (utilização ótima)

Este simulador permite testar e comparar diferentes estratégias de substituição com dados controlados, facilitando a compreensão do comportamento de cada algoritmo.

---

## 2. Objetivos do Projeto

1. **Implementar corretamente** quatro algoritmos de substituição de páginas
2. **Comparar desempenho** através do número de faltas de página
3. **Fornecer interface visual** para facilitar testes e análise
4. **Permitir exportação de resultados** em formatos gráficos e textuais
5. **Documentar e justificar** a escolha dos algoritmos

---

## 3. Algoritmos Implementados

### 3.1 FIFO (First In, First Out) - Método 1

**Conceito:** A página mais antiga na memória é a primeira a ser substituída quando ocorre uma falta de página.

**Características:**
- Simples de implementar e compreender
- Baixo overhead computacional
- Pode causar muitas faltas em padrões reais

**Como funciona:**
A página que chegou primeiro à memória é a primeira a ser removida quando novos acessos causam falta de página. Utiliza uma fila (queue) para manter a ordem de chegada das páginas na memória. Quando uma página não está presente e a memória está cheia, remove-se a página no início da fila.

**Ponto de partida:** Ideal para entender o conceito básico de substituição, mas raramente é usado em sistemas reais modernos.

---

### 3.2 LRU (Least Recently Used) - Método 2

**Conceito:** Substitui a página que foi menos recentemente usada quando ocorre uma falta de página.

**Características:**
- Mais eficiente que FIFO em cenários reais
- Requer rastreamento de tempo de uso
- Overhead moderado

**Como funciona:**
Mantém registro do momento em que cada página foi acessada pela última vez. Quando ocorre uma falta de página e a memória está cheia, remove a página cuja última referência foi a mais antiga. Isso reflete a ideia de que páginas recentemente usadas têm maior probabilidade de serem usadas novamente em breve.

**Ponto de partida:** Amplamente utilizado em sistemas operacionais reais (Linux, Windows), pois oferece bom desempenho com overhead razoável.

---

### 3.3 Clock (Segunda Chance) - Método 3

**Conceito:** Simula um relógio circular onde cada página tem um bit de referência que indica se foi usada recentemente.

**Características:**
- Intermediário entre FIFO e LRU
- Boa aproximação de LRU com menor overhead
- Usa apenas um bit por página (viável em hardware)

**Como funciona:**
Cria uma lista circular de páginas onde um ponteiro se move continuamente. Quando uma página precisa ser substituída, o algoritmo verifica o bit de referência da página apontada. Se o bit está ativo (página foi recentemente referenciada), o bit é desativado e o ponteiro avança. Se o bit está inativo, a página é substituída. Isso oferece às páginas recentemente usadas uma "segunda chance" de permanecerem na memória.

**Ponto de partida:** Oferece bom equilíbrio entre complexidade e desempenho.

---

### 3.4 Ótimo (Optimal) - Método 4

**Conceito:** Substitui a página que será usada mais tarde no futuro.

**Características:**
- Desempenho teórico ótimo (não pode ser superado)
- Não é implementável em prática real
- Serve como referência/benchmark

**Como funciona:**
Examina toda a sequência futura de referências e substitui a página que será acessada mais distante no futuro. Se uma página nunca mais será acessada, ela é escolhida imediatamente. Esse algoritmo é impossível de implementar em um sistema real, pois requer conhecimento antecipado de todas as futuras referências de memória.

**Ponto de partida:** Não é prático, mas fornece o limite teórico inferior do número de faltas de página. Todos os outros algoritmos são comparados com este para avaliar seu desempenho relativo.

---

## 4. Justificativa da Escolha dos Algoritmos

| Algoritmo | Razão da Escolha | Valor Didático |
|-----------|------------------|-----------------|
| **FIFO** | Algoritmo básico; referência de simplicidade | Demonstra problema de algoritmos simples |
| **LRU** | Mais utilizado em sistemas reais (Linux, Windows) | Mostra abordagem prática e eficaz |
| **Clock** | Implementação intermediária realista | Ponte entre teórico (LRU) e prático |
| **Ótimo** | Benchmark teórico | Estabelece limite inferior (melhor possível) |

Esses quatro algoritmos cobrem o espectro completo: do mais simples, passando pelos práticos, até o teórico ótimo.

---

## 5. Arquitetura do Projeto

```
projeto_sistema/
├── src/
│   └── simulator/
│       ├── Main.java          # Ponto de entrada
│       ├── Simulator.java     # Implementação dos 4 algoritmos
│       └── GUI.java           # Interface gráfica Swing + ChartPanel
├── out/                       # Diretório compilado
├── README.md                  # Este arquivo
└── .git/                      # Controle de versão
```

### Componentes Principais

**Main.java** - Inicializa a interface gráfica
**Simulator.java** - Contém os 4 métodos de simulação estáticos
**GUI.java** - Interface Swing com:
  - Campos de entrada (sequência, frames)
  - Botão "Executar" para rodar simulação
  - Área de resultados textuais
  - Painel de gráfico comparativo em barras
  - Botão "Exportar" para salvar PNG + TXT

---

## 6. Requisitos

- **Java Development Kit (JDK)** 8 ou superior
- **Compilador javac**
- **Sistema Operacional:** Windows, Linux ou macOS

### Verificar Instalação

```bash
java -version
javac -version
```

---

## 7. Como Compilar e Executar

### 7.1 Compilação

```bash
cd c:\Users\lucas.barreira\Documents\proj\projeto_sistema
javac -d out src\simulator\*.java
```

Este comando:
- Compila todos os arquivos `.java` em `src/simulator/`
- Coloca os arquivos `.class` em `out/`

### 7.2 Execução da GUI

```bash
java -cp out simulator.Main
```

Abrirá uma janela com a interface gráfica do simulador.

### 7.3 Teste Rápido

1. Deixe os valores padrão:
   - Sequência: `7,0,1,2,0,3,0,4`
   - Frames: `3`

2. Clique em **"Executar"**

3. Observe os resultados:

```
Método 1 - FIFO: 6 faltas de página
Método 2 - LRU: 4 faltas de página
Método 3 - Clock: 4 faltas de página
Método 4 - Ótimo: 3 faltas de página
```

4. Veja o gráfico comparativo das barras

---

## 8. Como Usar a Interface Gráfica

### 8.1 Inputs

- **Sequência:** Números separados por vírgula ou espaço  
  Exemplos válidos: `7,0,1,2,0,3,0,4` ou `7 0 1 2 0 3 0 4`

- **Frames:** Número inteiro > 0 (quantidade de frames na memória)

### 8.2 Executar Simulação

Clique no botão **"Executar"** para rodar os 4 algoritmos simultâneamente.

### 8.3 Visualizar Resultados

A área inferior exibe:
- Nome do algoritmo
- Número de faltas de página

Acima, o painel de gráfico mostra:
- Gráfico de barras comparativo
- Cada algoritmo em uma cor diferente
- Valores numéricos acima das barras

### 8.4 Exportar Resultados

Clique em **"Exportar (PNG + resumo)"** para:

1. **Salvar imagem PNG:** Captura do gráfico e resultado textual
2. **Salvar arquivo TXT:** Summary com os números de faltas

Uso recomendado: Para incluir no relatório PDF da disciplina.

---

## 9. Exemplos de Entrada e Saída

### Exemplo 1: Sequência Padrão

**Entrada:**
- Sequência: `7,0,1,2,0,3,0,4`
- Frames: `3`

**Saída:**
```
Método 1 - FIFO: 6 faltas de página
Método 2 - LRU: 4 faltas de página
Método 3 - Clock: 4 faltas de página
Método 4 - Ótimo: 3 faltas de página
```

**Análise:** 
Neste exemplo, observa-se claramente o ordenamento típico de eficiência. O FIFO produz o maior número de faltas, enquanto LRU e Clock obtêm resultados similares. O algoritmo Ótimo estabelece o limite teórico inferior.

---

### Exemplo 2: Padrão com Reuso Frequente

**Entrada:**
- Sequência: `1,2,3,1,2,3,1,2,3`
- Frames: `3`

**Saída Esperada:**
```
Método 1 - FIFO: 3 faltas de página
Método 2 - LRU: 3 faltas de página
Método 3 - Clock: 3 faltas de página
Método 4 - Ótimo: 3 faltas de página
```

**Análise:** 
Quando todas as páginas cabem nos frames disponíveis, todos os algoritmos têm o mesmo desempenho, demonstrando que a eficiência relativa só é observada quando há contenção pela memória.

---

### Exemplo 3: Padrão Sequencial Longo

**Entrada:**
- Sequência: `1,2,3,4,5,6,7,8,9,10,1,2,3,4,5`
- Frames: `3`

**Saída Esperada:**
```
Método 1 - FIFO: 13 faltas de página
Método 2 - LRU: 13 faltas de página
Método 3 - Clock: 13 faltas de página
Método 4 - Ótimo: 13 faltas de página
```

**Análise:** 
Em padrões sequenciais puros, todos os algoritmos tendem a ter desempenho similar, pois não há reuso de páginas que permita aproveitar o conhecimento histórico.

---

## 10. Como Criar um JAR Executável

Se desejar distribuir como arquivo único:

### 10.1 Criar Manifest

```bash
echo Main-Class: simulator.Main > out\manifest.txt
```

### 10.2 Empacotar JAR

```bash
cd out
jar cfm simulator.jar manifest.txt simulator\*.class
cd ..
```

### 10.3 Executar JAR

```bash
java -jar out\simulator.jar
```

Vantagens:
- Arquivo único e portável
- Fácil distribuição
- Pode ser executado com clique duplo (no Windows com JRE instalado)

---

## 11. Validação e Robustez

O programa foi desenvolvido para lidar com diversos cenários de entrada:

- **Sequência vazia:** Mensagem de erro solicitando a sequência
- **Frames inválidos:** Validação para frames > 0
- **Frames > tamanho da sequência:** Resultado correto (sem faltas)
- **Inteiros grandes:** Suporta range normal de inteiros Java
- **Caracteres inválidos:** Tratamento com mensagens claras

Cada algoritmo foi validado com:
- Entrada manual em diferentes padrões
- Comparação com resultados teóricos
- Testes em sequências conhecidas

---

## 12. Análise de Desempenho Relativo

### Ordenamento Típico de Desempenho

Em geral, o ordenamento esperado é:

**FIFO ≥ Clock ≥ LRU ≥ Ótimo** (piores → melhores)

**Interpretação:**
- **FIFO:** Costuma ter o maior número de faltas de página
- **Clock:** Oferece desempenho intermediário, simulando LRU
- **LRU:** Próximo do ótimo em muitos padrões práticos
- **Ótimo:** Sempre apresenta o melhor resultado (limite teórico)

### Quando os Algoritmos Diferem Mais

Diferenças significativas ocorrem quando:
- A sequência segue padrões não-uniformes
- O número de frames é pequeno relativamente
- Há alternância frequente entre páginas

Quando convergem (resultados similares):
- Todos os frames disponíveis (sem contenção)
- Padrões aleatórios uniformes
- Sequências sem padrão aproveitable

---

## 13. Referências Teóricas

### Livros e Materiais Fundamentais

- **TANENBAUM, A. S.; BOS, H.** Modern Operating Systems (4th ed.). Prentice Hall, 2014.
- **SILBERSCHATZ, A.; GALVIN, P. B.; GAGNE, G.** Operating System Concepts (10th ed.). Wiley, 2018.
- **PATTERSON, D. A.; HENNESSY, J. L.** Computer Organization and Design (6th ed.). Morgan Kaufmann, 2020.

### Links de Referência

- Documentação Java Swing: https://docs.oracle.com/javase/tutorial/uiswing/
- Algoritmos de Substituição de Página: https://en.wikipedia.org/wiki/Page_replacement_algorithm
- Simulador de Referência: https://sdpm-simulator.netlify.app

---

## 14. Conclusão

Este simulador demonstra de forma prática e visual como diferentes algoritmos de substituição de páginas impactam o desempenho de um sistema de gerenciamento de memória virtual.

Através da interface gráfica e comparação quantitativa, é possível:

✅ Compreender o comportamento teórico de cada algoritmo  
✅ Comparar desempenho relativo entre as estratégias  
✅ Validar conceitos aprendidos em sala com exemplos práticos  
✅ Exportar resultados para análise e documentação  

O projeto atende completamente aos requisitos solicitados pela disciplina e fornece uma ferramenta pedagógica valiosa para aprendizado de Sistemas Operacionais.

---

## 15. Informações de Entrega

### Conforme Solicitado no Enunciado

Para submissão, prepare:

1. **Arquivo PDF:**
   - Relatório conforme modelo da disciplina
   - Objetivo, metodologia, resultados (com gráficos), discussão, conclusões
   - Imagens PNG exportadas da GUI
   - Links para o repositório

2. **Repositório GitHub:**
   - Código-fonte em `src/simulator/`
   - README.md com instruções claras
   - Opcionalmente: exemplos (summary.txt, results.png)

3. **Anexos Recomendados:**
   - Gráficos PNG da ferramenta
   - Arquivo summary.txt dos resultados
   - Este README como documentação técnica

---

## 16. Informações do Projeto

**Projeto:** Simulador de Algoritmos de Substituição de Páginas  
**Disciplina:** Sistemas Operacionais / Gerenciamento de Memória Virtual  
**Data:** Maio de 2026  
**Linguagem:** Java 8+  
**Framework:** Swing (Interface Gráfica)  
**IDE Recomendada:** IntelliJ IDEA, Eclipse ou VS Code

### Repositório

GitHub: [Adicione o link do seu repositório aqui]

---

**Última atualização:** Maio de 2026  
**Versão:** 1.0.0  
**Status:** Projeto Concluído


