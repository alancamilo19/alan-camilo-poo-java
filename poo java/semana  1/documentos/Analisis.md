# Análisis Orientado a Objetos - Clínica Veterinaria VetCare

**Estudiante:** Alan Camilo Romero Giraldo  
**Ficha:** 3228973B  
**Semana:** 01 - Introducción al Paradigma Orientado a Objetos

---

## 1. Identificación del Dominio

**Nombre del negocio:** Clínica Veterinaria "VetCare"  
**Tipo:** Servicio de salud veterinaria  
**Ubicación:** Bogotá, Localidad de Usaquén  
**Descripción:** VetCare es una clínica veterinaria especializada en el cuidado integral de mascotas (perros, gatos, aves y animales pequeños). Ofrece servicios de consulta general, vacunación, cirugía, hospitalización y peluquería. La clínica cuenta con 8 empleados y atiende aproximadamente 40 mascotas al día.

---

## 2. Objetos Identificados

### Objeto Principal: Mascota

**¿Qué es?**  
Representa a una mascota (perro, gato, ave u otro animal) que es paciente de la clínica veterinaria. Es el objeto central del negocio ya que todas las operaciones giran en torno al cuidado de las mascotas.

**Atributos identificados:**
- `nombre`: String - Nombre propio de la mascota (ej: "Max", "Luna")
- `especie`: String - Tipo de animal (Perro, Gato, Ave, Conejo, etc.)
- `edad`: int - Edad de la mascota en años completos
- `peso`: double - Peso actual de la mascota en kilogramos
- `vacunado`: boolean - Estado de vacunación (true = vacunado, false = sin vacunar)

**Métodos identificados:**
- `mostrarInformacion()`: Imprime en consola todos los datos de la mascota de forma organizada
- `calcularCostoConsulta()`: Calcula el costo de una consulta veterinaria según el peso y estado de vacunación
- `esCachorro()`: Determina si la mascota es cachorro/cría (menor a 2 años)
- `registrarVacunacion()`: Marca la mascota como vacunada y registra el evento
- `actualizarPeso(double nuevoPeso)`: Actualiza el peso de la mascota y muestra la diferencia

---

### Objeto Secundario: Veterinario

**¿Qué es?**  
Representa a un profesional veterinario que trabaja en la clínica VetCare. Es quien proporciona los servicios médicos a las mascotas.

**Atributos identificados:**
- `nombre`: String - Nombre completo del veterinario
- `especialidad`: String - Área de especialización (Cirugía, Medicina General, Dermatología)
- `licenciaProfesional`: String - Número de licencia profesional única
- `mascotasAtendidas`: int - Contador de mascotas atendidas

**Métodos identificados:**
- `mostrarDatos()`: Imprime la información profesional del veterinario
- `atenderMascota(Mascota mascota)`: Registra la atención de una mascota
- `esCirujano()`: Verifica si el veterinario es especialista en cirugía
- `calcularSalario()`: Calcula el salario mensual con bonificaciones según especialidad y productividad

---

## 3. Relación entre Objetos

**Tipo de relación:** Asociación (uso/dependencia)

**Descripción:**  
Un **Veterinario** atiende a una **Mascota**. Esta es una relación de servicio donde:

- Un veterinario puede atender múltiples mascotas durante su jornada laboral
- Una mascota puede ser atendida por diferentes veterinarios según la especialidad requerida
- El método `atenderMascota(Mascota mascota)` establece esta conexión, donde el veterinario recibe como parámetro el objeto Mascota que va a atender

**Ejemplo concreto:**
```java
Veterinario vet1 = new Veterinario("María González", "Cirugía", "LIC-2018-4532");
Mascota mascota1 = new Mascota("Max", "Perro", 3, 25.5);

// El veterinario atiende a la mascota
vet1.atenderMascota(mascota1);
```

Esta relación es fundamental en el dominio porque representa la operación principal del negocio: la prestación del servicio veterinario.

---

## 4. Justificación del Diseño

### ¿Por qué elegí estos objetos?

Elegí **Mascota** y **Veterinario** porque son los dos actores principales en una clínica veterinaria:

1. **Mascota** es el objeto central porque:
   - Es el "cliente" del servicio (aunque su dueño sea quien paga)
   - Toda la operación del negocio gira en torno a su cuidado
   - Necesita almacenar información médica vital

2. **Veterinario** es esencial porque:
   - Es quien proporciona el servicio profesional
   - Diferentes veterinarios tienen diferentes especialidades
   - La clínica necesita gestionar su equipo médico

### ¿Por qué estos atributos son importantes?

**Para Mascota:**
- **nombre**: Identificación única de la mascota (no usar solo ID es más humano)
- **especie**: Determina el tipo de tratamiento y especialista necesario
- **edad**: Crucial para dosificación de medicamentos y diagnósticos
- **peso**: Necesario para calcular dosis, anestesia, costo de procedimientos
- **vacunado**: Importante para control sanitario y políticas de descuento

**Para Veterinario:**
- **nombre**: Identificación del profesional para reportes y facturación
- **especialidad**: Define qué casos puede atender (cirugías, medicina general, etc.)
- **licenciaProfesional**: Requerimiento legal para validar credenciales
- **mascotasAtendidas**: Métrica de productividad para bonos y evaluación

### ¿Por qué estos métodos son necesarios?

