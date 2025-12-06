# Análisis del Sistema VetCare Pro
## Autor: alan camilo romero - Ficha 3228973B
## Fecha: 05/12/2025
## Resumen del Análisis
El sistema VetCare Pro es un software de gestión para clínicas veterinarias que integra conceptos avanzados de POO. El análisis se centra en la estructura de clases, relaciones y funcionalidades clave.

## Objetivos principales: 
Facilitar el registro de mascotas, agendamiento de citas con límite diario, búsquedas rápidas, actualizaciones, eliminaciones y generación de estadísticas/recursos.
### Usuarios: 
Recepcionistas y veterinarios.
### Beneficios: 
Reduce errores manuales, mejora la eficiencia con búsquedas O(1) y controles de validación.
## Desafíos resueltos: 
Manejo de herencia polimórfica para diferentes tipos de animales, excepciones para errores de negocio y colecciones para datos dinámicos.
Mejoras futuras: Integración con base de datos SQL y exportación de reportes a PDF.

## Análisis de Requerimientos

### Funcionales: 
CRUD para animales, filtros por dueño/tipo, estadísticas de costos, límite de citas (12/día).
### No funcionales: 
Código encapsulado, robusto contra entradas inválidas, escalable con colecciones genéricas.
### Restricciones: 
Sin persistencia externa (memoria RAM), máximo 12 citas por día para evitar sobrecarga.

## Análisis de Clases Principales

### Animal (abstracta): 
Representa mascotas con atributos comunes y métodos abstractos para polimorfismo.
### Subclases (Perro, Gato, Ave): 
Heredan de Animal, sobrescriben costos y tipos.
### Dueno:  
Entidad asociada a animales, con validación de teléfono.
### ClinicaService: 
Servicio central con colecciones (List y Map), CRUD, filtros y estadísticas.
### Excepciones: 
Personalizadas para errores específicos del dominio.
### Main: 
Punto de entrada con menú interactivo y manejo de entradas.