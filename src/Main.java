import service.Biblioteca;
import ui.menu;
import model.*;

 public class Main {
     public static void main(String[] args){
        Biblioteca biblioteca = new Biblioteca("teste");

        Livro livro1 = new Livro("silmarilion", "tolkien", 1999, true);
        biblioteca.adicionarLivro(livro1);
        Livro livro2 = new Livro("brás cubas", "machado de assis", 1999, true);
        biblioteca.adicionarLivro(livro2);
        Livro livro3 = new Livro("hp", "jk rowling", 1999, true);
        biblioteca.adicionarLivro(livro3);
        Livro livro4 = new Livro("lotr", "tolkien", 1999, true);
        biblioteca.adicionarLivro(livro4);

        Membro membro1 = new Membro("marcuz", "001");
        biblioteca.adicionarMembro(membro1);
        Membro membro2 = new Membro("joão", "002");
        biblioteca.adicionarMembro(membro2);
        Membro membro3 = new Membro("maria", "003");
        biblioteca.adicionarMembro(membro3);

        

        menu.iniciar(biblioteca);
     }

 }