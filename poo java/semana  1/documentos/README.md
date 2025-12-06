# Semana 01 - Introducción al Paradigma Orientado a Objetos

**Estudiante:** Alan Camilo Romero Giraldo  
**Ficha:** 3228973B  
**Dominio:** Clínica Veterinaria "VetCare"

---

## 📋 Descripción del Proyecto

Sistema básico de gestión para la Clínica Veterinaria VetCare ubicada en Usaquén, Bogotá. Este proyecto implementa dos clases fundamentales (Mascota y Veterinario) que representan los objetos principales del dominio.

### Contexto del Negocio
VetCare es una clínica veterinaria que ofrece:
- Consulta general
- Vacunación
- Cirugía
- Hospitalización
- Peluquería

**Capacidad:** 8 empleados, ~40 mascotas atendidas diariamente

---

## 📦 Estructura del Proyecto

```
semana-01/
├── README.md              # Este archivo
├── ANALISIS.md           # Documento de análisis del diseño
├── Mascota.java          # Clase principal del dominio
├── Veterinario.java      # Clase secundaria relacionada
└── Main.java             # Programa de demostración
```

---

## 🎯 Objetivos Cumplidos

### ✅ Ejercicio 1: Clase Principal (30 puntos)
**Archivo:** `Mascota.java`

- ✅ 5 atributos: nombre, especie, edad, peso, vacunado
- ✅ Tipos variados: String, int, double, boolean
- ✅ 5 métodos funcionales
- ✅ Constructor que inicializa atributos
- ✅ Getters y setters

**Métodos implementados:**
1. `mostrarInformacion()` - Imprime ficha completa
2. `calcularCostoConsulta()` - Calcula precio según peso y estado
3. `esCachorro()` - Determina si es menor de 2 años
4. `registrarVacunacion()` - Marca como vacunado
5. `actualizarPeso()` - Actualiza peso y muestra cambio

---

### ✅ Ejercicio 2: Clase Secundaria (25 puntos)
**Archivo:** `Veterinario.java`

- ✅ 4 atributos: nombre, especialidad, licencia, mascotasAtendidas
- ✅ 4 métodos funcionales
- ✅ Relación clara con Mascota (método `atenderMascota()`)

**Métodos implementados:**
1. `mostrarDatos()` - Imprime información profesional
2. `atenderMascota(Mascota)` - Registra atención a mascota
3. `esCirujano()` - Verifica especialidad en cirugía
4. `calcularSalario()` - Calcula salario con bonificaciones

---

### ✅ Ejercicio 3: Programa de Demostración (20 puntos)
**Archivo:** `Main.java`

- ✅ Crea 2 objetos Mascota
- ✅ Crea 2 objetos Veterinario
- ✅ Demuestra TODOS los métodos
- ✅ Salida clara y organizada

**Funcionalidades demostradas:**
- Registro de mascotas
- Visualización de información
- Cálculo de costos
- Proceso de vacunación
- Control de peso
- Atención veterinaria
- Verificación de especialidades
- Cálculo de salarios

---

### ✅ Ejercicio 4: Documento de Análisis (25 puntos)
**Archivo:** `ANALISIS.md`

- ✅ Identificación del dominio
- ✅ Descripción de objetos y sus atributos
- ✅ Justificación de métodos
- ✅ Relación entre clases
- ✅ Comparación POO vs Estructurado
- ✅ Diagrama de clases
- ✅ Reflexión personal

---

## 🚀 Cómo Ejecutar

### Requisitos
- Java JDK 8 o superior
- Terminal o IDE (Eclipse, IntelliJ, VS Code)

### Compilación

```bash
# Opción 1: Compilar todos los archivos
javac *.java

# Opción 2: Compilar individualmente
javac Mascota.java
javac Veterinario.java
javac Main.java
```

### Ejecución

```bash
java Main
```

---

## 📊 Salida Esperada

El programa genera una salida organizada en secciones:

```
╔═══════════════════════════════════════════════╗
║   CLÍNICA VETERINARIA VETCARE - SISTEMA       ║
║   Localidad de Usaquén - Bogotá               ║
╚═══════════════════════════════════════════════╝

═══ REGISTRO DE MASCOTAS ═══

╔════════════════════════════════════╗
║      FICHA DE MASCOTA - VETCARE    ║
╚════════════════════════════════════╝
Nombre    : Max
Especie   : Perro
Edad      : 3 año(s)
Peso      : 25.5 kg
Estado    : ⚠ SIN VACUNAR
════════════════════════════════════

[... más salida ...]

✓ Vacunación registrada para Max

--- Costos Actualizados (con descuento por vacunación) ---
Max: $117,000
Luna: $72,000

[... resumen final ...]

¡Sistema VetCare funcionando correctamente! 🐾
```

