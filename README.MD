# Trabajo Práctico N° 1 - Programación Orientada a Objetos en Java

* **Materia:** Paradigmas de Programación
* **Institución:** UTN - Facultad Regional Mendoza (FRM)
* **Legajo:** 51440

---

## 📌 Descripción del Proyecto

Este proyecto implementa de manera incremental un sistema para la administración de eventos universitarios, salas, actividades académicas e inscripciones de estudiantes, aplicando los principios fundamentales del paradigma orientado a objetos en Java:

* **Encapsulamiento y modificadores de acceso:** Modelado de entidades protegidas y constructores de copia.
* **Relaciones entre objetos:**
    * **Agregación:** Asociación entre `EventoUniversitario` y `Sala`.
    * **Composición:** Gestión del ciclo de vida de `Actividad` dentro de `EventoUniversitario`.
    * **Asociación:** Vinculación de `Estudiante` con cada actividad mediante la clase intermedia `Inscripcion`.
* **Herencia y Polimorfismo:** Jerarquía con la clase abstracta `Actividad` y sus subclases concretas `Charla` y `Taller`, aplicando métodos abstractos (`calcularCostoMateriales()`, `getTipo()`) y métodos finales (`mostrarIdentificacion()`).

---

## 🚀 Estructura del Código

* `src/`
    * `Main.java`: Clase ejecutable que ejecuta la demostración ordenada de los requerimientos de los ejercicios 1, 2 y 3.
    * `EventoUniversitario.java`: Entidad principal con control de cupos, salas y cálculo de costos con 21% de impuestos.
    * `Sala.java`: Representación de espacios físicos independientes.
    * `Estudiante.java`: Registro de participantes.
    * `Inscripcion.java`: Clase asociativa que registra la fecha y estado de la inscripción.
    * `Actividad.java`: Clase base abstracta.
    * `Charla.java`: Subclase con costo de materiales gratuito ($0).
    * `Taller.java`: Subclase con costo condicional según requerimiento de notebook ($5000 o $2000).

---

## 💻 Instrucciones de Ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/DevOlmedo/PP_TP1_51440.git
```

### 2. Abrir en el IDE

1. Abrir IntelliJ IDEA.
2. Seleccionar **File > Open...** y elegir la carpeta del proyecto clonado.

### 3. Configuración del JDK

Asegurarse de tener seleccionado un JDK (versión 17 o superior) en:

**File > Project Structure > Project SDK**

### 4. Ejecutar el programa

1. Ir a la ruta `src/Main.java`.
2. Hacer clic derecho sobre el archivo.
3. Seleccionar **Run 'Main.main()'**.

---

## 📷 Salida por Consola

![Salida por Consola](assets/salida_consola.png)

---

## 🧠 Diagrama de Memoria

![Diagrama de Memoria](assets/Diagrama_De_Memoria.png)