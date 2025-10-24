package com.example.clas09.service;

import com.example.clas09.entity.Producto;
import com.example.clas09.repository.ProductoRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author REYNABARRETOBENJAMIN
 */
@Service
public class ProductoService {
    @Autowired
    private ProductoRepository repo;

    public List<Producto> listar() { return repo.findAll(); }
    public Producto guardar(Producto p) { return repo.save(p); }
    public Producto obtener(Long id) { return repo.findById(id).orElse(null); }
    public void eliminar(Long id) { repo.deleteById(id); }
}

