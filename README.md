# Tarea 3. Validador de registros y modelado de entidades

## Flujo del programa
1. Se crea un arreglo de objetos RegistroSensor.
2. Se llenan 6 registros de prueba.
3. Por cada registro se llama a validar().
4. Se imprime si es VALIDO o INVALIDO.
5. Al final se cuenta cuántos fueron válidos.

## Como se ejecuta
En IntelliJ: Run > Run ValidadorRegistros

## Que resultados esperar
- Registros 1 y 2: VALIDO
- Registro 3: INVALIDO por temperatura 150
- Registro 4: INVALIDO por humedad -10
- Registro 5: INVALIDO por tipo X
- Registro 6: INVALIDO por ubicacion faltante
- Final: Total validos: 2 de 6