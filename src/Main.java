import java.util.Scanner;

import model.Livro;
import service.Biblioteca;

 public class Main {
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         Biblioteca biblioteca = new Biblioteca("teste");

         System.out.println("bem vindo à " + biblioteca.getNome());


         int loop = 1;
         while( loop == 1) {
             System.out.print("titulo: ");
             String titulo = sc.nextLine();

             System.out.println("autor: ");
             String autor = sc.nextLine();

             System.out.println("ano de publicação: ");
             int anoPublicacao = Integer.parseInt(sc.nextLine());


             biblioteca.adicionarLivro(new Livro(titulo, autor, anoPublicacao, true));

             System.out.println("continuar? (s/n)");

             int i = 1;
             while (i == 1) {
                 String continuar = sc.nextLine();
                 if (continuar.equalsIgnoreCase("s")) {
                     break;
                 } else if (continuar.equalsIgnoreCase("n")) {
                     loop += 1;
                     break;
                 } else {
                     System.out.println("caractere inválido. tente novamente.");

                 }
             }
         };
         biblioteca.listarLivros();
         sc.close();
     }

 }