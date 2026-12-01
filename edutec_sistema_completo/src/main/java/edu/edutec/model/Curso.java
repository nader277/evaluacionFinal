package edu.edutec.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Integer creditos;

    @Column(nullable = false)
    private String estado; // VIGENTE, CERRADO, PROYECTADO

    public Curso() {}

    public Curso(String nombre, Integer creditos, String estado) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getCreditos() { return creditos; }
    public void setCreditos(Integer creditos) { this.creditos = creditos; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
