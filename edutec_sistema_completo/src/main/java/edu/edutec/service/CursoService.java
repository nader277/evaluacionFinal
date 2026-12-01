package edu.edutec.service;

import edu.edutec.model.Curso;
import java.util.List;

public interface CursoService {
    List<Curso> listarTodos();
    Curso guardar(Curso curso);
    void actualizarEstado(Long id, String estado);
    void eliminar(Long id);
    long contarPorEstado(String estado);
    long contarTotal();
}
