# 🏠 Sistema de Gestão Imobiliária da Família

## 📖 Descrição do Projeto

O Sistema de Gestão Imobiliária é uma aplicação Java desenvolvida para gerenciar o portfólio de imóveis de uma família, controlando locações, inquilinos e contratos de aluguel. O sistema oferece funcionalidades completas para administração imobiliária, desde o cadastro de propriedades até relatórios gerenciais avançados.

## 🎯 Objetivos

- Centralizar o controle de múltiplos imóveis da família
- Automatizar o gerenciamento de contratos de locação
- Fornecer relatórios para tomada de decisões
- Manter histórico completo de inquilinos e locações
- Alertar sobre vencimentos de contratos

## ⚡ Funcionalidades Principais

### 📝 Cadastros
- **Imóveis**: Registro completo com endereço, tipo, características físicas (quartos, banheiros, área), valor de aluguel e status
- **Clientes**: Dados pessoais completos incluindo CPF, contatos, profissão e estado civil
- **Contratos**: Controle de locações com datas, valores, vencimentos e observações

### 📊 Relatórios e Consultas
- **Imóveis Disponíveis**: Lista propriedades livres para locação
- **Contratos Ativos**: Visualização de todas as locações em vigor
- **Ranking de Clientes**: Identificação dos inquilinos com mais contratos
- **Alertas de Vencimento**: Contratos expirando nos próximos 30 dias

### 📋 Listagens Gerais
- Visualização completa de todos os imóveis cadastrados
- Consulta detalhada de todos os clientes registrados

## 🏗️ Arquitetura do Sistema

### Padrão de Projeto
O sistema utiliza o **padrão DAO (Data Access Object)** para separar a lógica de negócio do acesso aos dados, garantindo:
- Baixo acoplamento entre camadas
- Facilidade de manutenção
- Reutilização de código
- Abstração do banco de dados

### Estrutura de Camadas

```
📁 org.example.imobiliaria
├── 🔧 Infraestrutura
│   ├── ConnectionFactory.java    # Singleton para conexões MySQL
│   └── BaseDAO.java             # Classe base para todos os DAOs
├── 📋 Modelos de Domínio
│   ├── Imovel.java             # Entidade principal de imóveis
│   ├── Cliente.java            # Dados dos locatários
│   ├── Contrato.java           # Contratos de locação
│   ├── ClienteComContratos.java # DTO para relatórios
│   └── ContratoExpirando.java  # DTO para alertas
├── 🗄️ Acesso a Dados
│   ├── ImovelDAO.java          # CRUD e consultas de imóveis
│   ├── ClienteDAO.java         # CRUD e relatórios de clientes
│   └── ContratoDAO.java        # CRUD e consultas de contratos
└── 🎮 Interface
    └── Main.java               # Menu interativo no terminal
```

## 🗄️ Banco de Dados

### Tecnologia
- **SGBD**: MySQL 8.0+
- **Driver JDBC**: mysql-connector-java
- **Pool de Conexões**: Singleton pattern

### Modelo de Dados

#### Tabela `IMOVEL`
```sql
- id_imovel (BIGINT, PK, AUTO_INCREMENT)
- endereco (VARCHAR(255), NOT NULL)
- tipo (VARCHAR(50), NOT NULL) -- Casa, Apartamento, Sala Comercial
- quartos (INT, NOT NULL)
- banheiros (INT, NOT NULL)
- area (DECIMAL(10,2), NOT NULL) -- m²
- valor_aluguel (DECIMAL(10,2), NOT NULL)
- descricao (TEXT)
- status (VARCHAR(20), DEFAULT 'DISPONIVEL') -- DISPONIVEL, ALUGADO, MANUTENCAO
- data_cadastro (TIMESTAMP, DEFAULT CURRENT_TIMESTAMP)
```

#### Tabela `CLIENTE`
```sql
- id_cliente (BIGINT, PK, AUTO_INCREMENT)
- nome (VARCHAR(100), NOT NULL)
- cpf (VARCHAR(14), NOT NULL, UNIQUE)
- email (VARCHAR(100), NOT NULL)
- telefone (VARCHAR(20), NOT NULL)
- endereco (VARCHAR(255), NOT NULL)
- profissao (VARCHAR(100))
- estado_civil (VARCHAR(20))
- data_cadastro (TIMESTAMP, DEFAULT CURRENT_TIMESTAMP)
```

#### Tabela `CONTRATO`
```sql
- id_contrato (BIGINT, PK, AUTO_INCREMENT)
- id_cliente (BIGINT, FK → CLIENTE)
- id_imovel (BIGINT, FK → IMOVEL)
- valor_aluguel (DECIMAL(10,2), NOT NULL)
- data_inicio (DATE, NOT NULL)
- data_fim (DATE, NOT NULL)
- dia_vencimento (INT, NOT NULL) -- 1-31
- observacoes (TEXT)
- status (VARCHAR(20), DEFAULT 'ATIVO') -- ATIVO, FINALIZADO, RESCINDIDO
- data_cadastro (TIMESTAMP, DEFAULT CURRENT_TIMESTAMP)
```

