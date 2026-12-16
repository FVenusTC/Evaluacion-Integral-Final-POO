# Evaluación Integral Final – Programación Orientada a Objetos

**Institución:** ISIL  
**Curso:** Programación Orientada a Objetos  
**Proyecto:** Sistema de Gestión de Productos, Clientes y Ventas (SGPCV)

## 1. Descripción del proyecto

El proyecto consiste en desarrollar una aplicación en Java que permita gestionar productos, clientes y ventas mediante una interfaz de consola, aplicando los conocimientos adquiridos durante el curso de Programación Orientada a Objetos.

## 2. Objetivos

- Aplicar clases, objetos, atributos, constructores y métodos.
- Implementar estructuras selectivas y repetitivas.
- Aplicar encapsulamiento, herencia y polimorfismo.
- Utilizar las clases nativas Math y String.
- Implementar validaciones de datos.
- Gestionar información mediante arreglos temporales.
- Aplicar el trabajo colaborativo mediante Git y GitHub.

## 3. Integrantes y responsabilidades

| Integrante | Responsabilidad | Carpeta |
|---|---|---|
| Gaspar Araujo, Donny | Modelado de clases y objetos | src/modelo |
| Torres Condori, Flor de Venus | Menú de consola y validaciones | src/vista |
| Durand Quispe, Khate | Operaciones y reglas de negocio | src/servicio |
| Marticorena Colan, Fabriccio  | Almacenamiento temporal | src/datos |

## 4. Funcionalidades

- Registrar productos.
- Listar productos.
- Buscar productos por nombre.
- Registrar clientes.
- Buscar clientes por documento.
- Registrar ventas.
- Listar ventas.
- Validar datos ingresados.
- Controlar disponibilidad de stock.
- Calcular el importe total de las ventas.

## 5. Tecnologías utilizadas

- Java.
- Visual Studio Code.
- Git.
- GitHub.
- Arreglos de Java.

## 6. Estructura del proyecto

- src/modelo: clases y entidades.
- src/vista: interfaz de consola.
- src/servicio: operaciones y reglas de negocio.
- src/datos: almacenamiento temporal.
- capturas: evidencias de funcionamiento.

## 5. Desarrollo individual de los integrantes

### 5.1. Integrante 1 – Donny

**Módulo: Clases y modelo del sistema**

**Responsabilidades asignadas:**

- Crear la clase abstracta Registro.
- Implementar las clases Producto y Cliente.
- Implementar las clases DetalleVenta y Venta.
- Aplicar encapsulamiento mediante atributos privados.
- Implementar constructores, getters y setters.
- Aplicar herencia, sobrescritura y polimorfismo.
- Implementar validaciones de los atributos.

**Archivos asignados:**

- `src/modelo/Registro.java`
- `src/modelo/Producto.java`
- `src/modelo/Cliente.java`
- `src/modelo/DetalleVenta.java`
- `src/modelo/Venta.java`

**Conceptos aplicados:**

Clases, objetos, encapsulamiento, herencia, clases abstractas y polimorfismo.

**Descripción del desarrollo:**



**Evidencias de funcionamiento:**



**Conclusión individual:**


---

### 5.2. Integrante 2 – Torres Condori, Flor de Venus

**Módulo: Menú y comunicación con el usuario**

**Responsabilidades asignadas:**

- Implementar el menú principal del sistema.
- Crear el punto de inicio de la aplicación.
- Implementar el ingreso y salida de datos mediante consola.
- Validar campos de texto obligatorios.
- Validar entradas numéricas.
- Implementar el manejo de excepciones.
- Utilizar estructuras selectivas y repetitivas.
- Conectar el menú con la capa de servicios.
- Realizar pruebas de funcionamiento de la interfaz.

**Archivos asignados:**

- `src/vista/Main.java`
- `src/vista/MenuConsola.java`
- `src/vista/EntradaConsola.java`

**Conceptos aplicados:**

