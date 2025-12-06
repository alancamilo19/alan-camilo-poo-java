# Semana 05 - Polimorfismo (Sobrecarga y Sobrescritura)
**Autor:** alan camilo romero - Ficha 3228973B

## Sobrecarga (Overloading)
En ClinicaService:
- buscarMascota(String nombre)
- buscarMascota(Class<?> tipo)
- buscarMascota(double pesoMinimo)

## Sobrescritura (Overriding)
- obtenerDescripcion() → diferente por tipo
- aplicarDescuentoFrecuente() → lógica específica

## Demostración
Main muestra dynamic binding con List<Animal>