---

## 🎓 Conceptos de POO Aplicados

### 1. **Clase y Objeto**
```java
// Clase = Plantilla
public class Mascota { ... }

// Objeto = Instancia concreta
Mascota max = new Mascota("Max", "Perro", 3, 25.5);
```

### 2. **Atributos (Estado)**
```java
private String nombre;
private int edad;
private double peso;
```

### 3. **Métodos (Comportamiento)**
```java
public void mostrarInformacion() { ... }
public double calcularCostoConsulta() { ... }
```

### 4. **Encapsulación**
```java
private String nombre;  // Atributo privado

public String getNombre() {  // Acceso controlado
    return nombre;
}
```

### 5. **Constructor**
```java
public Mascota(String nombre, String especie, int edad, double peso) {
    this.nombre = nombre;
    this.especie = especie;
    this.edad = edad;
    this.peso = peso;
    this.vacunado = false;
}
```

---

## 💡 Decisiones de Diseño Importantes

### ¿Por qué Mascota calcula su propio costo?
Porque el costo depende de los atributos de la mascota (peso, estado de vacunación). Es responsabilidad de la mascota conocer su información y calcular su costo.

### ¿Por qué Veterinario recibe Mascota como parámetro?
Para establecer la relación "Veterinario atiende a Mascota". El veterinario necesita conocer información de la mascota para registrar la atención.

### ¿Por qué usar boolean para vacunado?
Es un estado binario (sí/no), perfecto para boolean. Facilita validaciones y condicionales.

---

## 🔍 Análisis de Complejidad

### Métodos con Lógica de Negocio

**`calcularCostoConsulta()`**
```java
double costoBase = 80000.0;

// Recargo por tamaño
if (peso > 30) costoBase += 30000;      // Grande
else if (peso > 15) costoBase += 15000; // Mediano

// Descuento por fidelidad
if (vacunado) costoBase *= 0.9; // 10% descuento

return costoBase;
```

**`calcularSalario()`**
```java
double salarioBase = 4500000.0;

// Bonificación por especialidad
if (esCirujano()) salarioBase += 1500000;

// Bonificación por productividad
int bono = (mascotasAtendidas / 50) * 200000;

return salarioBase + bono;
```

---

## 📈 Métricas del Código

| Métrica | Valor |
|---------|-------|
| Clases totales | 3 |
| Métodos totales | 13 |
| Atributos totales | 9 |
| Líneas de código | ~250 |
| Objetos creados | 4 |

---

## ✅ Checklist de Cumplimiento

### Requisitos Técnicos
- [x] Mascota.java con 5+ atributos
- [x] Mascota.java con 4+ métodos
- [x] Veterinario.java con 4+ atributos
- [x] Veterinario.java con 3+ métodos
- [x] Main.java crea 2+ objetos de cada clase
- [x] Main.java demuestra todos los métodos
- [x] ANALISIS.md completo
- [x] Código compila sin errores
- [x] Código ejecuta sin excepciones

### Convenciones de Código
- [x] Nombres de clases en PascalCase
- [x] Nombres de métodos en camelCase
- [x] Atributos privados
- [x] Código bien indentado
- [x] Comentarios descriptivos
- [x] Salida formateada

---

## 🐛 Problemas Conocidos

Ninguno. El código compila y ejecuta correctamente.

---

## 🔮 Próximas Mejoras (Semana 02+)

1. **Clase Dueño/Cliente** - Quien paga por el servicio
2. **Clase Cita** - Sistema de agendamiento
3. **Historial Médico** - Lista de consultas anteriores
4. **Facturación** - Generación de facturas
5. **Inventario** - Control de medicamentos

---

## 📚 Referencias

- Documentación oficial de Java: https://docs.oracle.com/javase/
- Apuntes del curso de Programación Orientada a Objetos
- Análisis del dominio de clínicas veterinarias

---

## 👨‍💻 Autor

**Alan Camilo Romero Giraldo**  
Ficha: 3228973B  
Bootcamp: Programación Orientada a Objetos  
Fecha: Diciembre 2024

---

## 📄 Licencia

Este proyecto es parte de un ejercicio académico.

---

**¡Gracias por revisar el proyecto! 🐾**