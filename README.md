# 📌 Atividade Individual - Tema: Caixa Branca (Parte 1)

Este documento apresenta a decomposição do código em **nós**, **arestas**, **caminhos básicos** e o a partir das etapas **Notação de grafo de fluxo**, **Complexidade ciclomática**.
João Henrique Santos da Silva - 247529 - 15/11/2025

---

# 🔷 1. Nós (N)

![Grafo de Fluxo](grafo_de_fluxo/grafoo.jpg)


## 📘 Método `conectarBD()`

| Nó | Trecho | Descrição |
|----|--------|-----------|
| **1** | `Connection conn = null;` | Declara a variável de conexão |
| **2** | `try {` | Entrada no bloco try |
| **3** | `Class.forName(...).newInstance();` | Carregamento do driver MySQL |
| **4** | `String url = "...";` | Define a URL de conexão |
| **5** | `conn = DriverManager.getConnection(url);` | Tentativa de conexão |
| **6** | `catch(Exception e){}` | Tratamento de exceção |
| **7** | `return conn;` | Retorno da conexão |

---

## 📘 Variáveis globais

| Nó | Trecho | Descrição |
|----|--------|-----------|
| **8** | `String nome = "";` | Variável global de nome |
| **9** | `boolean result = false;` | Variável global com resultado inicial |

---

## 📘 Método `verificarUsuario(String login, String senha)`

| Nó | Trecho | Descrição |
|----|--------|-----------|
| **10** | `boolean verificarUsuario(...){` | Entrada no método |
| **11** | `String sql = "";` | Declaração inicial do SQL |
| **12** | `Connection conn = conectarBD();` | Chamada do método de conexão |
| **13** | `sql += "select nome from usuarios ";(...)` | Concatenação dos trechos SQL |
| **14** | `try {` | Entrada no try |
| **15** | `Statement st = conn.createStatement();` | Criação do Statement |
| **16** | `ResultSet rs = st.executeQuery(sql);` | Execução da consulta |
| **17** | `if(rs.next())` | Condicional |
| **18** | `catch(Exception e){}` | Tratamento de exceção |
| **19** | `return result;` | Retorno final |

---

# 🔷 2. Arestas (E)

## 📘 Método `conectarBD()` — Arestas

- **1 → 2** : Fluxo após declarar `conn`
- **2 → 3** : Entrada no try
- **3 → 4** : Continuação do try
- **4 → 5** : Define URL → tenta conectar
- **5 → 7** : Conexão OK → retorno
- **3 → 6** : Ocorreu exceção
- **6 → 7** : Após catch → retorno

---

## 📘 Variáveis globais — Arestas

- **7 → 8** : Após retornar do método conectarBD(), é declarado a variável String que define o nome como nulo
- **8 → 9**: Declaração da variável booleana result.

---

## 📘 Método `verificarUsuario()` — Arestas

- **10 → 11**: Entrada no método e declaração da variável sql.
- **11 → 12**: Chamada do método conectarBD().
- **12 → 13**: Montagem completa da instrução SQL.
- **13 → 14**: Entrada no bloco try do método verificarUsuario().
- **14 → 15**: Criação do objeto Statement.
- **15 → 16**: Execução da consulta SQL.
- **16 → 17**: Avaliação da condição if(rs.next()).

### Decisão no nó 17
- **17 (true) → 19** : Se rs.next() retornar verdadeiro:
```
    - result = true
    - nome = rs.getString("nome")
```
 E segue para o retorno.
Aresta 17 (false) → 19

- **17 (false) → 19**

### Exceção
- **14 → 18**: Desvio para o bloco catch.

- **18 → 19**: Após o catch, fluxo segue ao retorno.

### Encerramento
- **19 → fim**: Retorna o resultado do método verificarUsuario().

---

# 🔷 3. Complexidade Ciclomática
```
Fórmula:
    M = E − N + 2P
```
Onde:
- **E = 20**
- **N = 19**
- **P = 1**
```
Cálculo: M = 20 − 19 + 2 x 1
M = 3
```



✔ **Complexidade ciclomática = 3**

---

# 🔷 4. Caminhos Básicos

### 🔵 Caminho 1 — if TRUE
```
1;2;3;4;6;7;8;9;10;11;12;13;14;15;16;17(true);19
```


### 🔵 Caminho 2 — if FALSE
```
1;2;3;4;6;7;8;9;10;11;12;13;14;15;16;17(false);19
```


### 🔵 Caminho 3 — exceção
```
1;2;3;5;6;7;8;9;10;11;12;13;14;18;19
```
# 🔷 5. Caixa branca(estático)

![Teste de caixa branca](<grafo_de_fluxo/PLANO DE TESTE - CAIXA BRANCA (ESTÁTICO)_page-0001.jpg>)





