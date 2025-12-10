import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class At2 {
    
    
     public static void main(String[] args) throws Exception {
        Scanner ler = new Scanner(System.in);
       List<String> produtos = new ArrayList<>();

        produtos.add(  "pizza");
     produtos.add(  "pães");
     produtos.add(  "refrigerante");
     System.out.println(produtos);
     produtos.add(  0,  "café");
     System.out.println(produtos);
     produtos.remove(2);
     System.out.println(produtos);
      System.out.println("Adicione um novo produto:");
        produtos.add(ler.nextLine());
}
}