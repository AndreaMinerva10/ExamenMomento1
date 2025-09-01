//Su tarea es analizar, corregir y documentar.

//Parte 1: Corrección de la capa de modelos
//• Analice las clases del paquete com.example.demo.model y:
//• Corregir anotaciones JPA como @Entity, @Id, @GeneratedValue, etc.
//• Verifique y corrija los tipos de datos de atributos.
//• Asegure que las clases tengan constructores, getters y setters adecuados.
//• Si se usan relaciones (OneToMany, ManyToOne), asegure que estén bien estructuradas.

//Errores identificados:
//@Entit → debe ser @Entity - La anotación está mal escrita y no funcionaraa
//Falta la anotación @Id en el campo id - Sin @Id, JPA no sabe cuál es la clave primaria.
//Falta constructores (constructor vacío es obligatorio para JPA).
//Falta getters y setters para los campos cursos y usuario.

package com.example.Examen1Back2.modelos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private  String especialidad;

    @OneToMany(mappedBy = "docente", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "docente-curso")
    private List<Curso> cursos;

    @OneToOne
    @JoinColumn(name = "fk_usuario", referencedColumnName = "id_usuario")
    @JsonManagedReference(value = "docente-usuario")
    private Usuario usuario;

    public Docente() {
    }

    public Docente(Integer id, String especialidad, List<Curso> cursos, Usuario usuario) {
        this.id = id;
        this.especialidad = especialidad;
        this.cursos = cursos;
        this.usuario = usuario;
    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    public List<Curso> getCursos() {
        return cursos;
    }
    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}

