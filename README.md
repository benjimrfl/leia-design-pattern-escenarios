# leia-design-pattern-scenarios

Fuente de los escenarios de código Java usados por los ejercicios de patrones de diseño
del TFM de Benjamín Maureira sobre LEIA (`/Users/benji/Desktop/TFM-dev/CLAUDE.md`).

## Estructura

```
<patrón>/<número de escenario>/<Clase>.java
```

Por ejemplo, `adapter/3/WeatherSensor.java` es una de las clases del tercer escenario
del patrón Adapter. Cada carpeta numerada contiene todas las clases/interfaces/enums
que conforman ese escenario completo.

- 11 patrones: adapter, bridge, builder, composite, decorator, facade, factory,
  observer, prototype, state, strategy.
- 4 escenarios por patrón (numerados 1-4): los escenarios 1 y 2 de cada patrón
  vienen del TFG original; los escenarios 3 y 4 se generaron después como
  variantes adicionales (ver IMP-11 en el CLAUDE.md del proyecto).

## Cómo se consume

El widget de árbol de proyecto / editor de código del Workbench de LEIA construye
el ejercicio del alumno a partir de esta estructura: dado un patrón fijo (elegido
por el instructor al crear la LEIA) y un número de escenario (sorteado una vez al
empezar la sesión del alumno, entre 1 y 4), se listan y traen los ficheros de
`<patrón>/<número>/` directamente desde este repo — sin pasar por el JSON que se
usaba antes.

El patrón esperado (`expected_result` que compara el evaluador automático) no vive
aquí — lo fija quien crea la LEIA en el Designer, ya que es el mismo
independientemente de qué uno de los 4 escenarios le toque al alumno.
