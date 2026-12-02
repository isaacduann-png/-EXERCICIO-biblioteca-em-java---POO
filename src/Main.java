import java.util.Scanner;

 public class Main {
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         Biblioteca biblioteca = new Biblioteca("teste");

         String loop = "s";
         while(loop.equalsIgnoreCase("s")){
             System.out.print("titulo: ");
             String titulo = sc.nextLine();

             System.out.println("autor: ");
             String autor = sc.nextLine();

             System.out.println("ano de publicação: ");
             String anoPublicacao = sc.nextLine();

             biblioteca.adicionarLivro(new Livro(titulo, autor, anoPublicacao, true));

             System.out.println("continuar? (s/n)");
             loop = sc.nextLine();
         };
         biblioteca.listarLivros();
         sc.close();

     }

 }