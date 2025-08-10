
public class Main {

	public static void main(String[] args) {
		
		// Instanciando para uma composição de objetos.
		
		SistemaInternoLivro sistemaInternoLivro = new SistemaInternoLivro();

		SistemaInternoCliente sistemaInternoCliente = new SistemaInternoCliente();
		
		// Instaciando Livros para alugar.

		Livro harryPotterEAPedraFilosofal = new Livro("Harry Potter e a Pedra Filosofal", "J K Rowling", "Rocco",
				"Fantasia", 264, 1997, sistemaInternoLivro);

		Livro harryPotterEACameraSecreta = new Livro("Harry Potter e a Câmara Secreta", "J K Rowling", "Rocco",
				"Fantasia", 224, 1998, sistemaInternoLivro);

		Livro harryPotterEOPrisioneiroDeAzkaban = new Livro("Harry Potter e o Prisioneiro de Azkaban", "J K Rowling",
				"Rocco", "Fantasia", 288, 1999, sistemaInternoLivro);

		Livro eAssimQueAcaba = new Livro("É Assim Que Acaba", "Colleen Hoover", "Galera", "Romance", 368, 2016,
				sistemaInternoLivro);

		Livro eAssimQueComeca = new Livro("É Assim Que Começa", "Colleen Hoover", "Galera", "Romance", 336, 2022,
				sistemaInternoLivro);

		Livro todasAsSuasImperfeicoes = new Livro("Todas as Suas Imperfeições ", "Colleen Hoover", "Galera", "Romance",
				304, 2019, sistemaInternoLivro);

		// Instanciando um Cliente para alugar um Livro.
		
		Cliente clienteMaria = new Cliente("Maria", "Souza", "08/04/1994", "000.000.000-00", "m.s@email.com",
				"(11)90000-0000", sistemaInternoCliente, sistemaInternoLivro);

		// Mostra os livros disponíveis.
		
		clienteMaria.mostraLivrosDisponiveis();
		
        // Aluga um livro
		
		clienteMaria.alugaLivro("É Assim Que Acaba");

		// Mostra informações do livro alugado.
		
		clienteMaria.infosLivroAlugado();

		// Mostra os livros disponíveis.
		
		clienteMaria.mostraLivrosDisponiveis();
		
		// Tenta alugar outro Livro, mas não consegue porque ainda não devolveu o que tinha alugado.
		
		clienteMaria.alugaLivro("Todas as Suas Imperfeições");

		// Devolve o livro agugado. 
		
		clienteMaria.devolveLivro();

	}
}
