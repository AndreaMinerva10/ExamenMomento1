//Su tarea es analizar, corregir y documentar.

//Parte 1: Corrección de la capa de modelos
//• Analice las clases del paquete com.example.demo.model y:
//• Corregir anotaciones JPA como @Entity, @Id, @GeneratedValue, etc.
//• Verifique y corrija los tipos de datos de atributos.
//• Asegure que las clases tengan constructores, getters y setters adecuados.
//• Si se usan relaciones (OneToMany, ManyToOne), asegure que estén bien estructuradas.

//Errores identificados:
//Anotación @I → Debería ser @Id
//Anotación @Ge(strategy = IDENTITY) → Debería ser @GeneratedValue(strategy = GenerationType.IDENTITY)
//- Falta el punto y coma (;) después del campo private String nombre
//Falta el tipo de acceso (private) para el campo Docente docente
//Punto y coma innecesario al final de @JoinColumn(...)
//No tiene getters, setters ni constructor completo

package com.example.Examen1Back2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
@Entity
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;

    @ManyToOne
    @JoinColumn(name="fk_docente", referencedColumnName = "id")
    @JsonBackReference(value = "docente-curso")
    private Docente docente;

    public Curso() {
    }

    public Curso(Integer id, String nombre, Docente docente) {
        this.id = id;
        this.nombre = nombre;
        this.docente = docente;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }
}
