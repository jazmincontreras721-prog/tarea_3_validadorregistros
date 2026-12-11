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
## Tabla comparativa de memoria / rango entre los tipos elegidos

| Tipo | ¿Primitivo u Objeto? | Tamaño / Memoria | Rango / Precisión | Uso en el programa |
|---|---|---|---|---|
| int | Primitivo | 4 bytes | -2,147,483,648 a 2,147,483,647 | id del sensor |
| double | Primitivo | 8 bytes | ~15 dígitos decimales | temperatura y humedad |
| boolean | Primitivo | 1 bit | true / false | si el sensor está activo |
| char | Primitivo | 2 bytes | 1 carácter Unicode | tipo de sensor: T, H, A |
| String | Objeto | Variable, depende del texto | Cadena de caracteres | ubicación y marca de tiempo |
| RegistroSensor | Objeto compuesto / Clase | Agrupa todos los anteriores | No tiene rango, es un registro completo | 1 registro con id, temperatura, humedad, etc. |
| RegistroSensor[] | Estructura de datos | Arreglo de 6 objetos | Guarda 6 registros | Agrupa todos los registros para validarlos |

## Casos de prueba
| Registro | Entrada | Resultado esperado |
|---|---|---|
| 1 | Temp 25.5, Hum 60.0 | VÁLIDO |
| 2 | Temp 22.0, Hum 55.5 | VÁLIDO |
| 3 | Temp 150.0 | INVÁLIDO por temperatura fuera de rango |
| 4 | Hum -10.0 | INVÁLIDO por humedad fuera de rango |
| 5 | Tipo X | INVÁLIDO por formato |
| 6 | Ubicación vacía | INVÁLIDO por dato faltante |
## Diagrama de flujo

```mermaid
flowchart TD
    A[INICIO] --> B[Crear arreglo RegistroSensor 6]
    B --> C[Llenar 6 registros]
    C --> D[Para cada registro llamar validar]
    D --> E{¿Es VALIDO?}
    E -- SI --> F[Contar como válido]
    E -- NO --> G[Mostrar motivo de inválido]
    F --> H[Imprimir resultado]
    G --> H
    H --> I[Mostrar Total validos: 2 de 6]
    I --> J[FIN]

