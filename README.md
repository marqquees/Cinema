# 🎬 GrandeEcrã © — Sistema de Gestão e Reserva de Cinema

Aplicação de consola desenvolvida em **Java** para a cadeia de cinemas **GrandeEcrã ©**, no âmbito do módulo de Programação Estruturada da formação em Software Development no **CESAE Digital**. O programa permite gerir as operações administrativas do cinema (análise estatística de vendas e reposição de lotações) e disponibiliza uma interface interativa para os clientes (consulta do cartaz, mapas de ocupação de salas, reserva de lugares, sistema inteligente de recomendação de filmes e um quiz cinematográfico).

---

## 🛠️ Tecnologias e Conceitos Utilizados

- **Linguagem**: Java (JDK 11+)
- **Persistência de Dados**: Leitura, manipulação e reescrita de ficheiros de texto (`.txt`) e tabelas separadas por vírgulas (`.csv`) via `java.io.File` e `java.util.Scanner`
- **Estruturas de Dados**: Matrizes multidimensionais (`int[][]`), vetores paralelos e manipulação de cadeias de texto (`String.split()`, `compareToIgnoreCase`)
- **Algoritmia**: Algoritmos de ordenação com critérios duplos/triplos de desempate (*Selection Sort*), algoritmos de pontuação e seleções aleatórias sem repetição

---

## 📂 Ficheiros de Dados do Projeto

O sistema opera com recurso aos seguintes ficheiros de suporte:

| Ficheiro | Descrição |
| :--- | :--- |
| `GrandeEcra_AdminLogin.csv` | Registo de credenciais de utilizadores administrativos (username e password). |
| `GrandeEcra_Bilhetes.csv` | Histórico detalhado de bilhetes vendidos (id, cliente, filme, sala, sessão, tipo e valor). |
| `GrandeEcra_Filmes.csv` | Catálogo de filmes (título, género, realizador, ano, duração, idade mínima e classificação). |
| `GrandeEcra_Quiz.csv` | Banco de perguntas de escolha múltipla para o quiz cinematográfico. |
| `Sala_Mar.csv` | Matriz de ocupação da Sala Mar (6 filas x 8 lugares = 48 lugares). |
| `Sala_Terra.csv` | Matriz de ocupação da Sala Terra (10 filas x 12 lugares = 120 lugares). |
| `Sala_Sol.csv` | Matriz de ocupação da Sala Sol (12 filas x 16 lugares = 192 lugares). |
| `GrandeEcra_Cartaz.txt` | Cartaz cinematográfico ilustrado em ASCII Art. |
| `GrandeEcra_Copyright.txt` | Ficheiro de créditos finais com a moldura de encerramento do programa. |

---

## 🚀 Funcionalidades da Aplicação

### 🔑 Autenticação e Menu Inicial
- **Área Admin**: Acesso protegido por verificação de login e palavra-passe no ficheiro de credenciais.
- **Área Cliente**: Acesso direto às funcionalidades de consulta, reservas e entretenimento.

---

### 🛠️ Menu Admin
1. **Consultar Ficheiros**: Leitura e visualização integral de qualquer um dos ficheiros do projeto.
2. **Estatísticas Gerais de Vendas**: Apresentação do total de bilhetes vendidos, receita acumulada e valor médio por bilhete.
3. **Receita por Sala**: Detalhe da faturação individualizada para as salas Mar, Terra e Sol.
4. **Receita por Filme**: Pesquisa da faturação e número de ingressos vendidos para um filme específico.
5. **Top 3 Filmes com Maior Receita**: Cálculo da receita acumulada por filme com ordenação decrescente e desempate por ordem alfabética do título.
6. **Resetar Lotação de uma Sala**: Limpeza da matriz de ocupação de uma sala (reposição a zeros) com confirmação do utilizador e atualização imediata em ficheiro CSV.

---

### 🎟️ Menu Cliente
1. **Novo Registo**: Simulação de registo de novos clientes com validação de dados de contacto.
2. **Consultar Cartaz Cinematográfico**: Apresentação visual do cartaz em ASCII Art.
3. **Pesquisar Filmes**: Filtragem de filmes por género (insensível a maiúsculas/minúsculas).
4. **Visualizar Mapa de uma Sala**: Exibição gráfica da grelha de lugares com letras nas filas (`A`, `B`, `C`...) e números nos lugares, utilizando `O` (disponível) e `X` (ocupado), juntamente com a taxa de ocupação atual.
5. **Reservar Bilhetes**: Seleção interativa e reserva de múltiplos lugares com validação de disponibilidade e gravação persistente no ficheiro CSV da sala.
6. **Recomendar Filmes**: Algoritmo de recomendação personalizado baseado no perfil do cliente (idade, género preferido, tempo disponível e ano mínimo de lançamento) com cálculo de pontuação e critérios de desempate.
7. **Quiz Cinematográfico**: Jogo interativo em 3 modalidades (Curta-Metragem, Longa-Metragem e Saga) com perguntas aleatórias sem repetição e tabela final de classificação por desempenho.