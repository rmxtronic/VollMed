package med.vol.api.service;
import jakarta.transaction.Transactional;
import med.vol.api.medico.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    // 🔹 Inyección por constructor (Spring lo detecta automáticamente)
    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    @Transactional
    public Medico registrar(DatosRegistroMedico datosRegistroMedico) {
        Medico medico = new Medico(datosRegistroMedico);
        return medicoRepository.save(medico);
    }

    public Page<DatosListadoMedico> listar(Pageable paginacion) {
        return medicoRepository.findAll(paginacion)
                .map(DatosListadoMedico::new);
    }

    @Transactional
    public Medico actualizar(Long id, DatosActualizarMedico datos) {
        Medico medico = medicoRepository.getReferenceById(id);
        medico.actualizarDatos(datos);
        return medico;
    }

    @Transactional
    public void eliminar(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));
        medicoRepository.delete(medico);
    }
}