- Clases y objetos.
- Encapsulamiento.
- Scanner.
- Clase String.
- Estructura do-while.
- Estructura switch.
- Estructura if.
- Estructura for.
- Manejo de excepciones mediante try-catch.

**Descripción del desarrollo:**

El módulo de interfaz de consola tiene como objetivo facilitar la comunicación entre el usuario y el sistema. Se implementará un menú interactivo que permita acceder a las funcionalidades de gestión de productos, clientes y ventas.

Asimismo, se incorporarán validaciones para controlar el ingreso de datos incorrectos y evitar interrupciones durante la ejecución del programa.

**Evidencias de funcionamiento:**

#### Evidencia 01. Ejecución del menú principal

Se demuestra la compilación y ejecución correcta del
módulo de interfaz de consola, mostrando las opciones
de gestión de productos, clientes y ventas.

![Menu principal](capturas/flor/05-menu-principal.png)

#### Evidencia 02. Validación de opciones incorrectas

Se comprueba que el sistema rechaza opciones fuera
del rango permitido y entradas no numéricas mediante
estructuras condicionales y manejo de excepciones,
sin interrumpir la ejecución del programa.

![Validacion de opciones](capturas/flor/06-opcion-invalida.png)

#### Evidencia 03. Validación de campos vacíos

Se demuestra el uso de los métodos trim() e isEmpty()
de la clase String para validar campos obligatorios
y solicitar nuevamente el ingreso de información.

![Validacion de campos vacios](capturas/flor/07-campo-vacio.png)

#### Evidencia 04. Validación de precios y stock

Se verifica que el sistema rechaza precios negativos
y cantidades de stock fuera del rango permitido,
solicitando nuevamente los datos hasta que sean válidos.

![Validacion de precios y stock](capturas/flor/08-precio-invalido.png)

#### Evidencia 05. Ingreso de datos del producto

Se realizó una prueba ingresando los siguientes datos:

- Producto: Mouse inalámbrico.
- Precio: S/ 45.00.
- Stock: 10 unidades.

El módulo valida y recibe correctamente los datos
del producto, quedando pendiente su almacenamiento
mediante la integración con la capa de servicios.

![Ingreso de producto](capturas/flor/09-registro-producto.png)

#### Evidencia 06. Ingreso de datos del cliente

Se demuestra el funcionamiento de la interfaz
para solicitar y validar los datos obligatorios
del cliente, utilizando Scanner y métodos de
la clase String.

![Ingreso de cliente](capturas/flor/10-registro-cliente.png)

#### Evidencia 07. Ingreso de datos de una venta

Se implementó el ingreso de información para
una venta mediante arreglos y estructuras
repetitivas for.

El módulo permite solicitar el documento del
cliente, los nombres de los productos y las
cantidades requeridas.

El procesamiento de la venta queda pendiente
de integración con ServicioSistema.java.

![Ingreso de venta](capturas/flor/11-registro-venta.png)

#### Evidencia 08. Salida del sistema

Se comprueba el cierre correcto de la aplicación
mediante la opción cero, finalizando la estructura
repetitiva do-while y cerrando el objeto Scanner.

![Salida del sistema](capturas/flor/12-salida.png)


**Conclusión individual:**

Mediante el desarrollo del módulo de interfaz de consola, logré aplicar los conocimientos adquiridos durante el curso de Programación Orientada a Objetos, utilizando clases, objetos, encapsulamiento, métodos, estructuras selectivas y repetitivas, arreglos y manejo de excepciones.

La implementación de validaciones permite controlar el ingreso de datos incorrectos, evitando interrupciones durante la ejecución del programa.

Asimismo, la separación de responsabilidades en las clases Main, MenuConsola y EntradaConsola facilita el mantenimiento del código y su posterior integración con los módulos desarrollados por los demás integrantes del equipo.

### 5.3. Integrante 3 – Khate

**Módulo: Operaciones, arreglos y ventas**

**Responsabilidades asignadas:**

