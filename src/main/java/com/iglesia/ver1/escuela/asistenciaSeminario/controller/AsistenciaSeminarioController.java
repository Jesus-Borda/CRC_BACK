package com.iglesia.ver1.escuela.asistenciaSeminario.controller;

import com.iglesia.ver1.escuela.asistenciaSeminario.dto.AsistenciaSeminarioRequestDTO;
import com.iglesia.ver1.escuela.asistenciaSeminario.dto.AsistenciaSeminarioResponseDTO;
import com.iglesia.ver1.escuela.asistenciaSeminario.model.AsistenciaSeminario;
import com.iglesia.ver1.escuela.asistenciaSeminario.service.AsistenciaSeminarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/escuela/AsistenciaSeminario")
public class AsistenciaSeminarioController {
    @Autowired
    private AsistenciaSeminarioService asistenciaSeminarioService;
    //-------------------------------METODOS-------------------------------
    //------------------------------CREAR
    @PostMapping("/crearAsisteciaSeminario")
    public AsistenciaSeminarioResponseDTO crearAsistenciaSeminario (@RequestBody AsistenciaSeminarioRequestDTO dto){return  asistenciaSeminarioService.guardarAsistenciaSeminario(dto);}
    //------------------------------LISTAR
    @GetMapping("/listarAsistenciaSeminario")
    public List<AsistenciaSeminarioResponseDTO> listarAsistenciaSeminario () {return asistenciaSeminarioService.listarAsistenciaSeminario();}
    @GetMapping("/buscarAsistenciaSeminario/{id}")
    public AsistenciaSeminarioResponseDTO buscarAsistenciaSemianrioPorId (@PathVariable Integer id){
        return asistenciaSeminarioService.getAsistenciaSeminario(id)
                .orElseThrow(()-> new RuntimeException("Asistencia a seminario no encontrada"));
    }
    @GetMapping("/buscarAsistenciaSeminario/estudiante/{idEstudiante}")
    public ResponseEntity<List<AsistenciaSeminarioResponseDTO>> getAsistenciasPorEstudiante(
            @PathVariable Long idEstudiante) {
        return ResponseEntity.ok(asistenciaSeminarioService.getAsistenciasPorEstudiante(idEstudiante));
    }
    //------------------------------ACTUALIZAR
    @PostMapping("/actualizarAsistenciaSeminario/{id}")
    public AsistenciaSeminarioResponseDTO actualizarAsistenciaSeminario (@PathVariable Integer id , @RequestBody AsistenciaSeminarioRequestDTO dto){
        return asistenciaSeminarioService.actualizarAsistenciaSeminario(id.longValue(), dto);
    }
    //------------------------------ELIMINAR
    @DeleteMapping("/eliminarAsistenciaSeminario/{id}")
    public  void eliminarAsistenciaSeminario (@PathVariable Integer id){
        AsistenciaSeminarioResponseDTO asistenciaSeminarioResponse = asistenciaSeminarioService.getAsistenciaSeminario(id)
                .orElseThrow(()->new RuntimeException(""));
        asistenciaSeminarioService.eliminarAsistenciaSeminario(id);
    }

}
