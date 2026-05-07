 # Simulador de Algoritmos de Substituição de Páginas

Este repositório contém o simulador que desenvolvi para a atividade da disciplina. O objetivo foi comparar o número de faltas de página entre quatro algoritmos escolhidos do enunciado: **FIFO**, **LRU**, **Clock** e **Ótimo**. O programa recebe uma sequência de páginas (inteiros) e um número de frames e retorna as faltas de página de cada método.

Resumo do que foi implementado
- Entrada: sequência de inteiros representando referências de páginas (campo na GUI ou entrada direta).
- Algoritmos implementados: `FIFO`, `LRU`, `Clock` (segunda chance) e `Ótimo`.
- Saída: exibe o número de faltas por método no formato pedido ("Método 1 - X faltas de página" etc.) e mostra um gráfico comparativo.
- Interface: GUI em Swing com opção de exportar o gráfico em PNG e salvar um `summary.txt` com os resultados.

Como rodar (Java 8+)

1. Verifique o Java instalado:

```
java -version
javac -version
```

2. Compile as classes (no diretório do projeto):

```
javac -d out src\simulator\*.java
```

3. Execute a interface gráfica:

```
java -cp out simulator.Main
```

4. Teste rápido na GUI:
- Sequência: `7,0,1,2,0,3,0,4`
- Frames: `3`
- Clique em `Executar` — os resultados aparecem na área de texto.
- Para salvar: clique em `Exportar (PNG + resumo)` e salve a imagem do gráfico e o `summary.txt`.

Como empacotar (opcional)

Se quiser criar um JAR executável:

```
mkdir out
javac -d out src\simulator\*.java
echo Main-Class: simulator.Main > out\manifest.txt
cd out
jar cfm simulator.jar manifest.txt simulator\*.class
cd ..
java -jar out\simulator.jar
```

O que enviar no AVA (conforme enunciado)
- PDF com relatório seguindo o modelo solicitado: objetivo, metodologia, resultados (com gráficos), discussão e conclusões.
- Link para o repositório com o código e o `README.md` com instruções de execução.
- Anexos: imagens dos gráficos (PNG) e o `summary.txt` gerado pela GUI.

Observações e recomendações para a apresentação
- O simulador implementa 4 métodos conforme pedido; use a GUI para demonstrar os resultados em tempo real.
- Para facilitar a correção, inclua no PDF um link direto para este repositório e instruções curtas (copie os comandos de compilação do tópico "Como rodar").
- Se preferir, eu posso adicionar os algoritmos `NFU` e `Envelhecimento` (opcional) — me diga se quer que eu implemente.

Contato / notas finais
Se algo não funcionar na sua máquina, copie o erro aqui e corrijo rápido. Boa sorte na apresentação!


