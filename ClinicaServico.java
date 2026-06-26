import java.util.*;

public class ClinicaServico {

    private Map<String, Paciente> mapaPacientes;
   
    private Map<String, Profissional> mapaProfissionais;

    private Set<String> cpfsCadastrados;
    

    private List<Consulta> listaConsultas;
    private List<Atendimento> listaAtendimentos;
    private List<Pagamento> listaPagamentos;
    private List<Pessoa> listaPessoasCadastradas;
    private List<Double> listaMultas;

    public ClinicaServico() {
        this.mapaPacientes = new HashMap<>();
        this.mapaProfissionais = new HashMap<>();
        this.cpfsCadastrados = new HashSet<>();
        this.listaConsultas = new ArrayList<>();
        this.listaAtendimentos = new ArrayList<>();
        this.listaPagamentos = new ArrayList<>();
        this.listaPessoasCadastradas = new ArrayList<>();
        this.listaMultas = new ArrayList<>();
    }

    public List<Consulta> getListaConsultas() { return listaConsultas; }
    public List<Atendimento> getListaAtendimentos() { return listaAtendimentos; }
    public List<Pagamento> getListaPagamentos() { return listaPagamentos; }
    public List<Double> getListaMultas() { return listaMultas; }

    public void cadastrarPaciente(Paciente p) {
        if (cpfsCadastrados.contains(p.getCpf())) throw new IllegalArgumentException("CPF já cadastrado!");
        cpfsCadastrados.add(p.getCpf());
        mapaPacientes.put(p.getCpf(), p);
        listaPessoasCadastradas.add(p);
    }

    public Paciente buscarPacientePorCpf(String cpf) {
        Paciente p = mapaPacientes.get(cpf);
        if (p == null) throw new PacienteNaoEncontradoException("Paciente com o CPF especificado não existe.");
        return p;
    }

    public void cadastrarProfissional(Profissional prof) {
        if (mapaProfissionais.containsKey(prof.getNome())) throw new IllegalArgumentException("Profissional já cadastrado!");
        mapaProfissionais.put(prof.getNome(), prof);
        listaPessoasCadastradas.add(prof);
    }

    public Profissional buscarProfissionalPorNome(String nome) {
        Profissional prof = mapaProfissionais.get(nome);
        if (prof == null) throw new ProfissionalNaoEncontradoException("Profissional não cadastrado.");
        return prof;
    }

    public void agendarConsulta(String cpf, String nomeProf, String data, String horario, String tipo) {
        Paciente pac = buscarPacientePorCpf(cpf);
        if (!pac.isAtivo()) throw new PacienteInativoException("Agendamento bloqueado para paciente inativo.");
        
        Profissional prof = buscarProfissionalPorNome(nomeProf);
        
        for (Consulta c : listaConsultas) {
            if (c.getNomeProfissional().equalsIgnoreCase(nomeProf) && c.getData().equals(data) && c.getHorario().equals(horario) && c.getStatus().equals("agendada")) {
                throw new HorarioIndisponivelException("Horário ocupado para este profissional!");
            }
        }
        
        Consulta nova = new Consulta(cpf, nomeProf, data, horario, tipo);
        listaConsultas.add(nova);
    }

    public void registrarAtendimento(int idx, String obs, String diag) {
        if (idx < 0 || idx >= listaConsultas.size()) throw new OperacaoInvalidaException("Consulta inexistente.");
        Consulta c = listaConsultas.get(idx);
        if (!c.getStatus().equals("agendada")) throw new OperacaoInvalidaException("Atendimento restrito a agendados.");
        
        Atendimento a = new Atendimento(idx);
        a.definirDiagnostico(diag);
        a.adicionarObservacao(obs);
        
        Profissional prof = buscarProfissionalPorNome(c.getNomeProfissional());
        prof.registrarEspecifico(a);
        
        listaAtendimentos.add(a);
        c.realizar();
    }

    public void gerarRelatorioUnificado() {
        System.out.println("\n--- RELATÓRIO UNIFICADO (Etapa 14) ---");
        for (Pessoa p : listaPessoasCadastradas) {
            
            if (p instanceof Paciente) {
                System.out.println("-> Categoria: Paciente");
            } else if (p instanceof Profissional) {
                System.out.println("-> Categoria: Profissional");
            }
        }
    }
}