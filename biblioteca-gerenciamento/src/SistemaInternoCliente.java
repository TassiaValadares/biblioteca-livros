import java.time.LocalDate;

import java.time.format.DateTimeFormatter;

import java.util.function.Consumer;

public class SistemaInternoCliente {

	// A interface consumer<T> recebe um argumento e executa uma ação, não retornando nada.
	// A expressão lambda define a ação, atribuindo o valor validado ao atributo do cliente.

	public void verificarEmail(String email, Consumer<String> atributo) {

		String[] dominios = { "@gmail.com", "@hotmail.com", "@outlook.com", "@outlook.com.br", "@yahoo.com",
				"@yahoo.com.br", "@icloud.com", "@bol.com.br", "@oul.com.br", "@terra.com.br", "@ig.com.br",
				"@email.com" }; // Array com todos os domínios mais usados, exceto @email.

		boolean verificador = false; // Verificador é false.

		for (String dominio : dominios) { // Percorre todo o array, um índice por vez.

			if (email.contains(dominio)) { // Se email tiver uma sequência igual a algum dos domínios, então

				verificador = true; // Verificador é true.

				break; // Termina o laço de repetição.
			}
		}

		// Se o verificador for true e terminar com .com, ou se o verificador for true e
		// terminar com .com.br, então

		if (verificador && email.endsWith(".com") || verificador && email.endsWith(".com.br")) {

			atributo.accept(email); // Atribui o endereço de e-mail ao atributo email do Cliente.

		} else { // Se não, o endereço de e-mail é inválido, não sendo atribuído ao atributo email do Cliente

			System.out.println("E-mail inválido, por favor revisar o endereço de e-mail.");
		}
	}

	public void verificadarDataDeNascimento(String dataDeNascimento, Consumer<String> atributo) {

		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // Formata a data.

		LocalDate data = LocalDate.parse(dataDeNascimento, formatoData);// Convertendo a data no formato String para  date.

		int anoAtual = LocalDate.now().getYear();

		int SeteAnosAntes = 7;

		int anoMinimo = 1908;

		int anoMaximo = anoAtual - SeteAnosAntes;

		//Se o ano for maior igual a anoMinimo e menor igual a anoMaximo, então
		
		if (data.getYear() >= anoMinimo && data.getYear() <= anoMaximo) {

			atributo.accept(dataDeNascimento); // Atribui a dataDeNascimento ao atributo dataDeNascimento do Cliente.

		} else { // Se não, a data é considerada inválida, não sendo atribuída ao atributo dataDeNascimento do Cliente.

			System.out.println("Data de nascimento inválida.");
		}
	}

	public void verificarCpf(String cpf, Consumer<String> atributo) {

		String cpfSemFormatacao = cpf.replaceAll("[^0-9]", ""); // Tira toda a formatação do cpf, deixando apenas números.

		int[] noveNumerosMultiplicadores = { 10, 9, 8, 7, 6, 5, 4, 3,
				2 }; /* Cada índice deste array irá multiplicar um dos nove primeiros números do cpf,
				        começando pelo índice zero. Ex 6 x 10, 3 x 9... */

		int[] dezNumerosMultiplicadores = { 11, 10, 9, 8, 7, 6, 5, 4, 3,
				2 }; /* Cada índice deste array irá multiplicar um dos dez primeiros números do cpf,
						começando pelo índice zero.Ex 6 x 11, 3 x 10...*/

		int[] cpfNoveNumeros = new int[9]; // Array que armazena os nove primeiros números do cpf.

		int[] cpfDezNumeros = new int[10]; // Array que armazena os dez primeiros números do cpf.

		int somaTotalPrimeiroDigito = 0; // Os resultados das multiplicações dos nove primeiros números, serão somados nesta variável.

		for (int i = 0; i < 9; i++) { // Enquanto i for menor que nove, então

			// Atribui um número convertido em int, em cada índice.

			cpfNoveNumeros[i] = Character.getNumericValue(cpfSemFormatacao.charAt(i));

			// Multiplica os números dos arrays e armazena o resultado na variável somaTotalPrimeiroDigito.

			somaTotalPrimeiroDigito += cpfNoveNumeros[i] * noveNumerosMultiplicadores[i];
		}

		int somaTotalSegundoDigito = 0; // Os resultados das multiplicações dos dez primeiros números, serão somados nesta variável.

		for (int i = 0; i < 10; i++) { // Enquanto i for menor que dez, então

			// Atribui um número convertido em int, em cada índice.

			cpfDezNumeros[i] = Character.getNumericValue(cpfSemFormatacao.charAt(i));

			// Multiplica os números dos arrays e armazena o resultado na variável
			// somaTotalSegundoDigito.

			somaTotalSegundoDigito += cpfDezNumeros[i] * dezNumerosMultiplicadores[i];
		}

		// Validação dos últimos dois digitos.

		boolean primeiroDigito = validarPrimeiroDigito(cpfSemFormatacao, somaTotalPrimeiroDigito);

		boolean segundoDigito = validarSegundoDigito(cpfSemFormatacao, somaTotalSegundoDigito);

		if (primeiroDigito && segundoDigito) { // Se as duas variáveis forem true, então

			atributo.accept(cpf); // Atribui o cpf ao atributo cpf do Cliente.

		} else { // Se não, o número do cpf é inválido.

			System.out.println("CPF Inválido!");
		}
	}

