//Clase Paquete
//Implementa la lógica base para los diferentes tipos de carga.

public class Package<T> {
    private String id;
    private T content;
    private PackageType type;
    private int priority;

    public Package(String id, T content, PackageType type, int priority) {
        this.id = id;
        this.content = content;
        this.type = type;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public T getContent() {
        return content;
    }

    public PackageType getType() {
        return type;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "Package CL: " + id + " [" + type + "]";
    }

    // Recomendado incluir (muy útil para la tabla hash)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Package<?> paquete = (Package<?>) o;
        return id.equals(paquete.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}