- Implementar las operaciones de registro de productos.
- Implementar el registro de clientes.
- Realizar búsquedas de productos por nombre.
- Ordenar productos alfabéticamente.
- Implementar el registro de ventas.
- Validar la disponibilidad de stock.
- Calcular subtotales y totales.
- Aplicar Math.round para el redondeo de importes.
- Actualizar el stock después de cada venta.
- Conectar las operaciones con la base de datos temporal.

**Archivos asignados:**

- `src/servicio/ServicioSistema.java`

**Conceptos aplicados:**

Arreglos, estructuras de control, String, Math, métodos y reglas de negocio.

**Descripción del desarrollo:**



**Evidencias de funcionamiento:**



**Conclusión individual:**



---

### 5.4. Integrante 4 – Nombre del compañero

**Módulo: Base de datos temporal mediante arreglos**

**Responsabilidades asignadas:**

- Implementar la clase BaseDatosTemporal.
- Crear arreglos para almacenar productos, clientes y ventas.
- Implementar contadores de registros.
- Controlar la capacidad de los arreglos.
- Implementar métodos de almacenamiento y recuperación de datos.
- Implementar métodos de búsqueda.
- Integrar el almacenamiento con la capa de servicios.

**Archivos asignados:**

- `src/datos/BaseDatosTemporal.java`

**Conceptos aplicados:**

Arreglos, objetos, encapsulamiento, métodos, estructuras repetitivas y almacenamiento temporal.

**Descripción del desarrollo:**



**Evidencias de funcionamiento:**


**Conclusión individual:**



---

## 6. Estructura del proyecto

| Carpeta | Descripción |
|---|---|
| src/modelo | Clases y entidades del sistema |
| src/vista | Interfaz de consola y validaciones |
| src/servicio | Operaciones y reglas de negocio |
| src/datos | Almacenamiento temporal |
| capturas/donny | Evidencias del integrante 1 |
| capturas/flor | Evidencias del integrante 2 |
| capturas/khate | Evidencias del integrante 3 |
| capturas/integrante4 | Evidencias del integrante 4 |

## 7. Compilación y ejecución

Una vez integrados todos los módulos, ejecutar los siguientes comandos desde Git Bash:

`javac -d out src/modelo/*.java src/datos/*.java src/servicio/*.java src/vista/*.java`

`java -cp out vista.Main`

## 8. Pruebas de funcionamiento e integración

## 8. Pruebas de funcionamiento e integración

| Prueba | Resultado esperado | Estado |
|---|---|---|
| Ejecución del menú | Visualización de las opciones | Completado |
| Validación de opciones | Rechazo de opciones incorrectas | Completado |
| Validación de campos vacíos | Solicitud de un nuevo dato | Completado |
| Validación de precios y cantidades | Rechazo de valores incorrectos | Completado |
| Ingreso de datos del producto | Recepción de datos válidos | Completado |
| Ingreso de datos del cliente | Recepción de datos válidos | Completado |
| Ingreso de datos de una venta | Recepción de productos y cantidades | Completado |
| Salida del sistema | Cierre correcto del programa | Completado |
| Registro y almacenamiento de productos | Producto almacenado correctamente | Pendiente de integración |
| Búsqueda de productos | Producto encontrado | Pendiente de integración |
| Registro y almacenamiento de clientes | Cliente almacenado correctamente | Pendiente de integración |
| Procesamiento de ventas | Venta registrada correctamente | Pendiente de integración |
| Stock insuficiente | Mensaje de advertencia | Pendiente de integración |


## 9. Almacenamiento de datos

La versión propuesta por el equipo utiliza arreglos para almacenar temporalmente los productos, clientes y ventas durante la ejecución del sistema.

Los datos se eliminan al finalizar la ejecución. La aceptación de este mecanismo como alternativa a JDBC o JPA deberá confirmarse con el docente.


## 10. Video de exposición grupal

**Enlace de YouTube:** 

## 11. Repositorio

 
