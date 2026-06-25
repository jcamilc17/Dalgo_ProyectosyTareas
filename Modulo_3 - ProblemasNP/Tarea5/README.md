# Vertex Cover — Tarea 5

Implementación en Java de cuatro algoritmos para el problema de **cubrimiento de vértices** (Vertex Cover).

## Requisitos

- Java 11 o superior
- No requiere compilación previa — se puede ejecutar directamente con `java`

## Uso

```bash
java VertexCover.java <archivo> <algoritmo>
```

### Algoritmos disponibles

| Argumento | Descripción |
|---|---|
| `approxCover` | Matching arbitrario: toma la primera arista, incluye sus dos vértices y descarta las aristas incidentes |
| `greedyCover` | Greedy por grado: escoge el vértice de mayor grado en cada paso |
| `montecarloCover` | Montecarlo: repite 20 iteraciones escogiendo aleatoriamente un vértice de cada arista y retorna la mejor solución |
| `exactCover` | Branch and bound: encuentra el cover óptimo usando backtracking con poda |

### Ejemplos

```bash
java VertexCover.java bipartite/bipartite_100.txt approxCover
java VertexCover.java dense/dense_1000.txt greedyCover
java VertexCover.java random/random_10000.txt montecarloCover
java VertexCover.java GrafosSmall/grafoSmall.txt exactCover
```

## Formato del archivo de entrada

Cada línea contiene una arista representada por dos enteros separados por espacios o tabs:

```
1   68
1   59
2   91
2   88
...
```

No se requiere ninguna línea de encabezado.

## Formato de la salida

El programa imprime en pantalla y genera un archivo `<nombre>_out.txt` en el mismo directorio que el archivo de entrada:

```
Vertices: [1, 3, 5, 7, ...]
Tamanio: 82
Tiempo: 1 ms
```

### Ejemplo

```
Entrada:  bipartite/bipartite_100.txt
Salida:   bipartite/bipartite_100_out.txt
```

## Estructura del proyecto

```
Tarea5/
├── VertexCover.java       # Código fuente principal
├── bipartite/
│   ├── bipartite_100.txt
│   ├── bipartite_1000.txt
│   └── bipartite_10000.txt
├── dense/
│   ├── dense_100.txt
│   ├── dense_1000.txt
│   └── dense_10000.txt
├── random/
│   ├── random_100.txt
│   ├── random_1000.txt
│   └── random_10000.txt
├── sparse/
│   ├── sparse_100.txt
│   ├── sparse_1000.txt
│   └── sparse_10000.txt
├── star/
│   ├── star_100.txt
│   ├── star_1000.txt
│   └── star_10000.txt
└── GrafosSmall/
    └── grafoSmall.txt
```

## Notas

- El algoritmo `exactCover` puede ser muy lento para grafos grandes (más de ~20 vértices) debido a la naturaleza exponencial del backtracking. Se recomienda usarlo solo con grafos pequeños.
- El algoritmo `montecarloCover` es no determinista — ejecutarlo varias veces puede dar resultados distintos.