public class Main {
    public static void main(String[] args) {
        // Prueba básica para mostrar que todo funciona
        
        System.out.println("Demostración del sistema de envíos");

        // Creo dos paquetes de ejemplo
        Package<String> p1 = new Package<>("A1", "juguetes", PackageType.STANDARD, 5);
        Package<String> p2 = new Package<>("A2", "vasos", PackageType.FRAGILE, 10);

        // Creo la ruta (lista doblemente enlazada)
        RouteManager<Package<String>> ruta = new RouteManager<>();

        // Agrego los paquetes a la ruta
        ruta.add(p1);
        ruta.add(p2);

        System.out.println("Ruta creada:");

        // Muestro la ruta recorriéndola desde el inicio
        Node<Package<String>> n = ruta.getCurrent();   // empiezo en el primer nodo
        
        while (n != null) {
            System.out.println(" -> " + n.data);   // imprimo cada paquete
            n = n.next;                            // avanzo al siguiente
        }

        System.out.println("\nNavegando...");

        // Pruebo moverme al siguiente punto de la ruta
        ruta.moveNext();
        System.out.println("Ahora estoy en: " + ruta.getCurrent().data);

        // Pruebo eliminar un paquete (simulando cancelación)
        System.out.println("\nCancelo el envío frágil: " + p2);
        ruta.remove(p2);

        // Muestro la ruta después de eliminar
        System.out.println("Ruta después de eliminar:");
        n = ruta.getCurrent();
        while (n != null) {
            System.out.println(" -> " + n.data);
            n = n.next;
        }

        System.out.println("\nFin de la prueba");
    }
}