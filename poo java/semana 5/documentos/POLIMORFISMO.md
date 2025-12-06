# POLIMORFISMO - Semana 05
**Autor:** alan camilo romero - Ficha 3228973B

## Sobrecarga (Overloading)
En ClinicaService:
- buscarMascota(String nombre)
- buscarMascota(Class<?> tipo)
- buscarMascota(double pesoMinimo)

## Sobrescritura (Overriding)
- obtenerDescripcion() en Perro y Gato
- aplicarDescuentoFrecuente() con lógica diferente

## Polimorfismo dinámico
List<Animal> pacientes → se llama método correcto según tipo real