import Lista.java;
import Celula.java;

public class MainClass {
  public static void main(String[] args) {
    Lista<String> lista = new Lista<>();
    
    System.out.println("=== ADICIONANDO ELEMENTOS ===");
    lista.adicionar("A");
    lista.adicionar("B");
    lista.adicionar("C");
    System.out.println("Lista atual: " + lista); // [A, B, C]

    System.out.println("\n=== ADICIONANDO EM POSIÇÃO ESPECÍFICA ===");
    lista.adicionar(0, "Inicio");
    lista.adicionar(2, "Meio");
    lista.adicionar(lista.tamanho(), "Fim");
    System.out.println("Lista atual: " + lista); // [Inicio, A, Meio, B, C, Fim]

    System.out.println("\n=== ACESSANDO ELEMENTOS ===");
    System.out.println("Primeiro elemento: " + lista.get(0)); // Inicio
    System.out.println("Elemento na posição 3: " + lista.get(3)); // B
    System.out.println("Último elemento: " + lista.get(lista.tamanho() - 1)); // Fim

    System.out.println("\n=== REMOVENDO ELEMENTOS ===");
    System.out.println("Removendo posição 0 (primeiro): " + lista.remover(0)); // Inicio
    System.out.println("Removendo do meio (posição 2): " + lista.remover(2)); // B
    System.out.println("Removendo último elemento: " + lista.remover(lista.tamanho() - 1)); // Fim
    System.out.println("Lista atual: " + lista); // [A, Meio, C]
  }
}
