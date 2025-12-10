
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);
       List<String> nomes = new ArrayList<>();
       int indice;
       System.out.println("Digite o primeiro nome: ");
       nomes.add(ler.nextLine());
       System.out.println("Digite o segundo nome: ");
         nomes.add(ler.nextLine());
        System.out.println("Digite o terceiro nome: ");

        System.out.print("Digite o numeoro do indice:(1 a 3) ");
        indice = ler.nextInt();
        System.out.println(nomes.get(indice - 1));
     

    }
}
