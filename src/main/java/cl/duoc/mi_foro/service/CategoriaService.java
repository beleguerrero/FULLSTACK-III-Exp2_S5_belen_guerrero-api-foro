package cl.duoc.mi_foro.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import cl.duoc.mi_foro.dto.CategoriaResponseDTO;
import cl.duoc.mi_foro.entity.CategoriaEntity;
import cl.duoc.mi_foro.repository.CategoriaRepository;


@Service 
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(
        CategoriaRepository categoriaRepository
    ) {
        this.categoriaRepository = categoriaRepository;
    }


    // get
    public ApiResponse<List<CategoriaResponseDTO>> getCategorias() {
        List<CategoriaResponseDTO> categorias = categoriaRepository.findByActivo(1).stream().map(this::toDTO).toList();
        return new ApiResponse<>(HttpStatus.OK, categorias);
    }


    // get id
    public ApiResponse<?> getCategoriaById(Long id) {
        Optional<CategoriaEntity> categoria = categoriaRepository.findByIdAndActivo(id, 1);
        if(categoria.isEmpty()) {
            return new ApiResponse<>(HttpStatus.NOT_FOUND, List.of("Categoría no encontrada"));
        }
        return new ApiResponse<>(HttpStatus.OK, categoria.map(this::toDTO));
    }


    private CategoriaResponseDTO toDTO(CategoriaEntity categoria) {
        return new  CategoriaResponseDTO(
            categoria.getId(),
            categoria.getNombre()
        );
    }


}
