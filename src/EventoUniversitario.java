import java.util.ArrayList;
import java.util.List;

public class EventoUniversitario {
    // Atributos base
    private final String id;
    private String titulo;
    private double costoBase;
    private boolean gratuito;
    private static int cantidadEventos = 0;
    private Sala sala;                   // Agregación
    private List<Actividad> actividades; // Composición

    // 1. Constructor
    public EventoUniversitario(String id, String titulo, double costoBase, boolean gratuito) {
        this.id = id;
        this.titulo = titulo;
        this.costoBase = costoBase;
        this.gratuito = gratuito;
        this.actividades = new ArrayList<>();
        cantidadEventos++;
    }

    // 2. Constructor de copia
    public EventoUniversitario(EventoUniversitario otro) {
        this.id = otro.id;
        this.titulo = otro.titulo;
        this.costoBase = otro.costoBase;
        this.gratuito = otro.gratuito;
        this.sala = otro.sala;
        this.actividades = new ArrayList<>(otro.actividades);
        cantidadEventos++;
    }

    // Método para calcular el costo estimado (Actualizado para Ejercicio 3)
    public double calcularCostoEstimado() {
        if (this.gratuito) {
            return 0.0;
        }

        double costoMaterialesTotal = 0.0;
        for (Actividad act : this.actividades) {
            costoMaterialesTotal += act.calcularCostoMateriales(); // Llamada polimórfica
        }

        return (this.costoBase + costoMaterialesTotal) * 1.21;
    }

    // Agregación: Recibe una sala ya existente y la vincula
    public void asignarSala(Sala sala) {
        this.sala = sala;
    }

    // Composición: Crea y agrega Charla o Taller según el parámetro tipo
    public void crearCharla(int id, String titulo, int cupo, String disertante) {
        this.actividades.add(new Charla(id, titulo, cupo, disertante));
    }

    public void crearTaller(int id, String titulo, int cupo, boolean requiereNotebook) {
        this.actividades.add(new Taller(id, titulo, cupo, requiereNotebook));
    }

    // Método general crearActividad respetando la consigna del enunciado
    public void crearActividad(int id, String titulo, int cupo, String tipo, String disertante, boolean requiereNotebook) {
        if ("Charla".equalsIgnoreCase(tipo)) {
            this.actividades.add(new Charla(id, titulo, cupo, disertante));
        } else if ("Taller".equalsIgnoreCase(tipo)) {
            this.actividades.add(new Taller(id, titulo, cupo, requiereNotebook));
        }
    }

    // Mostrar Datos integrado con Sala, Identificación polimórfica e Inscripciones
    public void mostrarDatos() {
        System.out.println("--------------------------------------------------");
        System.out.println("ID: " + id +
                " | Título: " + titulo +
                " | Costo Base: $" + costoBase +
                " | Costo Estimado (c/impuestos): $" + String.format("%.2f", calcularCostoEstimado()) +
                " | Gratuito: " + (gratuito ? "Sí" : "No"));

        System.out.println("Sala: " + (sala != null ? sala.getNombre() + " (ID: " + sala.getId() + ")" : "Sin sala asignada"));

        System.out.println("Actividades del Evento:");
        if (actividades.isEmpty()) {
            System.out.println("  (No hay actividades registradas)");
        } else {
            for (Actividad act : actividades) {
                System.out.print("  -> ");
                act.mostrarIdentificacion(); // Método final que llama a getTipo() polimórfico
                System.out.println("     Costo de materiales: $" + act.calcularCostoMateriales());
                act.mostrarInscripciones();
            }
        }
        System.out.println("--------------------------------------------------");
    }

    // Método contador
    public static int getCantidadEventos() {
        return cantidadEventos;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public boolean isGratuito() {
        return gratuito;
    }

    public void setGratuito(boolean gratuito) {
        this.gratuito = gratuito;
    }

    public Sala getSala() {
        return sala;
    }

    public List<Actividad> getActividades() {
        return actividades;
    }
}