**Métodos de Mascota:**
- `mostrarInformacion()`: Genera informes y fichas médicas
- `calcularCostoConsulta()`: Automatiza la facturación según características
- `esCachorro()`: Permite aplicar protocolos específicos para crías
- `registrarVacunacion()`: Mantiene registro sanitario actualizado
- `actualizarPeso()`: Control de salud, detecta cambios importantes

**Métodos de Veterinario:**
- `mostrarDatos()`: Información para pacientes y administración
- `atenderMascota()`: Registra la operación principal del negocio
- `esCirujano()`: Filtra veterinarios para procedimientos especializados
- `calcularSalario()`: Automatiza la nómina con incentivos

---

## 5. Comparación: POO vs Programación Estructurada

### Sin POO (Estructurado):

En programación estructurada, tendríamos que usar **arrays paralelos** o **estructuras separadas**:

```java
// Variables separadas para mascotas
String[] nombresMascotas = new String[100];
String[] especies = new String[100];
int[] edades = new int[100];
double[] pesos = new double[100];
boolean[] vacunados = new boolean[100];
int totalMascotas = 0;

// Variables separadas para veterinarios
String[] nombresVets = new String[10];
String[] especialidades = new String[10];
String[] licencias = new String[10];
int[] mascotasAtendidas = new int[10];
int totalVets = 0;

// Funciones sueltas
void mostrarInfoMascota(int indice) { ... }
double calcularCosto(int indice) { ... }
void atenderMascota(int indiceVet, int indiceMascota) { ... }
```

**Problemas:**
1. Datos dispersos en múltiples arrays
2. Difícil mantener sincronización entre arrays
3. Funciones desconectadas de los datos
4. Código difícil de mantener y expandir
5. Riesgo de errores al pasar índices incorrectos

### Con POO:

```java
Mascota max = new Mascota("Max", "Perro", 3, 25.5);
Veterinario vet = new Veterinario("María", "Cirugía", "LIC-2018");

max.mostrarInformacion();
double costo = max.calcularCostoConsulta();
vet.atenderMascota(max);
```

**Ventajas:**
1. Datos y comportamiento unidos en un solo objeto
2. Código más legible y natural
3. Fácil agregar nuevas mascotas o veterinarios
4. Métodos asociados directamente al objeto
5. Reutilización y mantenimiento simplificados

### Ventajas específicas en mi dominio:

1. **Encapsulación médica**: Toda la información de una mascota está contenida en un solo objeto, simulando una "ficha médica" real

2. **Escalabilidad**: Es fácil agregar nuevos atributos (ej: historial de enfermedades, alergias) sin romper el código existente

3. **Naturalidad**: El código refleja cómo funciona realmente una clínica: "El Dr. González atiende a Max" → `vet.atenderMascota(max)`

4. **Mantenimiento**: Si cambia la forma de calcular costos, solo modifico el método `calcularCostoConsulta()` en la clase Mascota

5. **Reutilización**: Puedo crear una lista de mascotas sin preocuparme por mantener múltiples arrays sincronizados

---

## 6. Diagrama de Clases (Simplificado)

```
┌─────────────────────────┐         ┌─────────────────────────┐
│       Mascota           │         │      Veterinario        │
├─────────────────────────┤         ├─────────────────────────┤
│ - nombre: String        │         │ - nombre: String        │
│ - especie: String       │         │ - especialidad: String  │
│ - edad: int             │    usa  │ - licencia: String      │
│ - peso: double          │◄────────│ - atendidas: int        │
│ - vacunado: boolean     │         │                         │
├─────────────────────────┤         ├─────────────────────────┤
│ + mostrarInformacion()  │         │ + mostrarDatos()        │
│ + calcularCostoConsulta()│         │ + atenderMascota()      │
│ + esCachorro()          │         │ + esCirujano()          │
│ + registrarVacunacion() │         │ + calcularSalario()     │
│ + actualizarPeso()      │         │                         │
└─────────────────────────┘         └─────────────────────────┘
```

**Relación:** Veterinario **usa** Mascota (el método `atenderMascota()` recibe un objeto Mascota como parámetro)

---

## 7. Reflexión Personal

### ¿Qué aprendí?

Esta primera semana me permitió entender que **POO no es solo sintaxis**, sino una forma de **modelar el mundo real en código**. En lugar de pensar en funciones que procesan datos, ahora pienso en objetos que tienen características y comportamientos propios.

### Desafíos enfrentados:

1. **Identificar los objetos correctos**: Al principio pensé en hacer clases como "Consulta" o "Cita", pero me di cuenta que Mascota y Veterinario son más fundamentales

2. **Decidir qué va en cada método**: Tuve que analizar qué operaciones son responsabilidad de cada objeto (ej: el costo lo calcula la Mascota, no el Veterinario)

3. **Mantener simplicidad**: Quise agregar muchos atributos y métodos, pero me limité a lo esencial para no complicar el diseño inicial

### Próximos pasos:

En las siguientes semanas espero aprender:
- Relaciones más complejas entre objetos
- Herencia (ej: diferentes tipos de mascotas)
- Polimorfismo para manejar distintas especies de forma genérica

---

## 8. Conclusión

La Programación Orientada a Objetos me permite modelar la Clínica Veterinaria VetCare de forma natural y organizada. Al encapsular datos y comportamiento en objetos, el código es más legible, mantenible y escalable que con programación estructurada tradicional.

Este ejercicio me ha dado las bases para construir sistemas más complejos en las próximas semanas, donde podré agregar más funcionalidades como historial médico, citas, facturación y reportes.

---

**Fecha de entrega:** Diciembre 2024  
**Versión:** 1.0