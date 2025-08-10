
public class Cliente {
	
	// Atributos privados têm visibilidade apenas dentro desta classe.
	
	// Para a visibilidade dos atributos retornar, devem ser criados os métodos getter e setter para cada atributos.
	
	private String nome;
	private String sobrenome;
	private String dataDeNascimento;
	private String cpf;
	private String email;
	private String telefone;
	private SistemaInternoCliente sistemaInternoCliente;
	private SistemaInternoLivro sistemaInternoLivro;
	
	// Construtor que inicia a atribuição de todos os atributos.
	
	public Cliente(String nome, String sobrenome, String dataDeNascimento, String cpf, String email, 
			String telefone, SistemaInternoCliente sistemaInternoCliente, SistemaInternoLivro sistemaInternoLivro) {
		
		this.sistemaInternoLivro = sistemaInternoLivro;
		this.sistemaInternoCliente = sistemaInternoCliente;
		this.setNome(nome);
		this.setSobrenome(sobrenome);
		this.setDataDeNascimento(dataDeNascimento);
		this.setCpf(cpf);
		this.setEmail(email);
		this.setTelefone(telefone);
		this.validarCadastro(); // Verifica se todos os atributos estão atribuídos.
		
	}
	
	/* Composição de objetos : Na maior parte das funções, estão sendo chamados outros métodos das classes SistemaInternoCliente e
	 	SistemaInternoLivro, exteto os getters e nomeCompleto. */
	
	public void mostraLivrosDisponiveis() {
		
		this.sistemaInternoLivro.mostraLivrosDisponiveis();
	}
	
	public void alugaLivro(String titulo) {
		
		this.sistemaInternoLivro.alugaLivro(titulo);
	}
	
	public void infosLivroAlugado() {
		
		this.sistemaInternoLivro.infosLivroAlugado();
	}
	
	public void devolveLivro() {
		
		this.sistemaInternoLivro.devolveLivro();
	}

	public String getNome() {
		
		return this.nome;
	}

	public void setNome(String nome) {
		
		this.sistemaInternoCliente.verificarString(nome, nomeValidado -> this.nome = nomeValidado);
	}

	public String getSobrenome() {
		
		return this.sobrenome;
	}

	public void setSobrenome(String sobrenome) {
		
		this.sistemaInternoCliente.verificarString(sobrenome, sobrenomeValidado -> this.sobrenome = sobrenomeValidado);
	}
	
	public String nomeCompleto() {
		
		return this.getNome() + " " + this.getSobrenome();
	}

	public String getDataDeNascimento() {
		
		return this.dataDeNascimento;
		
	}

	public void setDataDeNascimento(String dataDeNascimento) {
		
		 this.sistemaInternoCliente.verificadarDataDeNascimento(dataDeNascimento, dataValidada -> this.dataDeNascimento = dataValidada);
	}

	public String getCpf() {
		
		return this.cpf;
	}

	public void setCpf(String cpf) {
		
		this.sistemaInternoCliente.verificarCpf(cpf, cpfValidado -> this.cpf = cpfValidado);
	}

	public String getEmail() {
		
		return this.email;
	}

	public void setEmail(String email) {
		
		this.sistemaInternoCliente.verificarEmail(email, emailValidado -> this.email = emailValidado);
	}
		
		
	public String getTelefone() {
		
		return this.telefone;
	}

	public void setTelefone(String telefone) {
		
		this.sistemaInternoCliente.verificarTelefone(telefone, telefoneValidado -> this.telefone = telefoneValidado);
	}
	
	public void validarCadastro() {
		
		this.sistemaInternoCliente.validarCadastroCliente(this.nome, this.sobrenome, this.dataDeNascimento, this.cpf, this.email, this.telefone, this.nomeCompleto());
	}
}
