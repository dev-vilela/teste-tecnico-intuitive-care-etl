# Teste Técnico – Intuitive Care (ETL ANS)

Projeto desenvolvido em Java com Maven para realizar a extração, processamento e consolidação de dados públicos da ANS (Agência Nacional de Saúde Suplementar), conforme especificação do teste técnico para estágio.

O objetivo principal é construir um pipeline automatizado de dados (ETL), simulando um cenário real de processamento de informações financeiras.

---

## 🧱 Tecnologias Utilizadas

- Java 17
- Maven
- OkHttp (requisições HTTP)
- Java NIO (manipulação de arquivos)
- ZIP API (extração de arquivos compactados)

---

## 📌 Estrutura do Projeto

etl-ans/ </br>
├── src/main/java </br>
│ ├── br.com.ansetl </br>
│ │ ├── api </br>
│ │ │ └── AnsDownloader.java </br>
│ │ ├── extract </br>
│ │ │ └── ZipExtractor.java </br>
│ │ ├── model </br>
│ │ │ └── Despesa.java </br>
│ │ ├── service </br>
│ │ │ └── ConsolidationService.java </br>
│ │ └── Main.java </br>
│ </br>
├── target/ </br>
│ ├── output/ </br>
│ │ └── consolidado_despesas.csv </br>
│</br>
└── pom.xml


---

## ⚙️ Funcionamento do Pipeline (ETL)

O projeto executa as seguintes etapas automaticamente:

### 1️⃣ Download dos dados da ANS

- Realiza download do arquivo ZIP de demonstrações contábeis
- Fonte: dadosabertos.ans.gov.br
- Tecnologia: OkHttp

---

### 2️⃣ Extração dos arquivos ZIP

- Extrai automaticamente os arquivos compactados
- Armazena os arquivos extraídos localmente

---

### 3️⃣ Consolidação de dados

- Processa registros de despesas
- Aplica validação básica (valores positivos)
- Gera arquivo consolidado:

### target/output/consolidado_despesas.csv
- Formato do CSV:

CNPJ,RazaoSocial,Trimestre,Ano,Valor


---

## 📁 Sobre o uso da pasta TARGET

Foi utilizada a pasta `target/output` por ser a pasta padrão de build do Maven.

### Vantagens:

- Evita versionar arquivos gerados automaticamente
- Segue boas práticas Maven
- Facilita limpeza do projeto com:

mvn clean


---

## ▶️ Como Executar o Projeto

### Pré-requisitos:

- Java 17 instalado
- Maven instalado

---

### Passo 1 — Clonar o projeto



git clone <url-do-repositorio>


---

### Passo 2 — Acessar a pasta



cd etl-ans


---

### Passo 3 — Compilar



mvn clean install


---

### Passo 4 — Executar

Via IDE:



Executar classe Main.java


Ou via terminal:



mvn exec:java


---

## 📊 Resultado Gerado

Após a execução, será criado automaticamente:



target/output/consolidado_despesas.csv


---

## 🧠 Decisões Técnicas (Trade-offs)

### Processamento em memória

Foi escolhido processar os dados em memória devido ao volume controlado dos arquivos trimestrais, o que simplifica o código e melhora a legibilidade.

### Validação de dados

Atualmente são considerados válidos apenas registros com:

- Valor maior que zero

Registros inválidos são ignorados para evitar contaminação dos dados consolidados.

---

## 🚀 Próximas Etapas (Parte 2 do Teste)

Planejado para próxima fase:

- Validação avançada de CNPJ
- Enriquecimento com dados cadastrais das operadoras
- Agregação por UF e operadora
- Geração do arquivo despesas_agregadas.csv

---

## 👨‍💻 Autor

Paulo Vilela  
Projeto desenvolvido para processo seletivo de estágio – Intuitive Care.