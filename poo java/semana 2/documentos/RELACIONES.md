# RELACIONES ENTRE CLASES - Semana 02
**Autor:** alan camilo romero - Ficha 3228973B  
**Dominio:** Clínica Veterinaria VetCare

## Relaciones identificadas
1. Dueño → Mascota (1 a muchas)  
   Un dueño puede tener varias mascotas
2. Mascota → Cita (1 a muchas)  
   Una mascota puede tener varias citas
3. Veterinario → Cita (1 a muchas)  
   Un veterinario atiende varias citas
4. Cita → Mascota, Veterinario, Dueño (asociación)

## Justificación
- Un dueño registra varias mascotas
- Cada mascota tiene historial de citas
- Los veterinarios atienden múltiples citas diarias
- Cada cita vincula mascota, dueño y veterinario