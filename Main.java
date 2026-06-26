import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClinicaServico clinica = new ClinicaServico();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            try {
                System.out.println("\n=== CLINICA VIDAPLENA  ===");
                System.out.println("1. Cadastrar Paciente");
                System.out.println("2. Menu de Profissionais");
                System.out.println("3. Agendar Consulta");
                System.out.println("4. Relatório Unificado");
                System.out.println("0. Sair");
                System.out.print("Escolha: ");

                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.print("Nome: "); String nome = scanner.nextLine();
                        System.out.print("CPF: "); String cpf = scanner.nextLine();
                        
                        
                        clinica.cadastrarPaciente(new Paciente(nome, cpf, 0, "Não informado", null));
                        System.out.println("Paciente registrado com sucesso.");
                        break;
                        
                    case 2:
                        menuProfissionais(clinica, scanner);
                        break;
                        
                    case 3:
                        System.out.print("CPF Paciente: "); String cpfP = scanner.nextLine();
                        System.out.print("Nome Médico: "); String nomeM = scanner.nextLine();
                        System.out.print("Data (DD/MM/AAAA): "); String data = scanner.nextLine();
                        System.out.print("Hora (HH:MM): "); String hora = scanner.nextLine();
                        System.out.print("Tipo (inicial/retorno): "); String tipo = scanner.nextLine();
                        
                        clinica.agendarConsulta(cpfP, nomeM, data, hora, tipo);
                        System.out.println("Consulta agendada com sucesso!");
                        break;
                        
                    case 4:
                        clinica.gerarRelatorioUnificado();
                        break;
                        
                    case 0:
                        System.out.println("A encerrar sistema. Até breve!");
                        break;
                        
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERRO DE ENTRADA]: Digite apenas números inteiros no menu.");
            } catch (Exception e) {
                System.out.println("[ERRO CAPTURADO]: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void menuProfissionais(ClinicaServico clinica, Scanner scanner) {
        System.out.println("\n--- CADASTRO DE PROFISSIONAL ---");
        System.out.println("1. Cadastrar Fisioterapeuta");
        System.out.println("2. Cadastrar Psicólogo");
        System.out.print("Escolha: ");
        int op = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Nome: "); String nome = scanner.nextLine();
        System.out.print("CPF: "); String cpf = scanner.nextLine();
        System.out.print("Registro Profissional: "); String reg = scanner.nextLine();
        System.out.print("Valor Consulta: R$ "); double valor = Double.parseDouble(scanner.nextLine());

        if (op == 1) {
            System.out.print("Sessões Previstas: "); int sessoes = Integer.parseInt(scanner.nextLine());
            
            clinica.cadastrarProfissional(new Fisioterapeuta(nome, cpf, reg, valor, sessoes));
            System.out.println("Fisioterapeuta cadastrado com sucesso.");
            
        } else if (op == 2) {
            System.out.print("Abordagem Terapêutica: "); String abor = scanner.nextLine();
            
            clinica.cadastrarProfissional(new Psicologo(nome, cpf, reg, valor, abor));
            System.out.println("Psicólogo cadastrado com sucesso.");
            
        } else {
            System.out.println("Opção inválida no cadastro de profissionais.");
        }
    }
}