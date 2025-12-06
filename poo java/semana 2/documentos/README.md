# Semana 02 - Relaciones entre Clases
**Autor:** alan camilo romero - Ficha 3228973B  
**Dominio:** Clínica Veterinaria VetCare

## Relaciones identificadas
- **Dueño → Mascota** (1 a muchas): Un dueño puede tener varias mascotas
- **Mascota → Cita** (1 a muchas): Una mascota tiene historial de citas
- **Veterinario → Cita** (1 a muchas): Un veterinario atiende múltiples citas
- **Cita** asocia: Mascota, Dueño y Veterinario

## Diagrama simple
Dueño 1 ----> * Mascota
Mascota 1 ----> * Cita
Veterinario 1 ----> * Cita