## 🛠️ Tecnologias Utilizadas

### Backend
- **Java 17+** - Linguagem principal
- **JDBC** - Conectividade com banco de dados
- **MySQL Connector/J** - Driver MySQL

### Banco de Dados
- **MySQL 8.0+** - Sistema de gerenciamento
- **MySQL Workbench** - Interface de administração (recomendado)

### Ferramentas de Desenvolvimento
- **IDE**: IntelliJ IDEA, Eclipse ou VS Code
- **Build Tool**: Maven ou Gradle (opcional)
- **Controle de Versão**: Git

## 🚀 Como Executar o Sistema

### Pré-requisitos
1. **Java JDK 17 ou superior**
   ```bash
   java -version
   ```

2. **MySQL Server 8.0+**
   ```bash
   mysql --version
   ```

3. **MySQL Connector/J** (JAR file)
   - Download: https://dev.mysql.com/downloads/connector/j/

### Configuração do Ambiente

#### 1. Preparação do Banco de Dados
```sql
-- Execute o script fornecido no MySQL
mysql -u root -p < schema_imobiliaria.sql
```

#### 2. Configuração da Conexão
Edite o arquivo `ConnectionFactory.java`:
```java
// Ajuste conforme seu ambiente
String url = "jdbc:mysql://localhost:3306/imobiliaria?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
String usuario = "seu_usuario";
String senha = "sua_senha";
```

#### 3. Configuração do Classpath
Adicione o MySQL Connector ao classpath:
```bash
# Compilação
javac -cp ".:mysql-connector-java-x.x.x.jar" *.java

# Execução
java -cp ".:mysql-connector-java-x.x.x.jar" org.example.imobiliaria.Main
```

### Execução

#### Via Terminal
```bash
# Navegar para o diretório do projeto
cd caminho/para/projeto

# Compilar
javac -cp ".:lib/mysql-connector-java.jar" src/org/example/imobiliaria/*.java

# Executar
java -cp ".:lib/mysql-connector-java.jar:src" org.example.imobiliaria.Main
```

#### Via IDE
1. Importe o projeto na sua IDE favorita
2. Adicione o MySQL Connector às dependências
3. Execute a classe `Main.java`

## 🎮 Guia de Uso

### Menu Principal
```
=============================================================
                    MENU PRINCIPAL
=============================================================
1. 📝 Cadastrar Imóvel
2. 👤 Cadastrar Cliente  
3. 📋 Cadastrar Contrato de Aluguel
4. 🏠 Listar Imóveis Disponíveis
5. 📄 Listar Contratos Ativos
6. 📊 Clientes com Mais Contratos
7. ⏰ Contratos Expirando em 30 dias
8. 🏘️ Listar Todos os Imóveis
9. 👥 Listar Todos os Clientes
0. ❌ Sair
=============================================================
```

### Fluxo Típico de Uso

1. **Cadastrar Imóveis** - Registre suas propriedades
2. **Cadastrar Clientes** - Adicione dados dos interessados
3. **Criar Contratos** - Formalize as locações
4. **Acompanhar Status** - Use relatórios para gestão
5. **Monitorar Vencimentos** - Fique atento aos alertas

### Exemplos de Entrada de Dados

#### Cadastro de Imóvel
```
Endereço: Rua das Flores dos Santos, 123 - Centro, Joinville/SC
Tipo: Casa
Número de quartos: 3
Número de banheiros: 2  
Área (m²): 120.50
Valor do aluguel (R$): 1500.00
Descrição: Casa ampla com quintal e garagem
```

#### Cadastro de Cliente
```
Nome completo: João Silva Santos
CPF: 123.456.789-01
Email: joao.silva@email.com
Telefone: (47) 98765-4321
Endereço: Rua A, 100 - Bairro, Joinville/SC
Profissão: Engenheiro Civil
Estado civil: Casado
```

## 📊 Relatórios Disponíveis

### 1. Imóveis Disponíveis
- Lista propriedades livres para locação
- Ordenação por valor de aluguel
- Detalhes completos de cada imóvel

### 2. Contratos Ativos
- Todas as locações em vigor
- Dados do inquilino e propriedade
- Período de locação e vencimentos

### 3. Ranking de Clientes
- Clientes ordenados por número de contratos
- Útil para identificar inquilinos preferenciais
- Dados de contato para comunicação

### 4. Alertas de Vencimento
- Contratos expirando em até 30 dias
- Contagem regressiva de dias
- Dados completos para renovação

