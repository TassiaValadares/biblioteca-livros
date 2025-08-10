import java.util.ArrayList;

import java.util.function.Consumer;

public class SistemaInternoLivro {

	private Livro livroAlugado;

	ArrayList<Livro> livros = new ArrayList<Livro>();

	public void adicionarLivro(Livro livro) {

		livros.add(livro); // Adiciona um objeto Livro ao arrayList livros.
	}

	public void mostraLivrosDisponiveis() {

		System.out.println("Livros Disponíveis:");

		for (Livro livro : livros) { // Percorre todos os índices no  ArrayList livros.

			System.out.println(livro.getTitulo()); // Mostra todos os títulos disponíveis no arrayList livros.
		}
	}

	public void removeLivro(Livro livro) {

		livros.remove(livro); // Remove um objeto livro do ArrayList.
	}

	public void alugaLivro(String titulo) {

		if (livroAlugado != null) { // Se livroAlugado for diferente de null, então

				System.out.println("O livro " + livroAlugado.getTitulo() + " ainda não foi devolvido. "
						+ "Por gentileza, realize a devolução para alugar outro novamente.");

		} else { // Se não , então
			
			boolean livroEncontrado = false; // Variável do tipo boolean atribuído false;

			for (Livro livro : livros) { // Percorre todos os índices no  ArrayList livros.

					if (livro.getTitulo().equals(titulo)) { /* Se algum livro atribuído no arrayList livro tiver um getTitulo()
					 que retorna a mesma String do parâmetro, então  */
	
						livroAlugado = livro; // livro atribui livroAlugado.
	
						this.removeLivro(livro); // remove o livro do ArrayList livros.
	
						System.out.println("Livro alugado com sucesso!"); 
						
						livroEncontrado = true; // livroEncontrado agora é true.
	
						break; // Termina o laço de repetição.
					
					} 
				}
				
				if (!livroEncontrado) {// Se livroEncontrado for false, então
					
						System.out.println("Livro não disponível.");
				}
			}
		}

	public void infosLivroAlugado() {
		
		// Mostra todas as informações do livro alugado.

		System.out.println("Livro alugado: " + livroAlugado.getTitulo());
		
		System.out.println("Autor(a): " + livroAlugado.getAutor());
		
		System.out.println("Número de Páginas: " + livroAlugado.getNumeroDePaginas());
		
		System.out.println("Gênero: " + livroAlugado.getGenero());
		
		System.out.println("Editora: " + livroAlugado.getEditora());
		
		System.out.println("Ano de Lançamento: " + livroAlugado.getAnoDeLancamento());
	}

	public void devolveLivro() {

		livros.add(livroAlugado); // Adiciona o livro alugado no arrayList livros.

		livroAlugado = null; // Sem nenhum valor.

		System.out.println("Lvro devolvido com sucesso!");

	}

	public void verificarString(String texto, Consumer<String> atributo) { 

		if (texto.matches(".*[^\\p{L} ].*")) { /* Se a String tiver caracteres além de letras com acentos ou sem, e espaços 
		entre as palavras, então */

			System.out.println("Em alguns campos, somente letras são permitidas.");

		} else { // Se não, o texto será atribuido na variável String.

			atributo.accept(texto);
		}
	}

	public void validarCadastroLivro(String titulo, String autor, String genero, String editora, int numeroDePaginas,
			int anoDeLancamento, String tituloLivro, Livro livro) {
		
		// Se todos ou algum parâmetro for atribuído null ou zero, então

		if (titulo == null || autor == null || genero == null || editora == null || numeroDePaginas == 0 || anoDeLancamento == 0) {

				System.out.println("Cadastro do Livro Inválido.");

		} else { // Se não, então

				this.adicionarLivro(livro); // Adiciona o livro ao arrayList livros.
				
				System.out.println("Livro " + tituloLivro + ", cadastrado com sucesso.");	
		}
	}
}
	