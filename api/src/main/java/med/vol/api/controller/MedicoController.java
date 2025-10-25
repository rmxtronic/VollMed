package med.vol.api.controller;

import jakarta.validation.Valid;
import med.vol.api.medico.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired//Para hacer injeccion de dependencias pero no es recomendada. Esto se deberia hacer un setter
    private MedicoRepository medicoRepository;

    @PostMapping
    public void registrarMedico(@RequestBody @Valid DatosRegistroMedico datosRegistroMedico) {
        System.out.println(datosRegistroMedico);
        medicoRepository.save(new Medico(datosRegistroMedico));
    }

    @GetMapping
//    public List<DatosListadoMedico> listarMedicos() {
//    return medicoRepository.findAll().stream().map(DatosListadoMedico::new).toList();

    public Page<DatosListadoMedico> listadoMedicos(@PageableDefault(size = 2) Pageable paginacion) {
        return medicoRepository.findAll(paginacion)
                .map(DatosListadoMedico::new);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DatosListadoMedico> actualizarMedico(
            @PathVariable Long id,
            @RequestBody DatosActualizarMedico datos) {

        Medico medicoExistente = medicoRepository.getReferenceById(id);
        medicoExistente.actualizarDatos(datos);

        return ResponseEntity.ok(new DatosListadoMedico(medicoExistente));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminarMedico(@PathVariable Long id) {
        // Verificar si el médico existe antes de eliminar
        var medico = medicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));

        medicoRepository.delete(medico);
        return ResponseEntity.noContent().build();  // HTTP 204 sin contenido
    }
}

