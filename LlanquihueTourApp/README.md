# LlanquihueTourApp

Proyecto en Java para la agencia Llanquihue Tour (Semana 8 - Desarrollo Orientado a Objetos I).

En esta entrega amplié el sistema para gestionar guías turísticos, vehículos y colaboradores externos junto con los servicios turísticos de semanas anteriores. Todo se maneja a través de la interfaz `Registrable`, una colección `ArrayList` con validaciones usando `instanceof` y un menú gráfico simple hecho con `JOptionPane`.

## Estructura y clases

- **model**:
  - `Registrable`: interfaz común con el método `mostrarResumen()`.
  - `RecursoAgencia`: clase base abstracta que implementa `Registrable`.
  - `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`: subclases que heredan de `RecursoAgencia` y definen sus propios atributos.
  - `ServicioTuristico`, `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`: clases de servicios de etapas anteriores integradas a `Registrable`.
- **data**:
  - `GestorEntidades`: guarda los objetos en un `ArrayList<Registrable>`, los recorre y aplica lógica distinta según el tipo usando `instanceof`.
- **ui**:
  - `MenuGUI`: interfaz con `JOptionPane` para ingresar nuevas entidades y ver el resumen.
  - `Main`: clase principal que inicia el programa.

## Ejecución

1. Clonar o descargar el repositorio y abrir la carpeta del proyecto en IntelliJ IDEA.
2. Buscar el archivo `src/ui/Main.java`.
3. Ejecutar el método `main` para ver los datos iniciales en consola y abrir el menú gráfico.

