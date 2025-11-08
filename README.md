## TP2 - Descubriendo Afinidades Musicales (UNGS)

Proyecto en Java con arquitectura MVC que agrupa usuarios según sus afinidades musicales.

### ¿Cómo funciona?
**Súper simple:** El algoritmo agrupa a los usuarios parecidos y separa a los muy diferentes usando el algoritmo de Kruskal para encontrar el Árbol Generador Mínimo (MST) y dividir en dos grupos.

**Ejemplo:**
- Ana: le gusta tango y folclore (5,5,1,1)
- Carlos: le gusta tango y folclore (4,4,2,2) 
- Beatriz: le gusta rock y urbano (1,1,5,5)

**Resultado:**
- Grupo 1: Ana, Carlos (les gusta tango/folclore)
- Grupo 2: Beatriz (le gusta rock/urbano)

**En resumen:** "Agrupa a los parecidos juntos y separa a los muy diferentes"

### Arquitectura

El proyecto sigue el patrón **MVC (Modelo-Vista-Controlador)**:

- **Modelo** (`tp2.modelo`): Clases de dominio (Usuario, Similaridad, Agrupador)
- **Vista** (`tp2.vista`): Interfaz gráfica (VentanaPrincipal)
- **Controlador** (`tp2.controlador`): Coordina la interacción entre vista y modelo
- **Negocio** (`tp2.negocio`): Lógica de negocio (ServicioUsuarios)
- **Grafos** (`tp2.modelo.grafo`): Algoritmos genéricos de grafos (Grafo, Arista, Kruskal, ConjuntosDisjuntos)

### Características

- ✅ **Interfaz gráfica** 
- ✅ **Arquitectura MVC** 
- ✅ **Algoritmos de grafos desacoplados** 
- ✅ **Tests unitarios** 


#### Importar en Eclipse

1. **Abrir Eclipse**
2. **File → Import → Maven → Existing Maven Projects**
3. Seleccionar la carpeta raíz del proyecto (`D:\Tp 2` o la ruta donde esté)
4. Asegurarse de que el proyecto esté marcado y hacer clic en **Finish**
5. Eclipse detectará automáticamente la estructura Maven y configurará el proyecto
6. Si hay problemas con el JDK:
   - **Project → Properties → Java Build Path → Libraries**
   - Verificar que esté configurado Java 17 (o la versión correcta)
   - Si no, **Project → Properties → Java Compiler** y configurar el nivel de compilación a 17
   - También verificar en **Project → Properties → Project Facets** que Java esté en versión 17



