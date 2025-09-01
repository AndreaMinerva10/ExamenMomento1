//Su tarea es analizar, corregir y documentar.

//Parte 1: Corrección de la capa de modelos
//• Analice las clases del paquete com.example.demo.model y:
//• Corregir anotaciones JPA como @Entity, @Id, @GeneratedValue, etc.
//• Verifique y corrija los tipos de datos de atributos.
//• Asegure que las clases tengan constructores, getters y setters adecuados.
//• Si se usan relaciones (OneToMany, ManyToOne), asegure que estén bien estructuradas.

//Errores identificados:
//@Entit, está mal escrita, lo correcto es @Entity
//@GeneratedValue(strategy = GenerationType.), está imcompleto... falta:  Falta IDENTITY, AUTO
//@Colun, está mal escrita, lo correcto es @Column
//Campo contraseña, puede causar errores por la "ñ"
//Faltan los getters y setters.  Estos son necesarios para que JPA acceda a los atributos
//Falta implementación de constructor completo con Docente


package com.example.Examen1Back2.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(name = "correo_electronico", unique = true)
    private String correoElectronico;
    private String contrasena;
    private String telefono;

    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario;

    //Estableciendo la relacion uno a uno con la tabla docente
    @OneToOne(mappedBy = "usuario")
    @JsonBackReference(value = "docente-usuario")
    private Docente docente;

    public Usuario() {
    }

    public Usuario(Integer id, String nombre, String correoElectronico, String contrasena, String telefono, TipoUsuario tipoUsuario) {
        this.id = id;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.contrasena = contrasena;
        this.telefono = telefono;
        this.tipoUsuario = tipoUsuario;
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

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }
}