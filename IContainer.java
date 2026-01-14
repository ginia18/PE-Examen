// Abstracción y Genéricos
//Define el contrato para cualquier contenedor de datos.
public interface IContainer<T> {
    void add(T element);
    boolean remove(T element);
    T get(String id);
}