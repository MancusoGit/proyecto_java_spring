package com.mancusoftware.apiPrueba.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "usuario")

public class User {

    @Id
    private Long id;

    @Column(name = "nombre_apellido")
    private String nombreApellido;
    private Integer edad;
    private String email;
}
