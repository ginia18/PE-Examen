// Usa encadenamiento (lista enlazada) para resolver colisiones
// Objetivo: búsquedas rápidas O(1) promedio

public class InventoryMap<K, V> {
    
    // Arreglo de listas enlazadas (cada posición es un "bucket")
    private Entry<K, V>[] buckets;
    
    // Tamaño del arreglo (capacidad inicial)
    private int capacity;

    // Constructor - recibe la capacidad deseada
    @SuppressWarnings("unchecked")
    public InventoryMap(int capacity) {
        this.capacity = capacity;
        buckets = new Entry[capacity];  // creo el arreglo de entradas
    }

    // Función hash simple: toma el hashCode del key y lo ajusta al tamaño
    private int getHash(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    // Agrega o actualiza un par clave-valor
    public void put(K key, V value) {
        if (key == null) return;  // no aceptamos claves nulas

        int index = getHash(key);           // calculo posición
        Entry<K, V> current = buckets[index];  // empiezo en el bucket

        // Busco si la clave ya existe (actualizo valor)
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        // Si no existe, inserto nueva entrada al inicio (más fácil)
        Entry<K, V> newEntry = new Entry<>(key, value);
        newEntry.next = buckets[index];
        buckets[index] = newEntry;
    }

    // Busca y devuelve el valor asociado a una clave
    public V get(K key) {
        if (key == null) return null;  // no buscamos con null

        int index = getHash(key);
        Entry<K, V> current = buckets[index];

        // Recorro la lista del bucket hasta encontrar la clave
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }

        // No encontrado
        return null;
    }
}