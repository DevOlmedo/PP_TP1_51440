import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("==================================================");
        System.out.println("                   EJERCICIO 1                    ");
        System.out.println("==================================================");

        //CONSIGNAS y RESOLUCIONES
        // a. Se creen uno o más eventos universitarios
        System.out.println("a. Creando eventos universitarios...");
        EventoUniversitario evento1 = new EventoUniversitario("EVNT-01", "Jornadas de Sistemas", 10000, false);
        EventoUniversitario evento2 = new EventoUniversitario("EVNT-02", "Charla de Ciberseguridad", 0, true);

        // b. Se cree una copia de cada evento creado utilizando el constructor de copia
        System.out.println("\nb. Creando copias con constructor de copia...");
        EventoUniversitario evento1Copia = new EventoUniversitario(evento1);
        evento1Copia.setTitulo("Jornadas de Sistemas (Turno Tarde)");
        EventoUniversitario evento2Copia = new EventoUniversitario(evento2);
        evento2Copia.setTitulo("Curso de Base de Datos");
        evento2Copia.setCostoBase(20000.0);
        evento2Copia.setGratuito(false);

        // c. Se muestren los datos de los eventos creados y su copia
        System.out.println("\nc. Mostrando datos de los eventos y sus copias:");
        System.out.println("--- Evento 1 (Original) ---");
        evento1.mostrarDatos();

        System.out.println("\n--- Evento 1 (Copia) ---");
        evento1Copia.mostrarDatos();

        System.out.println("\n--- Evento 2 (Original) ---");
        evento2.mostrarDatos();

        System.out.println("\n--- Evento 2 (Copia) ---");
        evento2Copia.mostrarDatos();

        // d. Se muestre el contador de eventos con la totalidad de eventos creados
        System.out.println("\nd. Contador de eventos:");
        System.out.println("Totalidad de eventos creados: " + EventoUniversitario.getCantidadEventos());


        System.out.println("\n==================================================");
        System.out.println("                   EJERCICIO 2                    ");
        System.out.println("==================================================");

        // a. Se construya una lista de estudiantes
        System.out.println("a. Construyendo lista de estudiantes...");
        List<Estudiante> listaEstudiantes = new ArrayList<>();
        listaEstudiantes.add(new Estudiante("51440", "Ana Pérez"));
        listaEstudiantes.add(new Estudiante("51467", "Lucas Gómez"));
        listaEstudiantes.add(new Estudiante("60441", "Martín Rossi"));
        listaEstudiantes.add(new Estudiante("50349", "Sofía Fernández"));
        System.out.println("Estudiantes cargados: " + listaEstudiantes.size());

        // b. Se construyan eventos
        System.out.println("\nb. Construyendo nuevos eventos...");
        EventoUniversitario eventoProg = new EventoUniversitario("EVNT-03", "Congreso de Programación", 15000, false);
        EventoUniversitario eventoMat = new EventoUniversitario("EVNT-04", "Taller de Álgebra", 0, true);

        // c. Se asigne una sala a cada evento
        System.out.println("\nc. Asignando salas a los eventos...");
        Sala salaAuditorio = new Sala(1, "Auditorio Principal");
        Sala salaLabRedes = new Sala(2, "Laboratorio de Redes");

        eventoProg.asignarSala(salaAuditorio);
        eventoMat.asignarSala(salaLabRedes);

        // d. Se creen actividades propias de cada evento
        System.out.println("\nd. Creando actividades propias de cada evento...");
        eventoProg.crearTaller(10, "Workshop Microservicios", 2, true);
        eventoProg.crearCharla(20, "Taller de Arquitectura Java", 30, "Ing. Romero");
        eventoMat.crearTaller(30, "Clase Práctica Matrices", 25, false);

        // e. Se inscriban estudiantes en cada actividad
        System.out.println("\ne. Inscribiendo estudiantes en las actividades...");
        eventoProg.getActividades().get(0).inscribir(listaEstudiantes.get(0)); // Ana
        eventoProg.getActividades().get(0).inscribir(listaEstudiantes.get(1)); // Lucas

        // Prueba de cupo lleno en Microservicios
        System.out.println("-> Intento de inscripción excediendo cupo:");
        eventoProg.getActividades().get(0).inscribir(listaEstudiantes.get(2)); // Martín queda afuera

        eventoProg.getActividades().get(1).inscribir(listaEstudiantes.get(2)); // Martín a Arquitectura
        eventoMat.getActividades().get(0).inscribir(listaEstudiantes.get(3));  // Sofía a Matrices

        // f. Se muestre el resumen de datos por cada evento creado
        System.out.println("\nf. Resumen de datos por cada evento creado:");
        System.out.println("--- Evento: Congreso de Programación ---");
        eventoProg.mostrarDatos();

        System.out.println("\n--- Evento: Taller de Álgebra ---");
        eventoMat.mostrarDatos();

        // g. Se muestre el total de eventos creados
        System.out.println("\ng. Total de eventos creados acumulados:");
        System.out.println("Totalidad de eventos creados: " + EventoUniversitario.getCantidadEventos());


        System.out.println("\n==================================================");
        System.out.println("                   EJERCICIO 3                    ");
        System.out.println("==================================================");

        // a. Se registren estudiantes
        System.out.println("a. Registrando estudiantes para Ejercicio 3 (Base E4)...");
        List<Estudiante> estudiantesE3 = new ArrayList<>();
        estudiantesE3.add(new Estudiante("70101", "Facundo Morales"));
        estudiantesE3.add(new Estudiante("70102", "Camila Torres"));
        estudiantesE3.add(new Estudiante("70103", "Joaquín Díaz"));

        // b. Se construyan eventos
        System.out.println("\nb. Construyendo evento con costo base...");
        EventoUniversitario eventoPoli = new EventoUniversitario("EVNT-05", "Semana de la Innovación", 20000, false);

        // c. Se asigne una sala al evento
        System.out.println("\nc. Asignando sala...");
        Sala salaMagna = new Sala(3, "Aula Magna");
        eventoPoli.asignarSala(salaMagna);

        // d. Se creen actividades del tipo Charla y Taller
        System.out.println("\nd. Creando actividades (Charla y Taller con costo)...");
        eventoPoli.crearCharla(100, "Tendencias en IA", 50, "Dra. Bianchi");
        eventoPoli.crearTaller(200, "Despliegue con Docker", 20, true); // $5000 por requerir notebook

        // e. Se inscriban estudiantes en cada actividad
        System.out.println("\ne. Inscribiendo estudiantes en las actividades...");
        // 2 inscriptos en la Charla
        eventoPoli.getActividades().get(0).inscribir(estudiantesE3.get(0)); // Facundo
        eventoPoli.getActividades().get(0).inscribir(estudiantesE3.get(1)); // Camila

        // 2 inscriptos en el Taller
        eventoPoli.getActividades().get(1).inscribir(estudiantesE3.get(1)); // Camila
        eventoPoli.getActividades().get(1).inscribir(estudiantesE3.get(2)); // Joaquín

        // f. Se muestre el resumen y se recorran las actividades de forma polimórfica
        System.out.println("\nf. Resumen del evento y de actividades:");
        eventoPoli.mostrarDatos();

        // g. Se muestre el total de eventos creados
        System.out.println("\ng. Total acumulado general de eventos creados:");
        System.out.println("Totalidad de eventos creados: " + EventoUniversitario.getCantidadEventos());
    }
}