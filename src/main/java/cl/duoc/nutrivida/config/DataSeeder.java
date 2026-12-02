package cl.duoc.nutrivida.config;

import cl.duoc.nutrivida.nutricionista.model.Nutricionista;
import cl.duoc.nutrivida.nutricionista.repository.NutricionistaRepository;
import cl.duoc.nutrivida.paciente.model.Paciente;
import cl.duoc.nutrivida.paciente.repository.PacienteRepository;
import cl.duoc.nutrivida.servicio.model.ServicioNutricional;
import cl.duoc.nutrivida.servicio.repository.ServicioNutricionalRepository;
import cl.duoc.nutrivida.usuario.model.Usuario;
import cl.duoc.nutrivida.usuario.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initData(
            ServicioNutricionalRepository servicioRepo,
            UsuarioRepository usuarioRepo,
            NutricionistaRepository nutricionistaRepo,
            PacienteRepository pacienteRepo,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (servicioRepo.count() == 0) {
                servicioRepo.saveAll(List.of(
                    new ServicioNutricional("CN001", "Consulta", "Primera consulta nutricional", "50 min", "Presencial", "Nutricionista", 35000, "Evaluación inicial: anamnesis, antropometría completa y diseño del primer plan alimenticio."),
                    new ServicioNutricional("CN002", "Consulta", "Control nutricional (seguimiento)", "30 min", "Presencial", "Nutricionista", 25000, "Seguimiento mensual: medición de indicadores y ajuste del plan vigente."),
                    new ServicioNutricional("CN003", "Consulta", "Control nutricional quincenal", "30 min", "Presencial", "Nutricionista", 22000, "Seguimiento intensivo cada 15 días. Recomendado en los primeros 2 meses."),
                    new ServicioNutricional("CN004", "Consulta", "Teleconsulta nutricional", "30 min", "Online (video)", "Nutricionista", 20000, "Consulta de seguimiento vía videollamada. Requiere contar con consulta presencial previa."),
                    new ServicioNutricional("CN005", "Consulta", "Consulta de urgencia / reagendada", "30 min", "Presencial", "Nutricionista", 28000, "Para pacientes que requieren atención fuera de su control habitual."),
                    new ServicioNutricional("PL001", "Plan especializado", "Plan pérdida de peso (1 mes)", "—", "Presencial", "Nutricionista", 65000, "Incluye primera consulta + 1 control quincenal + plan alimenticio personalizado + seguimiento por WhatsApp."),
                    new ServicioNutricional("PL002", "Plan especializado", "Plan pérdida de peso (3 meses)", "—", "Presencial", "Nutricionista", 170000, "Incluye primera consulta + 5 controles + 3 planes mensuales + seguimiento continuo."),
                    new ServicioNutricional("PL003", "Plan especializado", "Plan nutrición deportiva (1 mes)", "—", "Presencial", "Nutricionista", 70000, "Para deportistas y personas con actividad física frecuente. Cálculo de requerimientos energéticos y proteicos."),
                    new ServicioNutricional("PL004", "Plan especializado", "Plan control diabetes / hipertensión", "—", "Presencial", "Nutricionista", 75000, "Plan adaptado para patologías metabólicas. Coordinación con médico tratante si aplica."),
                    new ServicioNutricional("PL005", "Plan especializado", "Plan alimentación vegetariana/vegana", "—", "Presencial", "Nutricionista", 68000, "Diseñado para garantizar aporte adecuado de proteínas, hierro, vitamina B12 y calcio sin productos animales."),
                    new ServicioNutricional("PL006", "Plan especializado", "Plan alimentación infantil (2-12 años)", "—", "Presencial", "Nutricionista", 65000, "Evaluación nutricional pediátrica y diseño de plan adaptado a la etapa de desarrollo del niño."),
                    new ServicioNutricional("EV001", "Evaluación", "Antropometría completa", "20 min", "Presencial", "Nutricionista", 18000, "Peso, talla, IMC, circunferencia de cintura, cadera, brazo y % de grasa corporal con bioimpedanciometría."),
                    new ServicioNutricional("EV002", "Evaluación", "Bioimpedanciometría", "15 min", "Presencial", "Nutricionista", 12000, "Medición de composición corporal: masa grasa, masa muscular, agua corporal y edad metabólica."),
                    new ServicioNutricional("EV003", "Evaluación", "Encuesta de hábitos alimentarios", "20 min", "Presencial", "Nutricionista", 10000, "Análisis del patrón alimentario actual. Identificación de déficit y excesos nutricionales."),
                    new ServicioNutricional("EV004", "Evaluación", "Análisis de exámenes de laboratorio", "20 min", "Presencial", "Nutricionista", 15000, "Interpretación de hemograma, perfil bioquímico y lipídico en contexto nutricional."),
                    new ServicioNutricional("TG001", "Taller grupal", "Taller de alimentación saludable", "90 min", "Presencial (grupo)", "Nutricionista", 15000, "Máx. 10 personas. Conceptos básicos de alimentación equilibrada y lectura de etiquetas."),
                    new ServicioNutricional("TG002", "Taller grupal", "Taller de cocina nutritiva", "120 min", "Presencial (grupo)", "Nutricionista", 20000, "Preparación de recetas saludables. Incluye degustación. Máx. 8 personas."),
                    new ServicioNutricional("TG003", "Taller grupal", "Taller nutrición para deportistas", "90 min", "Presencial (grupo)", "Nutricionista", 18000, "Hidratación, nutrición pre y post entrenamiento, suplementación básica. Máx. 12 personas.")
                ));
                System.out.println("✅ Catálogo de servicios inicializado con 18 registros.");
            }

            if (usuarioRepo.count() == 0) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setEmail("admin@nutrivida.cl");
                admin.setPasswordHash(passwordEncoder.encode("admin123"));
                admin.setRol("Administrador");
                admin.setActivo(true);

                Usuario nutri = new Usuario();
                nutri.setUsername("camila");
                nutri.setEmail("camila@nutrivida.cl");
                nutri.setPasswordHash(passwordEncoder.encode("camila123"));
                nutri.setRol("Nutricionista");
                nutri.setActivo(true);

                Usuario pacienteUser = new Usuario();
                pacienteUser.setUsername("paciente");
                pacienteUser.setEmail("paciente@nutrivida.cl");
                pacienteUser.setPasswordHash(passwordEncoder.encode("paciente123"));
                pacienteUser.setRol("Paciente");
                pacienteUser.setActivo(true);

                usuarioRepo.saveAll(List.of(admin, nutri, pacienteUser));

                Nutricionista perfilNutri = new Nutricionista();
                perfilNutri.setUsuario(nutri);
                perfilNutri.setNombre("Camila");
                perfilNutri.setApellido("Muñoz");
                perfilNutri.setFechaContratacion(LocalDate.of(2023, 3, 4));
                nutricionistaRepo.save(perfilNutri);

                Paciente perfilPaciente = new Paciente();
                perfilPaciente.setUsuario(pacienteUser);
                perfilPaciente.setNombre("Valentina");
                perfilPaciente.setApellido("Soto");
                perfilPaciente.setFechaNacimiento(LocalDate.of(1998, 5, 14));
                perfilPaciente.setObjetivoNutricional("Mejorar hábitos alimentarios y composición corporal");
                pacienteRepo.save(perfilPaciente);

                System.out.println("✅ Usuarios de prueba (Admin, Nutricionista y Paciente) creados.");
            }
        };
    }
}