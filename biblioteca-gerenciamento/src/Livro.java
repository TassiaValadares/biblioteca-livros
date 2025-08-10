
public class Livro {
	
	//Atributos privados têm visibilidade apenas dentro desta classe.
		
	// Para a visibilidade dos atributos retornar, devem ser criados os métodos getter e setter para cada atributos.
	
	private String titulo;
	private String autor;
	private String genero;
	private String editora;
	private int numeroDePaginas;
	private int anoDeLancamento;
	private SistemaInternoLivro sistemaInternoLivro;
	
	// Construtor que inicia a atribuição de todos os atributos.
	
	public Livro(String titulo, String autor, String genero, String editora, int numeroDePaginas, int anoDeLancamento, 
			SistemaInternoLivro sistemaInternoLivro) {
		
		this.sistemaInternoLivro = sistemaInternoLivro;
		this.setTitulo(titulo);
		this.setAutor(autor);
		this.setGenero(genero);
		this.setEditora(editora);
		this.setNumeroDePaginas(numeroDePaginas);
		this.setAnoDeLancamento(anoDeLancamento);
		this.validarCadastro();
	}
	
	/* Composição de objetos : Na maior parte das funções, estão sendo chamados outros métodos da classe SistemaInternoLivro,
	   exceto os getters, setNumeroDePaginas e setAnoDeLancamento */

	public String getTitulo() {
		
		return this.titulo;
	}

	public void setTitulo(String titulo) {
		
		this.sistemaInternoLivro.verificarString(titulo, tituloValidado -> this.titulo = tituloValidado);
	}

	public String getAutor() {
		
		return this.autor;
	}

	public void setAutor(String autor) {
		
		this.sistemaInternoLivro.verificarString(autor, autorValidado-> this.autor = autorValidado);
	}

	public String getGenero() {
		
		return this.genero;
	}

	public void setGenero(String genero) {
		
		this.sistemaInternoLivro.verificarString(genero, generoValidado -> this.genero = generoValidado);
	}
		
	public String getEditora() {
		
		return this.editora;
	}

	public void setEditora(String editora) {
		
		this.sistemaInternoLivro.verificarString(editora, editoraValidada -> this.editora = editoraValidada);
	}

	public int getNumeroDePaginas() {
		
		return this.numeroDePaginas;
	}

	public void setNumeroDePaginas(int numeroDePaginas) {
		
		this.numeroDePaginas = numeroDePaginas;
	}

	public int getAnoDeLancamento() {
		
		return this.anoDeLancamento;
	}

	public void setAnoDeLancamento(int anoDeLancamento) {
		
		this.anoDeLancamento = anoDeLancamento;
	}
	
	public void validarCadastro() {

		this.sistemaInternoLivro.validarCadastroLivro(this.titulo, this.autor, this.genero, this.editora,
				this.numeroDePaginas, this.anoDeLancamento, this.getTitulo(), this);
	}
}
