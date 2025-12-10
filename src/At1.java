import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class At1 {
    
     public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);
       List<String> nomes = new ArrayList<>();
       int indice;
       System.out.println("Digite o primeiro nome: ");
       nomes.add(ler.nextLine());
       System.out.println("Digite o segundo nome: ");
         nomes.add(ler.nextLine());
        System.out.println("Digite o terceiro nome: ");
        nomes.add(ler.nextLine());
        System.out.println("Digite o quarto numero");
        nomes.add(ler.nextLine());
        System.out.println("Digite o quinto numero");
        nomes.add(ler.nextLine());
        
        System.out.println(nomes);
      
      ler.close()
     ;
}
}
