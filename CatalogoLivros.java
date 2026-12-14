package Biblioteca;

// Importa ArrayList para armazenar a lista de livros
import java.util.ArrayList;

public class CatalogoLivros {

    // Método responsável por carregar os livros no catálogo
    public static ArrayList<Livro> carregarLivros() {

        // Cria uma lista vazia para armazenar os livros
        ArrayList<Livro> livros = new ArrayList<>();

        // CATEGORIA: ROMANCE
        // Adiciona cinco livros de romance ao catálogo
        livros.add(new Livro(101, "E Assim que Acaba", "Colleen Hoover", "Romance"));
        livros.add(new Livro(102, "A Culpa e das Estrelas", "John Green", "Romance"));
        livros.add(new Livro(103, "Como Eu Era Antes de Voce", "Jojo Moyes", "Romance"));
        livros.add(new Livro(104, "Orgulho e Preconceito", "Jane Austen", "Romance"));
        livros.add(new Livro(105, "Um Dia", "David Nicholls", "Romance"));

        // CATEGORIA: FANTASIA
        // Adiciona cinco livros de fantasia
        livros.add(new Livro(106, "Harry Potter e a Pedra Filosofal", "J.K. Rowling", "Fantasia"));
        livros.add(new Livro(107, "O Hobbit", "J.R.R. Tolkien", "Fantasia"));
        livros.add(new Livro(108, "Percy Jackson e o Ladrao de Raios", "Rick Riordan", "Fantasia"));
        livros.add(new Livro(109, "A Rainha Vermelha", "Victoria Aveyard", "Fantasia"));
        livros.add(new Livro(110, "O Nome do Vento", "Patrick Rothfuss", "Fantasia"));

        // CATEGORIA: SUSPENSE
        // Adiciona cinco livros de suspense
        livros.add(new Livro(111, "A Paciente Silenciosa", "Alex Michaelides", "Suspense"));
        livros.add(new Livro(112, "O Homem de Giz", "C.J. Tudor", "Suspense"));
        livros.add(new Livro(113, "E Nao Sobrou Nenhum", "Agatha Christie", "Suspense"));
        livros.add(new Livro(114, "Garota Exemplar", "Gillian Flynn", "Suspense"));
        livros.add(new Livro(115, "O Codigo Da Vinci", "Dan Brown", "Suspense"));

        // CATEGORIA: TERROR
        // Adiciona cinco livros de terror
        livros.add(new Livro(116, "It: A Coisa", "Stephen King", "Terror"));
        livros.add(new Livro(117, "O Iluminado", "Stephen King", "Terror"));
        livros.add(new Livro(118, "Dracula", "Bram Stoker", "Terror"));
        livros.add(new Livro(119, "Frankenstein", "Mary Shelley", "Terror"));
        livros.add(new Livro(120, "A Assombracao da Casa da Colina", "Shirley Jackson", "Terror"));

        // CATEGORIA: FICÇÃO CIENTÍFICA
        // Adiciona cinco livros de ficção científica
        livros.add(new Livro(121, "Duna", "Frank Herbert", "Ficcao Cientifica"));
        livros.add(new Livro(122, "1984", "George Orwell", "Ficcao Cientifica"));
        livros.add(new Livro(123, "Fahrenheit 451", "Ray Bradbury", "Ficcao Cientifica"));
        livros.add(new Livro(124, "O Guia do Mochileiro das Galaxias", "Douglas Adams", "Ficcao Cientifica"));
        livros.add(new Livro(125, "Eu, Robo", "Isaac Asimov", "Ficcao Cientifica"));

        // CATEGORIA: INFANTIL
        // Adiciona cinco livros infantis
        livros.add(new Livro(126, "O Pequeno Principe", "Antoine de Saint-Exupery", "Infantil"));
        livros.add(new Livro(127, "Diario de um Banana", "Jeff Kinney", "Infantil"));
        livros.add(new Livro(128, "Alice no Pais das Maravilhas", "Lewis Carroll", "Infantil"));
        livros.add(new Livro(129, "O Menino Maluquinho", "Ziraldo", "Infantil"));
        livros.add(new Livro(130, "Matilda", "Roald Dahl", "Infantil"));

        // CATEGORIA: DESENVOLVIMENTO PESSOAL
        // Adiciona cinco livros de desenvolvimento pessoal
        livros.add(new Livro(131, "Habitos Atomicos", "James Clear", "Desenvolvimento Pessoal"));
        livros.add(new Livro(132, "O Poder do Habito", "Charles Duhigg", "Desenvolvimento Pessoal"));
        livros.add(new Livro(133, "Como Fazer Amigos e Influenciar Pessoas", "Dale Carnegie", "Desenvolvimento Pessoal"));
        livros.add(new Livro(134, "Mindset", "Carol S. Dweck", "Desenvolvimento Pessoal"));
        livros.add(new Livro(135, "Essencialismo", "Greg McKeown", "Desenvolvimento Pessoal"));

        // CATEGORIA: LITERATURA BRASILEIRA
        // Adiciona cinco livros da literatura brasileira
        livros.add(new Livro(136, "Dom Casmurro", "Machado de Assis", "Literatura Brasileira"));
        livros.add(new Livro(137, "O Cortico", "Aluisio Azevedo", "Literatura Brasileira"));
        livros.add(new Livro(138, "Capitaes da Areia", "Jorge Amado", "Literatura Brasileira"));
        livros.add(new Livro(139, "Vidas Secas", "Graciliano Ramos", "Literatura Brasileira"));
        livros.add(new Livro(140, "A Hora da Estrela", "Clarice Lispector", "Literatura Brasileira"));

        // CATEGORIA: BIOGRAFIA
        // Adiciona cinco biografias
        livros.add(new Livro(141, "O Diario de Anne Frank", "Anne Frank", "Biografia"));
        livros.add(new Livro(142, "Steve Jobs", "Walter Isaacson", "Biografia"));
        livros.add(new Livro(143, "Eu Sou Malala", "Malala Yousafzai", "Biografia"));
        livros.add(new Livro(144, "Minha Historia", "Michelle Obama", "Biografia"));
        livros.add(new Livro(145, "Longa Caminhada ate a Liberdade", "Nelson Mandela", "Biografia"));

        // CATEGORIA: AVENTURA
        // Adiciona cinco livros de aventura
        livros.add(new Livro(146, "A Ilha do Tesouro", "Robert Louis Stevenson", "Aventura"));
        livros.add(new Livro(147, "Robinson Crusoe", "Daniel Defoe", "Aventura"));
        livros.add(new Livro(148, "Viagem ao Centro da Terra", "Julio Verne", "Aventura"));
        livros.add(new Livro(149, "As Aventuras de Tom Sawyer", "Mark Twain", "Aventura"));
        livros.add(new Livro(150, "A Volta ao Mundo em 80 Dias", "Julio Verne", "Aventura"));

        // Retorna a lista completa de livros para o sistema
        return livros;
    }
}
