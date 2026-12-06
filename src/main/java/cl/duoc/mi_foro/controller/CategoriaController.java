package cl.duoc.mi_foro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.mi_foro.dto.CategoriaResponseDTO;
import cl.duoc.mi_foro.dto.ForoResponseDTO;
import cl.duoc.mi_foro.service.ApiResponse;
import cl.duoc.mi_foro.service.CategoriaService;
import cl.duoc.mi_foro.service.ForoService;

@RestController 
@RequestMapping("/api/mi-foro/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }


    // get
    @GetMapping
    public ResponseEntity<List<CategoriaResponseDTO>> getForos() {
        ApiResponse<List<CategoriaResponseDTO>> r = service.getCategorias();
        return ResponseEntity.status(r.getEstado()).body(r.getRespuesta());
    }


    // get id
    @GetMapping("/{id}")
    public ResponseEntity<?> getForo(@PathVariable Long id) {
        ApiResponse<?> r = service.getCategoriaById(id);
        return ResponseEntity.status(r.getEstado()).body(r.getRespuesta());
    }
    
}