	public int calcularDigito(int totalSoma) {

		// Operador ternário.

		// SomaTotal é as variáveis que armazenam os resultados das multiplicações.

		/* Multiplica por 10, esse resultado é dividido por 11, se o resto for 10, então
		 retorna 0, caso contrário retorna o valor do resto da divisão.*/

		return ((totalSoma * 10) % 11 == 10) ? 0 : (totalSoma * 10) % 11;
	}

	public boolean validarPrimeiroDigito(String cpfSemFormatacao, int SomaTotal) {

		int digito = calcularDigito(SomaTotal); // Calcula primeiro digito.

		// Retorna true se o índice nove convertido em int for igual ao digito, caso
		// contrário retorna false.

		return Character.getNumericValue(cpfSemFormatacao.charAt(9)) == digito;
	}

	public boolean validarSegundoDigito(String cpf, int totalSoma) {

		int digito = calcularDigito(totalSoma); // Calcula segundo digito.

		// Retorna true se o índice dez convertido em int for igual ao digito, caso contrário retorna false.

		return Character.getNumericValue(cpf.charAt(10)) == digito;
	}

	public void verificarTelefone(String telefone, Consumer<String> atributo) {

		String telefoneSemFormatacao = telefone.replaceAll("[^0-9]",
				""); // Tira toda a formatação do telefone, deixando apenas números. 

		// Se telefoneSemformatacao possuir um tamanho de dez números ou um tamanho de 11 números, então

		if (telefoneSemFormatacao.length() == 10 || telefoneSemFormatacao.length() == 11) {

			atributo.accept(telefone); // Atribui o número de telefone ao atributo telefone do Cliente.

		} else { // Se não, o número é considerado inválido.

			System.out.println("Número de Contato Inválido!");
		}
	}

	public void verificarString(String texto, Consumer<String> atributo) {

		// Se a String tiver caracteres além de letras com acentos ou sem, e espaços entre as palavras, então
		
		if (texto.matches(".*[^\\p{L} ].*")) { 
										
			System.out.println("Em alguns campos, somente letras são permitidas.");

		} else { // Se não, o texto será atribuido na variável String.

			atributo.accept(texto);
		}
	}

	public void validarCadastroCliente(String nome, String sobrenome, String dataDeNascimento, String cpf, String email,
			String telefone, String nomeCompleto) {

		// Se qualquer atributo do Cliente for null, então
		if (nomeCompleto == null || sobrenome == null || dataDeNascimento == null || cpf == null || email == null
				|| telefone == null) {

			System.out.println("Cadastro Inválido."); // Cadastro inválido.

		} else { // Se não, cadastro realizado com sucesso.

			System.out.println("Cadastro de " + nomeCompleto + ", foi realizado com sucesso.");
		}
	}
}
