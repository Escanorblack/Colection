import java.util.LinkedList;
import java.util.Scanner;

public class Atividae3 {
    
    public static void main(String[] args) {
        
        LinkedList<String> fila = new LinkedList<>();
        Scanner ler = new Scanner(System.in);

        fila.add("Carlos A");
        fila.add("Luiz B");
        fila.add("Everso C");
        
        System.out.println("Fila inicial: " + fila);

        System.out.println("Primeiro da fila: " + fila.get(0));
    
        fila.remove(0);
        System.out.println("Pessoa atendida: " + fila.get(0));

        System.out.println("Fila atualizada: " + fila);
    }
}
