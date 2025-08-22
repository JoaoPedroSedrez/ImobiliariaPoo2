package org.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static ImovelDAO imovelDAO = new ImovelDAO();
    private static ClienteDAO clienteDAO = new ClienteDAO();
    private static ContratoDAO contratoDAO = new ContratoDAO();

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTÃO IMOBILIÁRIA DA FAMÍLIA ===\n");

        boolean continuar = true;
        while (continuar) {
            exibirMenu();
            int opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarImovel();
                case 2 -> cadastrarCliente();
                case 3 -> cadastrarContrato();
                case 4 -> listarImoveisDisponiveis();
                case 5 -> listarContratosAtivos();
                case 6 -> relatorioClientesMaisContratos();
                case 7 -> relatorioContratosExpirando();
                case 8 -> listarTodosImoveis();
                case 9 -> listarTodosClientes();
                case 0 -> {
                    System.out.println("Encerrando o sistema...");
                    continuar = false;
                }
                default -> System.out.println("Opção inválida! Tente novamente.");
            }

            if (continuar) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("              MENU PRINCIPAL");
        System.out.println("=".repeat(60));
        System.out.println("1. 📝 Cadastrar Imóvel");
        System.out.println("2. 👤 Cadastrar Cliente");
        System.out.println("3. 📋 Cadastrar Contrato de Aluguel");
        System.out.println("4. 🏠 Listar Imóveis Disponíveis");
        System.out.println("5. 📄 Listar Contratos Ativos");
        System.out.println("6. 📊 Clientes com Mais Contratos");
        System.out.println("7. ⏰ Contratos Expirando em 30 dias");
        System.out.println("8. 🏘️  Listar Todos os Imóveis");
        System.out.println("9. 👥 Listar Todos os Clientes");
        System.out.println("0. ❌ Sair");
        System.out.println("=".repeat(60));
    }

    private static void cadastrarImovel() {
        System.out.println("\n=== CADASTRO DE IMÓVEL ===");

        String endereco = lerString("Endereço: ");
        String tipo = lerString("Tipo (Casa/Apartamento/Sala Comercial): ");
        int quartos = lerInteiro("Número de quartos: ");
        int banheiros = lerInteiro("Número de banheiros: ");
        BigDecimal area = lerBigDecimal("Área (m²): ");
        BigDecimal valorAluguel = lerBigDecimal("Valor do aluguel (R$): ");
        String descricao = lerString("Descrição: ");

        Imovel imovel = new Imovel();
        imovel.setEndereco(endereco);
        imovel.setTipo(tipo);
        imovel.setQuartos(quartos);
        imovel.setBanheiros(banheiros);
        imovel.setArea(area);
        imovel.setValorAluguel(valorAluguel);
        imovel.setDescricao(descricao);
        imovel.setStatus("DISPONIVEL");

        if (imovelDAO.cadastrar(imovel)) {
            System.out.println("✅ Imóvel cadastrado com sucesso! ID: " + imovel.getId());
        } else {
            System.out.println("❌ Erro ao cadastrar imóvel!");
        }
    }

    private static void cadastrarCliente() {
        System.out.println("\n=== CADASTRO DE CLIENTE ===");

        String nome = lerString("Nome completo: ");
        String cpf = lerString("CPF: ");
        String email = lerString("Email: ");
        String telefone = lerString("Telefone: ");
        String endereco = lerString("Endereço: ");
        String profissao = lerString("Profissão: ");
        String estadoCivil = lerString("Estado civil: ");

        // Verificar se CPF já existe
        if (clienteDAO.obterPorCpf(cpf) != null) {
            System.out.println("❌ Já existe um cliente cadastrado com este CPF!");
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);
        cliente.setEndereco(endereco);
        cliente.setProfissao(profissao);
        cliente.setEstadoCivil(estadoCivil);

        if (clienteDAO.cadastrar(cliente)) {
            System.out.println("✅ Cliente cadastrado com sucesso! ID: " + cliente.getId());
        } else {
            System.out.println("❌ Erro ao cadastrar cliente!");
        }
    }

    private static void cadastrarContrato() {
        System.out.println("\n=== CADASTRO DE CONTRATO DE ALUGUEL ===");

        // Listar clientes disponíveis
        List<Cliente> clientes = clienteDAO.obterTodos();
        if (clientes.isEmpty()) {
            System.out.println("❌ Nenhum cliente cadastrado!");
            return;
        }

        System.out.println("\nClientes disponíveis:");
        for (Cliente c : clientes) {
            System.out.printf("%d - %s (CPF: %s)\n", c.getId(), c.getNome(), c.getCpf());
        }

        Long idCliente = lerLong("ID do Cliente: ");
        Cliente cliente = clienteDAO.obterPorId(idCliente);
        if (cliente == null) {
            System.out.println("❌ Cliente não encontrado!");
            return;
        }

        // Listar imóveis disponíveis
        List<Imovel> imoveis = imovelDAO.obterDisponiveis();
        if (imoveis.isEmpty()) {
            System.out.println("❌ Nenhum imóvel disponível para aluguel!");
            return;
        }

        System.out.println("\nImóveis disponíveis:");
        for (Imovel i : imoveis) {
            System.out.printf("%d - %s (%s) - R$ %.2f\n",
                    i.getId(), i.getEndereco(), i.getTipo(), i.getValorAluguel());
        }

        Long idImovel = lerLong("ID do Imóvel: ");
        Imovel imovel = imovelDAO.obterPorId(idImovel);
        if (imovel == null || !imovel.getStatus().equals("DISPONIVEL")) {
            System.out.println("❌ Imóvel não encontrado ou não disponível!");
            return;
        }

        BigDecimal valorAluguel = lerBigDecimal("Valor do aluguel (R$): ");
        LocalDate dataInicio = lerData("Data de início (dd/MM/yyyy): ");
        LocalDate dataFim = lerData("Data de fim (dd/MM/yyyy): ");
        int diaVencimento = lerInteiro("Dia do vencimento (1-31): ");
        String observacoes = lerString("Observações (opcional): ");

        Contrato contrato = new Contrato();
        contrato.setIdCliente(idCliente);
        contrato.setIdImovel(idImovel);
        contrato.setValorAluguel(valorAluguel);
        contrato.setDataInicio(dataInicio);
        contrato.setDataFim(dataFim);
        contrato.setDiaVencimento(diaVencimento);
        contrato.setObservacoes(observacoes);
        contrato.setStatus("ATIVO");

        if (contratoDAO.cadastrar(contrato)) {
            System.out.println("✅ Contrato cadastrado com sucesso! ID: " + contrato.getId());
            // Atualizar status do imóvel
            imovelDAO.atualizarStatus(idImovel, "ALUGADO");
        } else {
            System.out.println("❌ Erro ao cadastrar contrato!");
        }
    }

    private static void listarImoveisDisponiveis() {
        System.out.println("\n=== IMÓVEIS DISPONÍVEIS PARA ALUGUEL ===");

        List<Imovel> imoveis = imovelDAO.obterDisponiveis();

        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel disponível encontrado.");
            return;
        }

        System.out.printf("Total de imóveis disponíveis: %d\n\n", imoveis.size());

        for (Imovel imovel : imoveis) {
            System.out.println("━".repeat(50));
            System.out.printf("ID: %d\n", imovel.getId());
            System.out.printf("📍 Endereço: %s\n", imovel.getEndereco());
            System.out.printf("🏠 Tipo: %s\n", imovel.getTipo());
            System.out.printf("🛏️  Quartos: %d | 🚿 Banheiros: %d\n",
                    imovel.getQuartos(), imovel.getBanheiros());
            System.out.printf("📐 Área: %.2f m²\n", imovel.getArea());
            System.out.printf("💰 Valor: R$ %.2f\n", imovel.getValorAluguel());
            System.out.printf("📝 Descrição: %s\n", imovel.getDescricao());
        }
        System.out.println("━".repeat(50));
    }

    private static void listarContratosAtivos() {
        System.out.println("\n=== CONTRATOS ATIVOS ===");

        List<Contrato> contratos = contratoDAO.obterAtivos();

        if (contratos.isEmpty()) {
            System.out.println("Nenhum contrato ativo encontrado.");
            return;
        }

        System.out.printf("Total de contratos ativos: %d\n\n", contratos.size());

        for (Contrato contrato : contratos) {
            Cliente cliente = clienteDAO.obterPorId(contrato.getIdCliente());
            Imovel imovel = imovelDAO.obterPorId(contrato.getIdImovel());

            System.out.println("━".repeat(60));
            System.out.printf("ID do Contrato: %d\n", contrato.getId());
            System.out.printf("👤 Cliente: %s (ID: %d)\n",
                    cliente.getNome(), cliente.getId());
            System.out.printf("📍 Imóvel: %s\n", imovel.getEndereco());
            System.out.printf("💰 Valor: R$ %.2f\n", contrato.getValorAluguel());
            System.out.printf("📅 Período: %s a %s\n",
                    contrato.getDataInicio().format(dateFormatter),
                    contrato.getDataFim().format(dateFormatter));
            System.out.printf("📆 Vencimento: Dia %d de cada mês\n", contrato.getDiaVencimento());
            if (contrato.getObservacoes() != null && !contrato.getObservacoes().isEmpty()) {
                System.out.printf("📝 Observações: %s\n", contrato.getObservacoes());
            }
        }
        System.out.println("━".repeat(60));
    }

    private static void relatorioClientesMaisContratos() {
        System.out.println("\n=== RELATÓRIO: CLIENTES COM MAIS CONTRATOS ===");

        List<ClienteComContratos> clientes = clienteDAO.obterClientesComMaisContratos();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente com contratos encontrado.");
            return;
        }

        System.out.printf("Total de clientes com contratos: %d\n\n", clientes.size());

        for (ClienteComContratos cliente : clientes) {
            System.out.println("━".repeat(50));
            System.out.printf("👤 Cliente: %s (ID: %d)\n",
                    cliente.getNomeCliente(), cliente.getIdCliente());
            System.out.printf("📧 Email: %s\n", cliente.getEmailCliente());
            System.out.printf("📞 Telefone: %s\n", cliente.getTelefoneCliente());
            System.out.printf("📋 Total de contratos: %d\n", cliente.getTotalContratos());
        }
        System.out.println("━".repeat(50));
    }

    private static void relatorioContratosExpirando() {
        System.out.println("\n=== RELATÓRIO: CONTRATOS EXPIRANDO EM 30 DIAS ===");

        List<ContratoExpirando> contratos = contratoDAO.obterContratosExpirandoEm30Dias();

        if (contratos.isEmpty()) {
            System.out.println("Nenhum contrato expirando nos próximos 30 dias.");
            return;
        }

        System.out.printf("⚠️  Total de contratos expirando: %d\n\n", contratos.size());

        for (ContratoExpirando contrato : contratos) {
            System.out.println("━".repeat(60));
            System.out.printf("🚨 Contrato ID: %d\n", contrato.getIdContrato());
            System.out.printf("👤 Cliente: %s\n", contrato.getNomeCliente());
            System.out.printf("📞 Telefone: %s\n", contrato.getTelefoneCliente());
            System.out.printf("📍 Imóvel: %s\n", contrato.getEnderecoImovel());
            System.out.printf("💰 Valor: R$ %.2f\n", contrato.getValorAluguel());
            System.out.printf("📅 Data de fim: %s\n",
                    contrato.getDataFim().format(dateFormatter));

            if (contrato.getDiasParaVencimento() == 0) {
                System.out.printf("⏰ Status: VENCE HOJE!\n");
            } else {
                System.out.printf("⏰ Dias para vencimento: %d\n", contrato.getDiasParaVencimento());
            }
        }
        System.out.println("━".repeat(60));
    }

    private static void listarTodosImoveis() {
        System.out.println("\n=== TODOS OS IMÓVEIS CADASTRADOS ===");

        List<Imovel> imoveis = imovelDAO.obterTodos();

        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado.");
            return;
        }

        System.out.printf("Total de imóveis: %d\n\n", imoveis.size());

        for (Imovel imovel : imoveis) {
            System.out.println("━".repeat(50));
            System.out.printf("ID: %d\n", imovel.getId());
            System.out.printf("📍 Endereço: %s\n", imovel.getEndereco());
            System.out.printf("🏠 Tipo: %s\n", imovel.getTipo());
            System.out.printf("🛏️  Quartos: %d | 🚿 Banheiros: %d\n",
                    imovel.getQuartos(), imovel.getBanheiros());
            System.out.printf("📐 Área: %.2f m²\n", imovel.getArea());
            System.out.printf("💰 Valor: R$ %.2f\n", imovel.getValorAluguel());

            String statusEmoji = switch (imovel.getStatus()) {
                case "DISPONIVEL" -> "🟢";
                case "ALUGADO" -> "🔴";
                case "MANUTENCAO" -> "🟡";
                default -> "⚪";
            };
            System.out.printf("%s Status: %s\n", statusEmoji, imovel.getStatus());
            System.out.printf("📝 Descrição: %s\n", imovel.getDescricao());
        }
        System.out.println("━".repeat(50));
    }

    private static void listarTodosClientes() {
        System.out.println("\n=== TODOS OS CLIENTES CADASTRADOS ===");

        List<Cliente> clientes = clienteDAO.obterTodos();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.printf("Total de clientes: %d\n\n", clientes.size());

        for (Cliente cliente : clientes) {
            System.out.println("━".repeat(50));
            System.out.printf("ID: %d\n", cliente.getId());
            System.out.printf("👤 Nome: %s\n", cliente.getNome());
            System.out.printf("🆔 CPF: %s\n", cliente.getCpf());
            System.out.printf("📧 Email: %s\n", cliente.getEmail());
            System.out.printf("📞 Telefone: %s\n", cliente.getTelefone());
            System.out.printf("📍 Endereço: %s\n", cliente.getEndereco());
            System.out.printf("💼 Profissão: %s\n", cliente.getProfissao());
            System.out.printf("💑 Estado civil: %s\n", cliente.getEstadoCivil());
        }
        System.out.println("━".repeat(50));
    }

    // Métodos auxiliares para leitura de dados
    private static String lerString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int lerInteiro(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, digite um número inteiro válido.");
            }
        }
    }

    private static long lerLong(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, digite um número válido.");
            }
        }
    }

    private static BigDecimal lerBigDecimal(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim().replace(",", ".");
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Por favor, digite um valor numérico válido (ex: 1500.00).");
            }
        }
    }

    private static LocalDate lerData(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return LocalDate.parse(input, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Por favor, digite uma data válida no formato dd/MM/yyyy.");
            }
        }
    }
}