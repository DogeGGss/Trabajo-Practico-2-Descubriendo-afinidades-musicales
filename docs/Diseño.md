## Diseño y decisiones (versión simple)

### Arquitectura
- MVC mínimo: `modelo`, `controlador`, `vista`.
- Sin Observer ni interfaces avanzadas.

### Algoritmo
1. Armo grafo completo con peso `similaridad(i,j)`.
2. MST con Kruskal.
3. Saco la arista más pesada del MST.
4. Las dos componentes son los grupos.

### ¿Cómo funciona el agrupamiento?
**Súper simple:** El algoritmo agrupa a los usuarios parecidos y separa a los muy diferentes.

**Ejemplo:**
- Ana: le gusta tango y folclore (5,5,1,1)
- Carlos: le gusta tango y folclore (4,4,2,2) 
- Beatriz: le gusta rock y urbano (1,1,5,5)

**El algoritmo ve:**
- Ana y Carlos: parecidos (les gusta lo mismo: tango/folclore)
- Beatriz: muy diferente (le gusta rock/urbano, no tango/folclore)

**Resultado:**
- Grupo 1: Ana, Carlos (los parecidos)
- Grupo 2: Beatriz (la diferente)

**En resumen:** "Agrupa a los parecidos juntos y separa a los muy diferentes"

### Tests
- Tests simples para `Similaridad` y `Agrupador`.



### Modelo: clases
- Usuario: entidad con nombre y cuatro intereses (tango, folclore, rock, urbano) en rango 1..5.
- Similaridad: función estática `entre(a,b)` que suma diferencias absolutas de los cuatro intereses.
- Arista: representa conexión entre dos usuarios con un `peso` (la similaridad). Comparable por peso.
- GrafoCompleto: construye todas las aristas posibles entre usuarios con su peso de similaridad.
- Kruskal: calcula el MST del grafo ordenando aristas por peso y uniendo sin formar ciclos (Union-Find interno).
- Agrupador: usa `GrafoCompleto` + `Kruskal` para obtener MST, remueve la arista más pesada y devuelve las dos componentes como grupos.