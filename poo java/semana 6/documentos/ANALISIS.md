# ANÁLISIS SEMANA 06 - Abstracción e Interfaces
**Autor:** alan camilo romero - Ficha 3228973B

## Clase Abstracta: Animal
- Comparte estado común (nombre, edad, peso)
- Métodos abstractos: calcularCostoConsulta(), obtenerTipo()

## Interfaces
- Vacunable → Perro, Gato, Ave
- Desparasitable → Perro, Gato
- Esterilizable → Gato (herencia múltiple)

## SOLID aplicado
- OCP: fácil agregar nuevas especies
- LSP: cualquier Animal sustituye a otro
- ISP: interfaces pequeñas y específicas