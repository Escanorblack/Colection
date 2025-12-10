
import java.util.LinkedList;
import java.util.List;

public class At4 {
    public static void main(String[] args) throws Exception {

List<String> tarefas = new LinkedList<>();
     tarefas.add(  "Estudar Java");
     tarefas.add(  "Comprar pães");
     tarefas.add(  "Treinar");
     System.out.println(tarefas);
     tarefas.add(  0,  "Acodar");
     System.out.println(tarefas);
     //tarefas.remove(2);
     System.out.println(tarefas);
    }



}