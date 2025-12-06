# Proyecto Final: Sistema de Gestión de Clínica Veterinaria VetCare Pro

## Informacion del Estudiante

| Campo       | Valor                     |
|-------------|---------------------------|
| **Nombre**  | alan camilo romero        |
| **Ficha**   | 3228973B                  |
| **Dominio** | Clínica Veterinaria       |
| **Fecha**   | 05/12/2025                |

---

## Descripcion del Sistema

**VetCare Pro** es un sistema completo de gestión para clínicas veterinarias que permite registrar pacientes (perros, gatos y aves), agendar citas con límite diario, buscar información de forma instantánea, generar reportes y estadísticas de recaudación.

El sistema resuelve problemas reales como: pérdida de historiales, citas duplicadas, dificultad para encontrar pacientes rápidamente y falta de control sobre el cupo diario. Está diseñado para recepcionistas y veterinarios que necesitan un sistema rápido, seguro y fácil de usar sin depender de papel.

---

## Arquitectura del Proyecto

### Diagrama de Clases

![alt text](jLJDhjj45DxxAOx2WbkrgTHs0KJ1gd6S42atYPA0nF9avbndn7YEcHa7AFIfsB7jYp7n99VOa0iInGl_VESx_z_uhVDeVLFfv5FuyhzV8SfadiqssNq6amBoHROjjZ24RujTdcqAM6zMuIlSlolotGgcysMs23vPuzcEO8979ODzgiG1uSthrvz_yTcRhpvIPKcDudii2GQ2gvT7yW8jlQnOakO1V39fB_Wb0S2zynQ51w7HESYCgb2t5e2.png)

### Estructura de Paquetes

| Paquete        | Contenido                        | Clases                                   |
|----------------|----------------------------------|------------------------------------------|
| `modelo`       | Entidades del negocio            | Animal, Perro, Gato, Ave, Dueno          |
| `servicio`     | Lógica de negocio y colecciones  | ClinicaService                           |
| `excepciones`  | Excepciones propias del dominio  | CitaNoDisponibleException, MascotaNoRegistradaException, TratamientoInvalidoException |

---

## Aplicacion de Conceptos POO

### Encapsulación
- Todos los atributos son `private` o `protected`
- Validaciones implementadas:
  1. Nombre de mascota obligatorio
  2. Edad ≥ 0 y peso > 0
  3. Teléfono de dueño con 10 dígitos
  4. Cupo máximo de 12 citas diarias

### Herencia

| Clase Padre | Clases Hijas         | Atributos Heredados             |
|-------------|----------------------|---------------------------------|
| `Animal`    | `Perro`, `Gato`, `Ave` | nombre, edad, raza, peso, dueno |

### Polimorfismo

**Sobrescritura (@Override):**
- `calcularCostoConsulta()` en Perro, Gato y Ave
- `obtenerTipo()` en cada subclase

**Sobrecarga:** No se usó directamente, pero se aplicó lógica condicional por tipo

**Colecciones polimórficas:**
- `List<Animal>` que contiene Perro, Gato y Ave
- `for-each` llama al método correcto según el tipo real del objeto

### Abstracción

| Tipo             | Nombre    | Implementaciones           |
|------------------|-----------|----------------------------|
| Clase abstracta  | `Animal`  | Perro, Gato, Ave           |

### Excepciones Personalizadas

| Excepción                        | Tipo    | Cuándo se lanza                          |
|----------------------------------|---------|-------------------------------------------|
| `CitaNoDisponibleException`      | Checked | Al exceder 12 citas diarias               |
| `MascotaNoRegistradaException`   | Checked | Al buscar un paciente que no existe       |
| `TratamientoInvalidoException`   | Checked | Al intentar tratar animal > 200kg         |

### Colecciones

| Colección            | Tipo                          | Propósito                              |
|----------------------|-------------------------------|----------------------------------------|
| `citas`              | `List<Animal>`                | Mantener orden cronológico             |
| `porNombre`          | `Map<String, Animal>`         | Búsqueda O(1) por nombre               |
| `porTipo`            | `Map<String, List<Animal>>`   | Reportes y filtros por tipo de animal  |

---

## Funcionalidades del Sistema

MENÚ PRINCIPAL
---


Agendar nueva cita
Buscar paciente por nombre
Listar todos los pacientes
Actualizar peso de paciente
Eliminar paciente
Filtrar por dueño
Ver estadísticas del día
Reporte por tipo de animal
Consulta más costosa
Salir

text### Funcionalidades implementadas
- CRUD completo (Crear, Leer, Actualizar, Eliminar)
- Búsqueda instantánea por nombre (HashMap)
- Límite de 12 citas diarias con excepción
- Filtros por dueño y tipo
- Estadísticas: total recaudado, promedio, cita más costosa
- Entrada robusta (no se cae con datos inválidos)
- Asociación dueño → mascota

---

## Como Ejecutar

```bash
cd proyecto-final/src
javac com/vetcare/**/*.java com/vetcare/*.java
java com.vetcare.Main

Reflexion Personal
Desafío más grande: Hacer que el menú no se rompiera con entradas inválidas
Aprendizaje clave: El poder de las colecciones + excepciones para sistemas reales
Si tuviera más tiempo: Agregaría persistencia en archivos JSON y login de usuarios