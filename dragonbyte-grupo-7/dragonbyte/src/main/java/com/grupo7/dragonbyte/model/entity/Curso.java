package com.grupo7.dragonbyte.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.grupo7.dragonbyte.model.entity.base.BaseEntity;
import com.grupo7.dragonbyte.model.enums.DifucultadCurso;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "cursos")

public class Curso extends BaseEntity {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(unique = true, nullable = false, length = 10)
private String codigoCurso;

@Column(nullable = false, length = 100)
private String nombreCurso;

@Column(length = 500)
private String descripcionCurso;

@Column(nullable = false)
private int cantidadModulos; // Progreso % por cada usuario (modulos completados/total de modulos)

@Column(nullable = false)
private double tasaFinalizacion; // %(usuarios que finalizan curso/total usuarios inscritos)

@Column(nullable = false)
private int duracionCurso; // Duración en horas, se puede usar para calcular el progreso del usuario (horas completadas/total horas)

@Enumerated (EnumType.STRING)
private DifucultadCurso dificultadCurso;

@ManyToOne(fetch = FetchType.LAZY) 
@JoinColumn(name = "usuario_id") 
@JsonBackReference 
private Usuario usuario;

}
