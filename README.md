# 📊 Teste Técnico – Intuitive Care (ETL ANS)

Projeto desenvolvido em **Java com Maven** para realizar **extração, processamento e consolidação automática de dados públicos da ANS (Agência Nacional de Saúde Suplementar)**, conforme especificação do teste técnico.

O sistema implementa um **pipeline ETL completo e automatizado**, simulando um cenário real de engenharia de dados.

---

## 🧱 Tecnologias Utilizadas

- Java 17  
- Maven  
- OkHttp (requisições HTTP)  
- Java NIO (manipulação de arquivos)  
- ZIP API (extração de arquivos compactados)  
- OpenCSV (leitura CSV)  
- Apache POI (leitura Excel)

---

## 📌 Estrutura do Projeto

etl-ans/ </br>
├── src/main/java </br>
│ ├── br.com.ansetl </br>
│ │ ├── api </br>
│ │ │ └── AnsDownloader.java </br>
│ │ ├── extract </br>
│ │ │ └── ZipExtractor.java </br>
│ │ ├── reader </br>
│ │ │ ├── CsvReader.java </br>
│ │ │ ├── ExcelReader.java </br>
│ │ │ └── TxtReader.java v
│ │ ├── model </br>
│ │ │ └── Despesa.java </br>
│ │ ├── service </br>
│ │ │ └── ConsolidationService.java </br>
│ │ └── Main.java </br>
│ </br>
├── target/ </br>
│ ├── data/ </br>
│ │ ├── downloads/ </br>
│ │ └── extracted/ </br>
│ ├── output/ </br>
│ │ └── consolidado_despesas.csv </br>
│ </br>
└── pom.xml


---

## ⚙️ Funcionamento do Pipeline (ETL)

O projeto executa automaticamente todas as etapas abaixo:

---

### 1️⃣ Identificação dos Últimos 3 Trimestres Disponíveis

O sistema **não utiliza datas fixas (hardcoded)**.

Ele:

- Consulta dinamicamente o repositório da ANS  
- Identifica o **último ano disponível**  
- Seleciona automaticamente os **3 últimos trimestres existentes**

✅ Exemplo:

Se o último dado disponível for:

2025 → 4T


O sistema irá baixar automaticamente:

3T2025
2T2025
1T2025


---

### 2️⃣ Download Automático dos Arquivos

- Realiza download direto do portal oficial da ANS  
- Utiliza OkHttp  
- Armazena os arquivos ZIP em:

target/data/downloads


Fonte:

dadosabertos.ans.gov.br


---

### 3️⃣ Extração dos Arquivos ZIP

- Extrai automaticamente todos os arquivos compactados  
- Salva os dados extraídos em:

target/data/extracted


---

### 4️⃣ Leitura Multiformato dos Dados

O pipeline suporta leitura automática de:

- CSV  
- Excel (.xlsx)  
- TXT  

Cada arquivo é identificado e processado dinamicamente.

---

### 5️⃣ Consolidação dos Dados

Durante o processamento:

- Registros inválidos são ignorados  
- Apenas valores positivos são considerados  
- Os dados são unificados em memória  

Ao final é gerado o arquivo consolidado:

target/output/consolidado_despesas.csv


---

## 📄 Formato do Arquivo Final

CNPJ,RazaoSocial,Trimestre,Ano,Valor


---

## 📁 Uso da Pasta TARGET

A pasta `target` é utilizada por padrão no Maven.

### Vantagens:

- Não versiona arquivos gerados automaticamente  
- Mantém o projeto limpo  
- Permite reset rápido com:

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

#### Via IDE:

Execute a classe:

Main.java


#### Via terminal:

mvn exec:java


---

## 📊 Resultado Final

Após a execução completa do pipeline será gerado automaticamente:

target/output/consolidado_despesas.csv


Contendo os dados consolidados dos **3 últimos trimestres disponíveis na ANS**.

---

## 🧠 Decisões Técnicas (Trade-offs)

### ✔ Processamento em memória

O processamento ocorre em memória por:

- Volume controlado dos dados trimestrais  
- Simplicidade do código  
- Melhor performance para leitura sequencial  

---

### ✔ Pipeline desacoplado

Cada etapa foi separada em módulos:

- Download  
- Extração  
- Leitura  
- Consolidação  

Isso facilita:

- Manutenção  
- Testes  
- Evolução futura  

---

## 👨‍💻 Autor

Paulo Vilela  
Projeto desenvolvido para processo seletivo de estágio – Intuitive Care.
