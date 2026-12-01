package cl.redpatrimonial.backend.seeder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import cl.redpatrimonial.backend.model.Aviso;
import cl.redpatrimonial.backend.model.Evento;
import cl.redpatrimonial.backend.model.Guia;
import cl.redpatrimonial.backend.model.GuiaVoluntario;
import cl.redpatrimonial.backend.model.Lugar;
import cl.redpatrimonial.backend.model.Ruta;
import cl.redpatrimonial.backend.model.Salida;
import cl.redpatrimonial.backend.model.Solicitud;
import cl.redpatrimonial.backend.model.Usuario;
import cl.redpatrimonial.backend.repository.AvisoRepository;
import cl.redpatrimonial.backend.repository.EventoRepository;
import cl.redpatrimonial.backend.repository.GuiaRepository;
import cl.redpatrimonial.backend.repository.GuiaVoluntarioRepository;
import cl.redpatrimonial.backend.repository.LugarRepository;
import cl.redpatrimonial.backend.repository.RutaRepository;
import cl.redpatrimonial.backend.repository.SalidaRepository;
import cl.redpatrimonial.backend.repository.SolicitudRepository;
import cl.redpatrimonial.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class DatosSeeder implements CommandLineRunner {

    private final LugarRepository lugarRepository;
    private final EventoRepository eventoRepository;
    private final RutaRepository rutaRepository;
    private final GuiaRepository guiaRepository;
    private final UsuarioRepository usuarioRepository;
    private final SalidaRepository salidaRepository;
    private final SolicitudRepository solicitudRepository;
    private final GuiaVoluntarioRepository guiaVoluntarioRepository;
    private final AvisoRepository avisoRepository;
    private final PasswordEncoder passwordEncoder;

    private static final String MAIL_ENCARGADO = "cr.gaticao@admin.cl";

    private void sembrarEncargado() {
        if (!usuarioRepository.existsByMail(MAIL_ENCARGADO)) {
            usuarioRepository.save(Usuario.builder()
                    .nombre("Encargado Santa Clara")
                    .mail(MAIL_ENCARGADO)
                    .rol("ENCARGADO")
                    .pass(passwordEncoder.encode("123"))
                    .build());
            log.info("Seeder: usuario encargado creado");
        }
    }

    private void sembrarSalidas() {
        if (salidaRepository.count() > 0) {
            return;
        }
        salidaRepository.saveAll(List.of(
                salida("Ruta Patrimonio Sur", "Colegio Ejemplo N° 1 (ficticio)", "Jue 08 oct", "10:00", 32, "7° básico",
                        "2 estudiantes en silla de ruedas: se requiere acceso universal.", true, "Confirmada", 1.0, "Guía voluntario #07 asignado"),
                salida("Ruta Iglesias de Maipú", "Colegio Ejemplo N° 1 (ficticio)", "Vie 09 oct", "09:30", 28, "1° medio",
                        "", false, "Pendiente", 0.66, "2 de 3 recintos confirmados"),
                salida("Ruta Campanarios de Adobe", "Colegio Ejemplo N° 2 (ficticio)", "Vie 06 nov", "10:00", 40, "4° básico",
                        "", true, "Esperando guía", 0.9, "Recintos confirmados · falta guía"),
                salida("Ruta Patrimonio Sur", "Colegio Ejemplo N° 1 (ficticio)", "Mar 15 sep", "10:00", 30, "6° básico",
                        "", false, "Realizada", 1.0, "Salida realizada")));
        log.info("Seeder: {} salidas", salidaRepository.count());
    }

    private void sembrarSolicitudes() {
        if (solicitudRepository.count() > 0) {
            return;
        }
        solicitudRepository.saveAll(List.of(
                solicitud("Colegio Ejemplo N° 1", 32, "Jue 08 oct", "10:30", "Ruta Patrimonio Sur", "Pendiente"),
                solicitud("Colegio Ejemplo N° 1", 28, "Vie 09 oct", "09:30", "Ruta Iglesias de Maipú", "Pendiente"),
                solicitud("Colegio Ejemplo N° 2", 40, "Vie 06 nov", "10:00", "Ruta Campanarios de Adobe", "Aceptada")));
        log.info("Seeder: {} solicitudes", solicitudRepository.count());
    }

    private void sembrarVoluntarios() {
        if (guiaVoluntarioRepository.count() > 0) {
            return;
        }
        guiaVoluntarioRepository.saveAll(List.of(
                voluntario("G7", "Guía voluntario #07", "Sáb y dom · mañana", "Disponible"),
                voluntario("G3", "Guía voluntario #03", "Asignado: jue 08 oct", "Asignado"),
                voluntario("G12", "Guía voluntario #12", "Fines de semana · tarde", "Disponible"),
                voluntario("G5", "Guía voluntario #05", "Sin disponibilidad este mes", "No disponible")));
        log.info("Seeder: {} guías voluntarios", guiaVoluntarioRepository.count());
    }

    private Salida salida(String ruta, String establecimiento, String fecha, String hora, int estudiantes, String nivel,
                          String accesibilidad, boolean guia, String estado, double progreso, String detalle) {
        return Salida.builder()
                .ruta(ruta)
                .establecimiento(establecimiento)
                .fecha(fecha)
                .hora(hora)
                .estudiantes(estudiantes)
                .nivel(nivel)
                .accesibilidad(accesibilidad)
                .guia(guia)
                .estado(estado)
                .progreso(progreso)
                .detalle(detalle)
                .build();
    }

    private Solicitud solicitud(String colegio, int estudiantes, String fecha, String hora, String ruta, String estado) {
        return Solicitud.builder()
                .colegio(colegio)
                .estudiantes(estudiantes)
                .fecha(fecha)
                .hora(hora)
                .ruta(ruta)
                .estado(estado)
                .build();
    }

    private GuiaVoluntario voluntario(String codigo, String nombre, String detalle, String estado) {
        return GuiaVoluntario.builder()
                .codigo(codigo)
                .nombre(nombre)
                .detalle(detalle)
                .estado(estado)
                .build();
    }

    @Override
    public void run(String... args) {
        sembrarEncargado();
        sembrarSalidas();
        sembrarSolicitudes();
        sembrarVoluntarios();

        if (lugarRepository.count() > 0) {
            log.info("Seeder omitido: la base de datos ya contiene información");
            completarDatosNuevos();
            return;
        }

        Lugar santaClara = lugarRepository.save(Lugar.builder()
                .nombre("Parroquia Santa Clara del Valle")
                .comuna("San Bernardo")
                .direccion("Av. Ejemplo 1234, San Bernardo (dirección ficticia)")
                .abierto(true)
                .resumenHorario("Hoy hasta 19:00 · Apertura especial 16–18 h")
                .historia("Levantada a comienzos del siglo XX por la comunidad rural del sector, conserva un campanario de adobe y un retablo tallado por artesanos locales. Texto ficticio para el prototipo.")
                .anio("1912")
                .estilo("Neocolonial")
                .horarios(new ArrayList<>(List.of("Lunes a viernes: 09:00–19:00", "Sábado: 10:00–20:00", "Domingo y festivos: 09:00–14:00")))
                .guias(new ArrayList<>(List.of("María Pérez · Español e inglés", "Tomás Rojas · Español")))
                .build());

        Lugar museo = lugarRepository.save(Lugar.builder()
                .nombre("Museo Diocesano Sur")
                .comuna("La Florida")
                .direccion("Calle Ficticia 450, La Florida (dirección ficticia)")
                .abierto(true)
                .resumenHorario("Hoy 10:00–18:00")
                .historia("Reúne imágenes, textiles y objetos litúrgicos de las parroquias del sur de Santiago. Texto ficticio para el prototipo.")
                .anio("1978")
                .estilo("Moderno")
                .horarios(new ArrayList<>(List.of("Martes a sábado: 10:00–18:00", "Domingo: 11:00–15:00", "Lunes: cerrado")))
                .guias(new ArrayList<>(List.of("Camila Soto · Español e inglés")))
                .build());

        Lugar capilla = lugarRepository.save(Lugar.builder()
                .nombre("Capilla San Rafael")
                .comuna("Maipú")
                .direccion("Pasaje Ejemplo 88, Maipú (dirección ficticia)")
                .abierto(false)
                .resumenHorario("Hoy abre 15:00–17:00 (horario especial)")
                .historia("Pequeña capilla de barrio, construida por los vecinos y recordada por sus fiestas patronales. Texto ficticio para el prototipo.")
                .anio("1935")
                .estilo("Colonial")
                .horarios(new ArrayList<>(List.of("Sábado y domingo: 10:00–13:00", "Días de fiesta: según aviso")))
                .guias(new ArrayList<>(List.of("Pedro Lagos · Español")))
                .build());

        Lugar buenPastor = lugarRepository.save(Lugar.builder()
                .nombre("Templo del Buen Pastor")
                .comuna("Puente Alto")
                .direccion("Av. Imaginaria 900, Puente Alto (dirección ficticia)")
                .abierto(true)
                .resumenHorario("Hoy hasta 18:00")
                .historia("Templo con campanarios de adobe que han resistido varios terremotos. Texto ficticio para el prototipo.")
                .anio("1889")
                .estilo("Colonial")
                .horarios(new ArrayList<>(List.of("Lunes a sábado: 09:00–18:00", "Domingo: 08:00–13:00")))
                .guias(new ArrayList<>(List.of("Ana Fuentes · Español", "Luis Vega · Español e inglés", "Rosa Díaz · Español")))
                .build());

        eventoRepository.saveAll(List.of(
                evento("Sábado 31 de octubre", "31", "OCT", "Concierto de música sacra", "19:30", "1,2 km", santaClara),
                evento("Sábado 31 de octubre", "31", "OCT", "Exposición: Arte colonial en la periferia", "10:00–18:00", "6,8 km", museo),
                evento("Domingo 01 de noviembre", "01", "NOV", "Misa de Todos los Santos", "11:00", "9,1 km", capilla),
                evento("Domingo 01 de noviembre", "01", "NOV", "Visita guiada: campanarios de adobe", "16:00", "12 km", buenPastor),
                evento("Lunes 02 de noviembre", "02", "NOV", "Misa de difuntos", "12:00", "1,2 km", santaClara),
                evento("Lunes 02 de noviembre", "02", "NOV", "Taller de restauración de retablos", "15:00", "6,8 km", museo)));

        rutaRepository.saveAll(List.of(
                Ruta.builder()
                        .nombre("Ruta colonial del sur")
                        .paradas(new ArrayList<>(List.of(santaClara, museo, buenPastor)))
                        .guia(false)
                        .build(),
                Ruta.builder()
                        .nombre("Patrimonio de barrio")
                        .paradas(new ArrayList<>(List.of(capilla, santaClara)))
                        .guia(true)
                        .build()));

        guiaRepository.saveAll(List.of(
                guia("GUIA-001", "María Pérez", "Recorre la parroquia y explica su historia y su campanario de adobe", "Guía senior", "Parroquia Santa Clara del Valle"),
                guia("GUIA-002", "Camila Soto", "Guía las visitas del museo y las exposiciones de arte colonial", "Guía voluntaria", "Museo Diocesano Sur"),
                guia("GUIA-003", "Pedro Lagos", "Acompaña a grupos pequeños y cuenta la historia de las fiestas patronales", "Guía aprendiz", "Capilla San Rafael"),
                guia("GUIA-004", "Ana Fuentes", "Coordina a los guías y organiza las visitas de colegios", "Coordinadora de guías", "Templo del Buen Pastor")));

        usuarioRepository.save(Usuario.builder()
                .nombre("Usuario Demo")
                .mail("demo@ejemplo.cl")
                .pass(passwordEncoder.encode("demo1234"))
                .build());

        log.info("======================================");
        log.info("Seeder ejecutado:");
        log.info("  {} lugares", lugarRepository.count());
        log.info("  {} eventos", eventoRepository.count());
        log.info("  {} rutas", rutaRepository.count());
        log.info("  {} guías", guiaRepository.count());
        log.info("  {} usuario demo (demo@ejemplo.cl)", usuarioRepository.count());
        log.info("======================================");

        completarDatosNuevos();
    }

    // COMPLETA LAS COLUMNAS NUEVAS (rol, estado) Y EL PRIMER AVISO
    // ddl-auto=update agrega las columnas vacias en una base que ya existia, por eso se rellenan aqui
    private void completarDatosNuevos() {
        Lugar santaClara = lugarRepository.findFirstByNombre("Parroquia Santa Clara del Valle").orElse(null);

        for (Usuario usuario : usuarioRepository.findAll()) {
            if (usuario.getRol() == null) {
                usuario.setRol(MAIL_ENCARGADO.equals(usuario.getMail()) ? "ENCARGADO" : "TURISTA");
            }
            if ("ENCARGADO".equals(usuario.getRol()) && usuario.getLugar() == null) {
                usuario.setLugar(santaClara);
            }
            usuarioRepository.save(usuario);
        }

        for (Lugar lugar : lugarRepository.findAll()) {
            if (lugar.getEstado() == null) {
                lugar.setEstado(lugar.isAbierto() ? "Abierto" : "Cerrado");
                lugarRepository.save(lugar);
            }
        }

        if (avisoRepository.count() == 0) {
            lugarRepository.findFirstByNombre("Capilla San Rafael").ifPresent(capilla ->
                    avisoRepository.save(Aviso.builder()
                            .texto("Capilla San Rafael abrirá hoy en horario especial de 15:00 a 17:00.")
                            .fecha(LocalDateTime.now())
                            .lugar(capilla)
                            .build()));
        }
        log.info("Seeder: roles, estados y avisos completos ({} avisos)", avisoRepository.count());
    }

    private Evento evento(String fecha, String dia, String mes, String titulo, String hora, String distancia, Lugar lugar) {
        return Evento.builder()
                .fecha(fecha)
                .dia(dia)
                .mes(mes)
                .titulo(titulo)
                .hora(hora)
                .distancia(distancia)
                .lugar(lugar)
                .build();
    }

    private Guia guia(String codigo, String nombre, String funcion, String rango, String recinto) {
        return Guia.builder()
                .codigo(codigo)
                .nombre(nombre)
                .funcion(funcion)
                .rango(rango)
                .recinto(recinto)
                .build();
    }
}
