# Clase `Area` en Java (`Juego`)

Clase modelo en Java dentro del paquete `Juego` que representa un área rectangular definida por su centro (`cx`, `cy`), ancho y alto, con validación de dimensiones positivas y detección de colisiones AABB frente a otra instancia de `Area`.

## Tecnologías
- Java

## Estructura del proyecto
```text
├── Juego/
│   └── Area.java
└── README.md
```
## Funcionamiento
- Constructores y encapsulamiento: Define cx, cy, ancho y alto como private int con getters y setters; el constructor por defecto inicializa (0, 0) con ancho y alto 1, mientras que setAncho y setAlto lanzan IllegalArgumentException si reciben valores menores o iguales a 0.
- Detectar colisiones:Calcula los bordes izquierdo, derecho, superior e inferior de ambas áreas a partir del centro y la mitad del ancho/alto, devolviendo false si están separadas y true si se superponen.
- Salida: Imprime en consola las coordenadas del centro y las dimensiones actuales del área.

## Ejecución
- Clona o descarga el repositorio.
- Coloca Area.java dentro de una carpeta llamada Juego
- Asegúrate de tener un archivo main o arnés de pruebas que invoque las funciones del módulo.

## Autor
Angel Kenneth Sánchez Sandoval
