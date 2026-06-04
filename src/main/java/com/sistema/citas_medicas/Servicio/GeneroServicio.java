package com.sistema.citas_medicas.Servicio;

import com.sistema.citas_medicas.Objetos.Genero;
import com.sistema.citas_medicas.Repositorio.GeneroRepositorio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeneroServicio {

    @Autowired
    private GeneroRepositorio generoRepositorio;

    public List<Genero> listar() {
        return generoRepositorio.findAll();
    }
 
    public Genero buscar(Long id) {

        return generoRepositorio.findById(id)
                .orElseThrow(
                    () -> new RuntimeException("Género no encontrado")
                );
    }
    public Genero guardar(Genero genero) {


        if(generoRepositorio.existsByGenero(
                genero.getGenero())){

            throw new RuntimeException(
                    "El género ya existe"
            );
        }


        return generoRepositorio.save(genero);
    }
    public Genero actualizar(Long id, Genero genero) {


        Genero actual = buscar(id);


        actual.setGenero(genero.getGenero());


        return generoRepositorio.save(actual);
    }
  
    public void eliminar(Long id) {

        Genero genero = buscar(id);

        generoRepositorio.delete(genero);
    }
}