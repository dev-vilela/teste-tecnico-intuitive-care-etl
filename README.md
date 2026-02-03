# 📊 Teste Técnico – Intuitive Care (ETL ANS)

Projeto desenvolvido em **Java com Maven** para realizar **extração, validação, enriquecimento, agregação e consolidação automática de dados públicos da ANS (Agência Nacional de Saúde Suplementar)**, conforme especificação do teste técnico.

O sistema implementa um **pipeline ETL completo e automatizado**, simulando um fluxo real de engenharia de dados.

---

## 🧱 Tecnologias Utilizadas

- Java 17  
- Maven  
- OkHttp (requisições HTTP)  
- Java NIO (manipulação de arquivos)  
- ZIP API (extração de arquivos compactados)  
- OpenCSV (leitura CSV)  
- Apache POI (leitura Excel)  
- Stream API (processamento e agregações)

---

## 📌 Estrutura do Projeto

etl-ans/ </br>
├── src/main/java </br>
│ ├── br.com.ansetl </br>
│ │ ├── api </br>
│ │ │ └── AnsDownloader.java  </br>
│ │ ├── extract </br>
│ │ │ └── ZipExtractor.java </br>
│ │ ├── enrich </br>
│ │ │ └── OperatorEnricher.java </br>
│ │ ├── validation </br>
│ │ │ └── DataValidator.java </br>
│ │ ├── aggregate </br>
│ │ │ └── AggregationService.java </br>
│ │ ├── reader </br>
│ │ │ ├── CsvReader.java </br>
│ │ │ ├── ExcelReader.java </br>
│ │ │ └── TxtReader.java </br>
│ │ ├── model </br>
│ │ │ ├── Despesa.java </br>
│ │ │ ├── Operadora.java </br>
│ │ │ └── AggregatedDespesa.java </br>
│ │ ├── service </br>
│ │ │ └── ConsolidationService.java </br>
│ │ └── Main.java </br>
│ </br>
├── target </br>
│ ├── data </br>
│ │ ├── downloads </br>
│ │ └── extracted </br>
│ └── output </br>
│ ├── consolidado_despesas.csv</br>
│ └── despesas_agregadas.csv </br>
│  ├──  operadoras.csv </br>
└── pom.xml

---

## ⚙️ Funcionamento do Pipeline (ETL)

O projeto executa automaticamente todas as etapas abaixo:

---

### 1️⃣ Identificação dos Últimos 3 Trimestres Disponíveis

O sistema não utiliza datas fixas (hardcoded).

Ele:

- Consulta dinamicamente o repositório da ANS  
- Identifica o último período disponível  
- Seleciona automaticamente os **3 últimos trimestres existentes**

---

### 2️⃣ Download Automático dos Arquivos

- Download direto do portal oficial da ANS  
- Utiliza OkHttp  
- Arquivos ZIP armazenados em:

target/data/downloads


Fonte:

dadosabertos.ans.gov.br


---

### 3️⃣ Extração dos Arquivos ZIP

- Extração automática dos arquivos compactados  
- Dados salvos em:

target/data/extracted


---

### 4️⃣ Leitura Multiformato

O pipeline suporta leitura automática de:

- CSV  
- Excel (.xlsx)  
- TXT  

Os arquivos são identificados dinamicamente.

---

### 5️⃣ Consolidação dos Dados

Durante a consolidação:

- Os três últimos trimestres são combinados  
- Os dados são unificados em memória  
- É gerado o arquivo consolidado:

target/output/consolidado_despesas.csv


Formato:

CNPJ,RazaoSocial,Trimestre,Ano,Valor


---

### 6️⃣ Validação de Dados

O sistema aplica validações automáticas:

#### ✔ CNPJ

- Remove máscara  
- Valida tamanho  
- Calcula dígitos verificadores  

#### ✔ Razão Social

- Não permite valores nulos ou vazios  

#### ✔ Valores

- Apenas valores positivos são aceitos  

Registros inválidos são automaticamente descartados do pipeline.

---

### 7️⃣ Enriquecimento de Dados (Join)

O projeto realiza enriquecimento dos dados utilizando o cadastro oficial das operadoras da ANS.

Processo:

- Carregamento do arquivo de operadoras  
- Join via CNPJ  
- Inclusão dos campos:

- Registro ANS  
- Modalidade  
- UF  

Registros sem correspondência no cadastro permanecem no dataset, porém sem enriquecimento.

---

### 8️⃣ Agregação e Análise Estatística

Os dados são agrupados por:

- Razão Social  
- UF  

Para cada grupo são calculados:

- Total de despesas  
- Média de despesas  
- Desvio padrão  

Os resultados são:

- Ordenados por valor total (decrescente)  
- Exportados para:

target/output/despesas_agregadas.csv


---
## 📁 Gerenciamento de Paths e Portabilidade

Todos os caminhos de arquivos e diretórios foram centralizados em uma classe imutável de configuração (PathConfig), evitando uso de caminhos hardcoded no código.

Benefícios:

- Portabilidade entre diferentes ambientes
- Facilidade de manutenção
- Padronização da estrutura do projeto
- Compatibilidade com pipelines CI/CD
---

## 📁 Uso da Pasta TARGET

A pasta `target` segue o padrão Maven.

Vantagens:

- Evita versionamento de arquivos gerados  
- Mantém o repositório limpo  
- Permite reset completo com:

mvn clean


---

## ▶️ Como Executar o Projeto

### Pré-requisitos

- Java 17  
- Maven  

---

### 1️⃣ Clonar o repositório

git clone SEU_LINK_AQUI


---

### 2️⃣ Entrar na pasta do projeto

cd etl-ans


---

### 3️⃣ Compilar o projeto

mvn clean install


---

### 4️⃣ Executar

#### Via IDE

Execute:

Main.java


#### Via terminal

mvn exec:java


---

## 📊 Resultado Final

Após a execução completa do pipeline são gerados automaticamente:

target/output/consolidado_despesas.csv
target/output/despesas_agregadas.csv


Contendo:

- Dados consolidados dos últimos trimestres  
- Dados enriquecidos com cadastro ANS  
- Métricas estatísticas agregadas  

---

## 🧠 Decisões Técnicas (Trade-offs)

### ✔ Processamento em memória

Utilizado devido a:

- Volume controlado dos dados trimestrais  
- Simplicidade arquitetural  
- Alta performance em leitura sequencial  

---

### ✔ Pipeline modularizado

Cada etapa foi separada em módulos independentes:

- Download  
- Extração  
- Consolidação  
- Validação  
- Enriquecimento  
- Agregação  

Isso facilita:

- Manutenção  
- Testes  
- Evolução futura  

---

## 👨‍💻 Autor

Paulo Vilela  
Projeto desenvolvido para processo seletivo de estágio – Intuitive Care.
