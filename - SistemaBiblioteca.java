package Biblioteca;

// Importa a classe Scanner para receber dados do teclado
import java.util.Scanner;

// Importa ArrayList para armazenar vários livros
import java.util.ArrayList;

public class SistemaBiblioteca {

    public static void main(String[] args) {

        // Cria o Scanner para ler as informações digitadas
        Scanner entrada = new Scanner(System.in);

        // Carrega os livros do catálogo
        ArrayList<Livro> livros = CatalogoLivros.carregarLivros();

        // Conta as tentativas de login
        int tentativas = 0;

        // Controla se o acesso foi permitido
        boolean acessoPermitido = false;

        // Define o usuário e a senha corretos
        String usuarioCorreto = "admin";
        String senhaCorreta = "1234";

        // Permite no máximo 3 tentativas de login
        while (tentativas < 3 && acessoPermitido == false) {

            // Mostra o título do sistema
            System.out.println("================================");
            System.out.println("       SISTEMA DE BIBLIOTECA");
            System.out.println("================================");

            // Solicita o usuário
            System.out.print("Digite o usuario: ");
            String usuario = entrada.nextLine();

            // Solicita a senha
            System.out.print("Digite a senha: ");
            String senha = entrada.nextLine();

            // Verifica se o usuário e a senha estão corretos
            if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta)) {

                // Libera o acesso ao sistema
                acessoPermitido = true;

                System.out.println("\nLogin realizado com sucesso!");

            } else {

                // Adiciona uma tentativa quando o login está errado
                tentativas++;

                System.out.println("\nUsuario ou senha incorretos!");

                // Mostra quantas tentativas ainda restam
                System.out.println("Tentativas restantes: " + (3 - tentativas));

            }
        }

        // Verifica se as 3 tentativas foram utilizadas
        if (acessoPermitido == false) {

            System.out.println("\nACESSO BLOQUEADO!");
            System.out.println("Numero maximo de tentativas atingido.");

        } else {

            // Guarda a opção escolhida no menu
            int opcao = 0;

            // Mantém o menu funcionando até escolher a opção 4
            while (opcao != 4) {

                // Exibe o menu principal
                System.out.println("\n================================");
                System.out.println("       SISTEMA DE BIBLIOTECA");
                System.out.println("================================");

                System.out.println("1 - Cadastrar Livro");
                System.out.println("2 - Consultar Livro");
                System.out.println("3 - Relatorio de Livros");
                System.out.println("4 - Sair");

                // Recebe a opção escolhida pelo usuário
                System.out.print("\nEscolha uma opcao: ");
                opcao = entrada.nextInt();

                // Limpa a quebra de linha do Scanner
                entrada.nextLine();

                // Executa a opção escolhida
                switch (opcao) {

                    // OPÇÃO 1 - CADASTRAR LIVRO
                    case 1:

                        System.out.println("\n=== CADASTRO DE LIVROS ===");

                        // Recebe o código do livro
                        System.out.print("Digite o codigo do livro: ");
                        int codigo = entrada.nextInt();
                        entrada.nextLine();

                        // Recebe o título do livro
                        System.out.print("Digite o titulo do livro: ");
                        String titulo = entrada.nextLine();

                        // Recebe o nome do autor
                        System.out.print("Digite o autor do livro: ");
                        String autor = entrada.nextLine();

                        // Recebe a categoria do livro
                        System.out.print("Digite a categoria do livro: ");
                        String categoria = entrada.nextLine();

                        // Cria um novo objeto Livro com os dados informados
                        Livro novoLivro = new Livro(codigo, titulo, autor, categoria);

                        // Adiciona o novo livro à lista
                        livros.add(novoLivro);

                        System.out.println("\nLivro cadastrado com sucesso!");

                        break;

                    // OPÇÃO 2 - CONSULTAR LIVRO
                    case 2:

                        System.out.println("\n=== CONSULTAR LIVRO ===");

                        // Solicita o código do livro que será procurado
                        System.out.print("Digite o codigo do livro: ");
                        int codigoBusca = entrada.nextInt();
                        entrada.nextLine();

                        // Indica se o livro foi encontrado
                        boolean encontrado = false;

                        // Percorre todos os livros cadastrados
                        for (Livro livro : livros) {

                            // Compara o código informado com o código do livro
                            if (livro.getCodigo() == codigoBusca) {

                                // Mostra os dados do livro encontrado
                                System.out.println("\nLivro encontrado!");
                                System.out.println("Codigo: " + livro.getCodigo());
                                System.out.println("Titulo: " + livro.getTitulo());
                                System.out.println("Autor: " + livro.getAutor());
                                System.out.println("Categoria: " + livro.getCategoria());

                                // Informa que o livro foi encontrado
                                encontrado = true;

                                // Encerra a busca
                                break;
                            }
                        }

                        // Verifica se nenhum livro foi encontrado
                        if (encontrado == false) {

                            System.out.println("\nNenhum livro encontrado!");

                        }

                        break;

                    // OPÇÃO 3 - RELATÓRIO DE LIVROS
                    case 3:

                        System.out.println("\n=== RELATORIO DE LIVROS ===");

                        // Verifica se a lista está vazia
                        if (livros.isEmpty()) {

                            System.out.println("Nenhum livro cadastrado.");

                        } else {

                            // Percorre a lista e mostra todos os livros
                            for (Livro livro : livros) {

                                System.out.println("\n------------------------");
                                System.out.println("Codigo: " + livro.getCodigo());
                                System.out.println("Titulo: " + livro.getTitulo());
                                System.out.println("Autor: " + livro.getAutor());
                                System.out.println("Categoria: " + livro.getCategoria());

                            }

                            // Mostra a quantidade total de livros
                            System.out.println("\n------------------------");
                            System.out.println("Total de livros cadastrados: " + livros.size());

                        }

                        break;

                    // OPÇÃO 4 - SAIR DO SISTEMA
                    case 4:

                        // Mostra a mensagem de encerramento
                        System.out.println("Sistema encerrado. Ate a proxima!");

                        break;

                    // EXECUTADO QUANDO A OPÇÃO É INVÁLIDA
                    default:

                        System.out.println("Opcao invalida! Tente novamente.");

                        break;

                }
            }
        }

        // Fecha o Scanner ao terminar o programa
        entrada.close();

    }
}
