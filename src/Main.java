import java.util.*; // Importa todas las estructuras de datos básicas (List, Set, Map, Queue, Deque, etc.)
import java.util.stream.Collectors; // Importa utilidades para recolectar resultados de streams

public class Main {

    public static void main(String[] args) {

        System.out.println("===== LIST (List) + Streams =====");

        // Se crea una lista inmutable con varios números (incluye duplicados)
        List<Integer> numeros = Arrays.asList(3, 10, 4, 7, 10, 2, 9, 6);

        // Se convierte la lista en stream y se encadenan varias operaciones
        numeros.stream()                        // Convierte la lista en un flujo de datos
                .filter(n -> n > 4)             // Filtra solo los números mayores que 4
                .map(n -> n * 2)                // Multiplica cada número por 2
                .distinct()                     // Elimina duplicados
                .sorted()                       // Ordena los resultados
                .forEach(n -> System.out.println("Procesado: " + n)); // Imprime cada elemento

        // Cuenta los números pares
        long cantidadPares = numeros.stream()
                .filter(n -> n % 2 == 0)        // Filtra pares
                .count();                       // Cuenta cuántos hay

        // Comprueba si existe algún número mayor que 10
        boolean hayMayorQue10 = numeros.stream()
                .anyMatch(n -> n > 10);

        // Comprueba si todos los números son positivos
        boolean todosPositivos = numeros.stream()
                .allMatch(n -> n > 0);

        System.out.println("Pares: " + cantidadPares);
        System.out.println("¿Hay > 10?: " + hayMayorQue10);
        System.out.println("¿Todos positivos?: " + todosPositivos);

        // Suma todos los elementos usando reduce
        int suma = numeros.stream()
                .reduce(0, Integer::sum);       // Empieza en 0 y suma cada elemento

        System.out.println("Suma total: " + suma);

        // Filtra los impares, los ordena y los guarda en una nueva lista
        List<Integer> soloImparesOrdenados = numeros.stream()
                .filter(n -> n % 2 != 0)        // Solo impares
                .sorted()                       // Ordenados
                .toList();                      // Convierte el stream en lista

        System.out.println("Impares ordenados: " + soloImparesOrdenados);

        System.out.println("\n===== STACK (Pila con Deque) + Streams =====");

        // Se crea una pila usando Deque (implementación recomendada)
        Deque<String> pila = new ArrayDeque<>();

        pila.push("uno");       // Inserta en la parte superior
        pila.push("dos");
        pila.push("tres");
        pila.push("cuatro");

        // Convierte la pila en stream y transforma cada elemento a mayúsculas
        pila.stream()
                .map(String::toUpperCase)        // Convierte a mayúsculas
                .forEach(s -> System.out.println("Elemento pila: " + s)); // Imprime cada elemento

        // Filtra elementos con longitud mayor o igual a 4 y los guarda en lista
        List<String> largos = pila.stream()
                .filter(s -> s.length() >= 4)
                .toList();

        System.out.println("Elementos con length>=4: " + largos);

        System.out.println("\n===== QUEUE (Cola con Queue) + Streams =====");

        // Se crea una cola usando ArrayDeque
        Queue<String> cola = new ArrayDeque<>();

        cola.offer("A");        // Inserta al final
        cola.offer("BB");
        cola.offer("CCC");
        cola.offer("DDDD");

        // Filtra cadenas con longitud >= 2, las ordena por longitud y las imprime
        cola.stream()
                .filter(s -> s.length() >= 2)
                .sorted(Comparator.comparingInt(String::length)) // Ordena por longitud
                .forEach(s -> System.out.println("Cola filtrada: " + s));

        // Convierte la cola en un Set (elimina posibles duplicados)
        Set<String> comoSet = cola.stream()
                .collect(Collectors.toSet());

        System.out.println("Cola convertida a Set: " + comoSet);

        System.out.println("\n===== SET (HashSet/TreeSet) + Streams =====");

        // Crea un conjunto con duplicados (HashSet elimina automáticamente duplicados)
        Set<Integer> conjunto = new HashSet<>(Arrays.asList(5, 3, 9, 3, 2, 8, 5, 1));

        // Ordena el Set y lo convierte en lista
        List<Integer> setOrdenado = conjunto.stream()
                .sorted()
                .toList();

        System.out.println("Set ordenado (como lista): " + setOrdenado);

        // Obtiene el valor mínimo
        int min = conjunto.stream()
                .min(Integer::compareTo)
                .orElse(-1);     // Valor por defecto si está vacío

        // Obtiene el valor máximo
        int max = conjunto.stream()
                .max(Integer::compareTo)
                .orElse(-1);

        System.out.println("Min: " + min + " | Max: " + max);

        System.out.println("\n===== MAP (HashMap) + Streams =====");

        // Se crea un mapa clave-valor
        Map<Integer, String> personas = new HashMap<>();

        personas.put(12345678, "Ana");   // Inserta par clave-valor
        personas.put(11111111, "Luis");
        personas.put(22222222, "Marta");
        personas.put(33333333, "Pablo");
        personas.put(44444444, "Sara");

        // Recorre el Map usando forEach propio del Map
        personas.forEach((dni, nombre) ->
                System.out.println("DNI: " + dni + " -> " + nombre));

        // Trabaja con entrySet (clave + valor)
        List<String> mayoresDe20000000 = personas.entrySet().stream()
                .filter(e -> e.getKey() > 20000000) // Filtra por clave
                .map(e -> e.getValue() + " (" + e.getKey() + ")") // Transforma
                .sorted()
                .toList();

        System.out.println("Personas con DNI > 20000000: " + mayoresDe20000000);

        // Filtra claves pares y las guarda en Set
        Set<Integer> dnisPares = personas.keySet().stream()
                .filter(dni -> dni % 2 == 0)
                .collect(Collectors.toSet());

        System.out.println("DNIs pares: " + dnisPares);

        // Convierte los valores a mayúsculas y los guarda en lista
        List<String> nombresMayus = personas.values().stream()
                .map(String::toUpperCase)
                .toList();

        System.out.println("Nombres en mayúsculas: " + nombresMayus);

        System.out.println("\n===== CONVERSIONES ENTRE ESTRUCTURAS (con streams) =====");

        // Convierte List a Set eliminando duplicados
        Set<Integer> desdeListASet = numeros.stream()
                .collect(Collectors.toSet());

        System.out.println("List -> Set: " + desdeListASet);

        // Convierte Set a List ordenada
        List<Integer> desdeSetAList = desdeListASet.stream()
                .sorted()
                .toList();

        System.out.println("Set -> List ordenada: " + desdeSetAList);

        // Convierte Cola a List
        List<String> colaALista = cola.stream().toList();
        System.out.println("Queue -> List: " + colaALista);

        // Convierte Pila a List
        List<String> pilaALista = pila.stream().toList();
        System.out.println("Stack(Deque) -> List: " + pilaALista);
    }
}