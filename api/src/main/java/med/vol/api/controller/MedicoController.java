package med.vol.api.controller;

import jakarta.validation.Valid;
import med.vol.api.medico.*;
import med.vol.api.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService){
        this.medicoService = medicoService;
    }

    @PostMapping
    public ResponseEntity<DatosListadoMedico> registrarMedico(@RequestBody @Valid DatosRegistroMedico datosRegistroMedico) {
        Medico medico = medicoService.registrar(datosRegistroMedico);
        var datosRespuesta = new DatosListadoMedico(medico);

        // Devuelve 201 Created y la ubicación del nuevo recurso
        return ResponseEntity
                .created(URI.create("/medicos/" + medico.getId()))
                .body(datosRespuesta);
    }

    @GetMapping
//    public List<DatosListadoMedico> listarMedicos() {
//    return medicoRepository.findAll().stream().map(DatosListadoMedico::new).toList();

    public Page<DatosListadoMedico> listadoMedicos(@PageableDefault(size = 2) Pageable paginacion) {
        return medicoService.listar(paginacion);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DatosListadoMedico> actualizarMedico(
            @PathVariable Long id,
            @RequestBody DatosActualizarMedico datos) {

        Medico medicoActualizado = medicoService.actualizar(id, datos);
        return ResponseEntity.ok(new DatosListadoMedico(medicoActualizado));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminarMedico(@PathVariable Long id) {
        medicoService.eliminar(id);
        return ResponseEntity.noContent().build();  // HTTP 204 sin contenido
    }
}

