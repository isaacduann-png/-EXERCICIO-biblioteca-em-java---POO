package ui;

import java.util.Scanner;

import exceptions.LivroNaoEncontradoException;
import exceptions.MembroNaoEncontradoException;
import service.Biblioteca;

public class menu {
    public static void iniciar(Biblioteca biblioteca){
        Scanner sc = new Scanner(System.in);
        System.out.println("bem vindo a biblioteca " + biblioteca.getNome());
        int loop = 1;
        while(loop == 1){
            

            System.out.println("selecione o serviço: ");
            System.out.println("1. lista de livros.\n" + 
                               "2. lista de membros.\n" + 
                               "3. emprestar livro. \n" + 
                               "4. receber livro.\n" + 
                               "5. sair.");
            int seletor;
            try {
                seletor = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("digite um número válido.");
                continue;
            }
            try {
                switch (seletor) {
                    case 1:
                        biblioteca.listarLivros();                        
                        break;

                    case 2:
                        biblioteca.listarMembros();
                        break;

                    case 3:
                        System.out.println("selecione o livro:");
                        String livroemprestarString = sc.nextLine();
                        System.out.println("quem vai receber:");
                        String membroemprestarString = sc.nextLine();

                        biblioteca.emprestarLivro(membroemprestarString, livroemprestarString);
                        break;

                    case 4:
                        System.out.println("selecione o livro:");
                        String livrodevolverString = sc.nextLine();
                        System.out.println("quem vai devolver:");
                        String membrodevolverString = sc.nextLine();

                        biblioteca.receberLivro(livrodevolverString, membrodevolverString);
                        break;

                    case 5:
                        loop = 0;
                        break;

                    default:
                        System.out.println("poção inválida");
                        break;
                }
               
            } catch (LivroNaoEncontradoException | MembroNaoEncontradoException e) {
                System.out.println("erro: " + e.getMessage());
            }
        }
        sc.close();
    }
}
