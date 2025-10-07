## TP2 - Descubriendo Afinidades Musicales (UNGS)

Proyecto simple en Java con MVC en español.

### ¿Cómo funciona?
**Súper simple:** El algoritmo agrupa a los usuarios parecidos y separa a los muy diferentes.

**Ejemplo:**
- Ana: le gusta tango y folclore (5,5,1,1)
- Carlos: le gusta tango y folclore (4,4,2,2) 
- Beatriz: le gusta rock y urbano (1,1,5,5)

**Resultado:**
- Grupo 1: Ana, Carlos (les gusta tango/folclore)
- Grupo 2: Beatriz (le gusta rock/urbano)

**En resumen:** "Agrupa a los parecidos juntos y separa a los muy diferentes"

### Ejecutar

```bash
mvn clean test
mvn clean package
```

### Estructura simple

- `src/main/java/tp2/modelo`: `Usuario`, `Similaridad`, `GrafoCompleto`, `Kruskal`, `Agrupador`
- `src/main/java/tp2/controlador`: `Controlador`
- `src/main/java/tp2/vista`: `Consola`
- `src/test/java/tp2`: tests básicos
- `docs/`: diseño breve

### Requisitos
- Java 17+
- Maven 3.9+


