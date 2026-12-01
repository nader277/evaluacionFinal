package edu.edutec.controller;

import edu.edutec.model.Curso;
import edu.edutec.service.CursoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SistemaController {

    private final CursoService cursoService;

    public SistemaController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    // Pregunta 2: Login personalizado y módulo de citas protegido
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/citas")
    public String citas() {
        return "citas";
    }

    // Pregunta 1 y 3: Listar cursos y mostrar formulario de registro
    @GetMapping({"/", "/cursos"})
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarTodos());
        model.addAttribute("curso", new Curso());
        return "cursos";
    }

    @PostMapping("/cursos/guardar")
    public String guardarCurso(@ModelAttribute Curso curso) {
        cursoService.guardar(curso);
        return "redirect:/cursos";
    }

    @PostMapping("/cursos/{id}/estado")
    public String actualizarEstado(@PathVariable Long id, @RequestParam String estado) {
        cursoService.actualizarEstado(id, estado);
        return "redirect:/cursos";
    }

    @PostMapping("/cursos/{id}/eliminar")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.eliminar(id);
        return "redirect:/cursos";
    }

    // Pregunta 4: Reporte de cursos por estado y total
    @GetMapping("/reporte")
    public String reporteCursos(Model model) {
        model.addAttribute("vigentes", cursoService.contarPorEstado("VIGENTE"));
        model.addAttribute("cerrados", cursoService.contarPorEstado("CERRADO"));
        model.addAttribute("proyectados", cursoService.contarPorEstado("PROYECTADO"));
        model.addAttribute("total", cursoService.contarTotal());
        return "reporte";
    }
}
