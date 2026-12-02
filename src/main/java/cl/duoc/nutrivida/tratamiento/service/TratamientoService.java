package cl.duoc.nutrivida.tratamiento.service;

import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import cl.duoc.nutrivida.servicio.model.ServicioNutricional;
import cl.duoc.nutrivida.servicio.repository.ServicioNutricionalRepository;
import cl.duoc.nutrivida.tratamiento.dto.TratamientoRequest;
import cl.duoc.nutrivida.tratamiento.model.TratamientoPaciente;
import cl.duoc.nutrivida.tratamiento.repository.TratamientoPacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TratamientoService {

    private final TratamientoPacienteRepository tratamientoRepo;
    private final PacienteRepository pacienteRepo;
    private final NutricionistaRepository nutricionistaRepo;
    private final ServicioNutricionalRepository servicioRepo;

    public List<TratamientoPaciente> listarTodos() {
        return tratamientoRepo.findAll();
    }

    public List<TratamientoPaciente> listarPorNutricionistaEmail(String email) {
        Nutricionista nutri = nutricionistaRepo.findByUsuarioEmail(email)
                .orElseThrow(() -> new RuntimeException("Nutricionista no encontrado"));
        return tratamientoRepo.findByNutricionistaId(nutri.getId());
    }

    public List<TratamientoPaciente> listarPorPacienteEmail(String email) {
        Paciente paciente = pacienteRepo.findByUsuarioEmail(email)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        return tratamientoRepo.findByPacienteId(paciente.getId());
    }

    public TratamientoPaciente crearPlan(TratamientoRequest req, String emailUsuario) {
        Paciente paciente = pacienteRepo.findById(req.getPacienteId())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        String codigoServicio = (req.getServicioCodigo() != null && !req.getServicioCodigo().isBlank())
                ? req.getServicioCodigo()
                : "PL001";

        ServicioNutricional servicio = servicioRepo.findById(codigoServicio)
                .orElseGet(() -> servicioRepo.findAll().stream().findFirst()
                        .orElseThrow(() -> new RuntimeException("No hay servicios nutricionales registrados")));

        Nutricionista nutri = nutricionistaRepo.findByUsuarioEmail(emailUsuario)
                .orElseGet(() -> nutricionistaRepo.findAll().stream().findFirst()
                        .orElseThrow(() -> new RuntimeException("No hay nutricionistas registrados")));

        TratamientoPaciente plan = new TratamientoPaciente();
        plan.setPaciente(paciente);
        plan.setServicio(servicio);
        plan.setNutricionista(nutri);
        plan.setTituloPlan(req.getTituloPlan());
        plan.setCaloriasDiarias(req.getCaloriasDiarias() != null ? req.getCaloriasDiarias() : 1850);
        plan.setObjetivo(req.getObjetivo());
        plan.setConsejoNutricionista(req.getConsejoNutricionista());
        plan.setComidasJson(req.getComidasJson());
        plan.setFechaInicio(LocalDate.now());
        plan.setFechaFin(req.getFechaFin());
        plan.setEstado(req.getEstado() != null ? req.getEstado() : "En curso");
        plan.setVasosHidratacion(0);

        return tratamientoRepo.save(plan);
    }

    public TratamientoPaciente actualizarPlan(Long id, TratamientoRequest req) {
        TratamientoPaciente plan = tratamientoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan alimenticio no encontrado"));

        if (req.getTituloPlan() != null) plan.setTituloPlan(req.getTituloPlan());
        if (req.getCaloriasDiarias() != null) plan.setCaloriasDiarias(req.getCaloriasDiarias());
        if (req.getObjetivo() != null) plan.setObjetivo(req.getObjetivo());
        if (req.getConsejoNutricionista() != null) plan.setConsejoNutricionista(req.getConsejoNutricionista());
        if (req.getComidasJson() != null) plan.setComidasJson(req.getComidasJson());
        if (req.getFechaFin() != null) plan.setFechaFin(req.getFechaFin());
        if (req.getEstado() != null) plan.setEstado(req.getEstado());

        return tratamientoRepo.save(plan);
    }

    public TratamientoPaciente actualizarHidratacion(Long id, Integer vasos) {
        TratamientoPaciente plan = tratamientoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan alimenticio no encontrado"));
        plan.setVasosHidratacion(Math.max(0, Math.min(8, vasos)));
        return tratamientoRepo.save(plan);
    }

    public void eliminarPlan(Long id) {
        if (!tratamientoRepo.existsById(id)) {
            throw new RuntimeException("Plan alimenticio no encontrado");
        }
        tratamientoRepo.deleteById(id);
    }
}