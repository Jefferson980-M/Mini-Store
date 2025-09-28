package org.example.database;

import java.util.List;

public interface Repositorio<T> {
    void crear(T t);
    T buscarPorId(int id);
    List<T> buscarTodos();
    void actualizar(T t);
    void eliminar(int id);
}
