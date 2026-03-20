package com.grupo7.dragonbyte.model.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.grupo7.dragonbyte.model.embeddable.UbicacionUsuario;
import com.grupo7.dragonbyte.model.entity.base.BaseEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "usuarios")

public class Usuario extends BaseEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(length = 50, nullable = false)
private String nombre;

@Column(length = 50, nullable = false)
private String apellido;

@Column(length = 20, nullable = true)
private String genero;

@Column(nullable = true)            
private Integer edad;

@Column(unique = true, nullable = false, length = 100)
private String email;

@Column(length = 100, nullable = false)
private String password;

@Embedded
private UbicacionUsuario ubicacion;

@ToString.Exclude
@OneToOne(cascade = CascadeType.ALL)
@JoinColumn(name = "perfil_id", referencedColumnName = "id")
private Perfil perfil;

@ToString.Exclude
@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
@JsonManagedReference // Permite serializar esta parte
private List<Curso> cursos = new ArrayList<>();




}
