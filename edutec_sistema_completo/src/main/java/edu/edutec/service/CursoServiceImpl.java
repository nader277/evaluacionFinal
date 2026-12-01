package edu.edutec.service;

import edu.edutec.model.Curso;
import edu.edutec.repository.CursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;

    public CursoServiceImpl(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    @Override
    @Transactional
    public Curso guardar(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Override
    @Transactional
    public void actualizarEstado(Long id, String estado) {
        cursoRepository.findById(id).ifPresent(c -> {
            c.setEstado(estado);
            cursoRepository.save(c);
        });
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        cursoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public long contarPorEstado(String estado) {
        return cursoRepository.countByEstado(estado);
    }

    @Override
    @Transactional(readOnly = true)
    public long contarTotal() {
        return cursoRepository.count();
    }
}
