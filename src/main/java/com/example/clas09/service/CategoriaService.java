package com.example.clas09.service;

import com.example.clas09.entity.Categoria;
import com.example.clas09.repository.CategoriaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author REYNABARRETOBENJAMIN
 */
@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository repo;

    public List<Categoria> listar() { return repo.findAll(); }
    public Categoria guardar(Categoria c) { return repo.save(c); }
    public Categoria obtener(Long id) { return repo.findById(id).orElse(null); }
    public void eliminar(Long id) { repo.deleteById(id); }
}
