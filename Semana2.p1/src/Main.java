import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Piladinamica piladin1 = new Piladinamica();

        // Llamamos al inspector de Java para vigilar la memoria
        Runtime runtime = Runtime.getRuntime();

        // --- FASE 1: ENTRADA DE DATOS ---
        System.out.println("=== INVERSOR DE PALABRAS Y MEDIDOR DE MEMORIA ===");
        System.out.print("Por favor, ingresa una palabra: ");
        String palabra = sc.nextLine();
        System.out.println("\nPalabra original: " + palabra);

        // --- FASE 2: FOTO DE MEMORIA ANTES DE EMPEZAR ---
        // Fórmula: (Memoria Total - Memoria Libre) / 1024 = Kilobytes Usados
        long memoriaInicial = (runtime.totalMemory() - runtime.freeMemory()) / 1024;
        System.out.println("Memoria usada ANTES de la pila: " + memoriaInicial + " KB");

        // --- FASE 3: USAR LA PILA (PUSH) ---
        // Metemos letra por letra a la pila
        for (int i = 0; i < palabra.length(); i++) {
            piladin1.push(palabra.charAt(i));
        }

        // --- FASE 4: VACIAR LA PILA (POP) ---
        // Sacamos las letras para construir la palabra al revés
        StringBuilder palabraInvertida = new StringBuilder();
        while (!piladin1.estaVacia()) {
            palabraInvertida.append(piladin1.pop());
        }
        System.out.println("\nPalabra invertida: " + palabraInvertida.toString());

        // --- FASE 5: FOTO DE MEMORIA DESPUÉS DE TERMINAR ---
        long memoriaFinal = (runtime.totalMemory() - runtime.freeMemory()) / 1024;
        System.out.println("\nMemoria usada DESPUÉS de la pila: " + memoriaFinal + " KB");

        // --- FASE 6: CÁLCULO FINAL ---
        long memoriaConsumida = memoriaFinal - memoriaInicial;
        System.out.println("Memoria total consumida por el proceso: " + memoriaConsumida + " KB");

        sc.close();
    }
}