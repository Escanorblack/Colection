
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Linked  {
    public static void main(String[] args) throws Exception {

List<String> tarefas = new LinkedList<>();
 Scanner ler = new Scanner(System.in);
System.out.println("Adicione uma nova Tarefas:");
        tarefas.add(ler.nextLine());
     tarefas.add(  "Estudar Java");
     tarefas.add(  "Comprar pães");
     tarefas.add(  "Treinar");
     System.out.println(tarefas);
     tarefas.add(  0,  "Acodar");
     System.out.println(tarefas);
     System.out.println("Quer Remover a tarefa da lista:");
     tarefas.remove(0);
     System.out.println(tarefas);
    }



}