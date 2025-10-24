/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.clas09.repository;

import com.example.clas09.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author REYNABARRETOBENJAMIN
 */
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}
