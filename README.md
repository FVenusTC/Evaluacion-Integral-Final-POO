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
| Durand Quispe, Kathleen Carola | Operaciones y reglas de negocio | src/servicio |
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

## 6. Desarrollo individual de los integrantes

### 6.1. Integrante 1 – Gaspar Araujo, Donny

**Módulo: Clases y modelo del sistema**

**Responsabilidades asignadas:**

- Crear la clase abstracta `Registro` e implementar `Producto` y `Cliente`.
- Implementar `DetalleVenta` y `Venta` para representar los productos vendidos y sus importes.
- Aplicar encapsulamiento, herencia, sobrescritura y polimorfismo.
- Incorporar constructores, métodos de acceso y validaciones de atributos.

**Archivos asignados:**

- [Registro.java](src/modelo/Registro.java)
- [Producto.java](src/modelo/Producto.java)
- [Cliente.java](src/modelo/Cliente.java)
- [DetalleVenta.java](src/modelo/DetalleVenta.java)
- [Venta.java](src/modelo/Venta.java)

**Conceptos aplicados:**

- Clases y objetos.
- Encapsulamiento mediante atributos privados y métodos de acceso.
- Herencia y clases abstractas con `Registro`.
- Sobrescritura y polimorfismo con `mostrarResumen()`.
- Validación de datos, arreglos y operaciones con `Math.round`.

**Descripción del desarrollo:**

Desarrollé el paquete `modelo` para representar las entidades del sistema. La clase abstracta `Registro` reúne el identificador y el nombre comunes. `Producto` y `Cliente` heredan esos atributos e implementan su propia versión de `mostrarResumen()`.

`Producto` incorpora el precio y el stock. `Cliente` almacena el documento, el teléfono y el correo. Los constructores y métodos de modificación validan los datos obligatorios y los valores numéricos.

`DetalleVenta` relaciona un producto con su cantidad, conserva el precio unitario y calcula el subtotal. `Venta` agrupa al cliente, la fecha y un arreglo de detalles, y redondea el total a dos decimales. Los constructores adicionales permiten conectar el modelo con `ServicioSistema`.

El [esquema de relaciones](src/modelo/README.md) resume la herencia y las asociaciones entre las clases.

**Evidencias de funcionamiento:**

#### Evidencia 01. Compilación del modelo

La captura muestra la clase `Venta` y la compilación de los archivos del paquete `modelo` sin errores visibles.

![Compilación del modelo y clase Venta](capturas/donny/Evidencia_Venta_Compilacion.png)

#### Evidencia 02. Prueba de venta

La prueba crea un producto y un cliente, registra dos unidades de un cuaderno a S/ 12.50 cada una y muestra un subtotal y un total de S/ 25.00.

![Ejecución de la prueba de venta](capturas/donny/Evidencia_Prueba_Venta.png)

**Conclusión individual:**

Con este módulo apliqué la abstracción, la herencia y el encapsulamiento para organizar los datos de productos y clientes. La sobrescritura de `mostrarResumen()` permitió obtener resúmenes específicos para cada tipo de registro.

La separación entre `DetalleVenta` y `Venta` facilitó el cálculo de importes y la conexión con el servicio del equipo. La prueba confirmó el subtotal y el total del ejemplo utilizado.


### 6.2. Integrante 2 – Torres Condori, Flor de Venus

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

El módulo de interfaz de consola tiene como objetivo facilitar la comunicación entre el usuario y el sistema. Se implementó un menú interactivo que permite acceder a las funcionalidades de gestión de productos, clientes y ventas.

Asimismo, se incorporaron validaciones para controlar el ingreso de datos incorrectos y evitar interrupciones durante la ejecución del programa.

En la integración final, MenuConsola crea un objeto ServicioSistema y, en cada opción del menú, solicita los datos al usuario, los envía al servicio y muestra por pantalla el mensaje que este devuelve.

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
del producto. Esta captura corresponde a la etapa de
ingreso de datos; el registro y almacenamiento con la
capa de servicios se muestra en la sección 6.3.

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

Esta captura corresponde a la etapa de ingreso de
datos; el procesamiento de la venta con
ServicioSistema.java se muestra en la sección 6.3.

![Ingreso de venta](capturas/flor/11-registro-venta.png)

#### Evidencia 08. Salida del sistema

Se comprueba el cierre correcto de la aplicación
mediante la opción cero, finalizando la estructura
repetitiva do-while y cerrando el objeto Scanner.

![Salida del sistema](capturas/flor/12-salida.png)


**Conclusión individual:**

Mediante el desarrollo del módulo de interfaz de consola, logré aplicar los conocimientos adquiridos durante el curso de Programación Orientada a Objetos, utilizando clases, objetos, encapsulamiento, métodos, estructuras selectivas y repetitivas, arreglos y manejo de excepciones.

La implementación de validaciones permite controlar el ingreso de datos incorrectos, evitando interrupciones durante la ejecución del programa.

Asimismo, la separación de responsabilidades en las clases Main, MenuConsola y EntradaConsola facilita el mantenimiento del código y su integración con los módulos desarrollados por los demás integrantes del equipo.

### 6.3. Integrante 3 - Durand Quispe, Kathleen Carola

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

El módulo de servicio contiene las reglas de negocio que conectan productos, clientes y ventas. La clase ServicioSistema no imprime en pantalla: cada método devuelve un mensaje (String) que la vista muestra al usuario, lo que separa la lógica del sistema de la interfaz.

Para los productos se implementó el registro con validación de datos (nombre vacío, precio menor o igual a cero y stock negativo), la búsqueda por nombre sin distinguir mayúsculas y minúsculas mediante trim() y equalsIgnoreCase(), y el listado en orden alfabético con un ordenamiento burbuja sobre una copia del arreglo, para no alterar el orden de la base temporal. Para los clientes se implementó el registro y la búsqueda por documento.

El registro de ventas valida primero todas las condiciones: que el cliente exista, que cada producto exista, que la cantidad sea mayor que cero y que el stock alcance (sumando las cantidades cuando un mismo producto aparece en varias líneas). Solo si todo es válido se calculan los subtotales (precio por cantidad) y el total, redondeado con Math.round(total * 100.0) / 100.0, se guarda la venta y recién entonces se descuenta el stock. De esta manera, una venta incorrecta nunca modifica el inventario.

**Evidencias de funcionamiento:**

#### Evidencia 01. Pruebas del servicio (previas a la integración)

Se ejecutó el servicio con clases de prueba que reproducen el contrato del modelo y de la base temporal. Se verificó el registro de productos y clientes, las validaciones de datos, la búsqueda sin distinguir mayúsculas, el orden alfabético, una venta válida con total S/ 90.30, el rechazo por cliente o producto inexistente, cantidad cero y stock insuficiente, y que una venta fallida no descuenta stock.

![Pruebas del servicio](capturas/khate/01-pruebas-servicio.png)

#### Evidencia 02. Registro de productos

Con el sistema integrado, se registraron los productos Teclado (S/ 0.10, stock 10) y Mouse (S/ 45.00, stock 10). El servicio valida los datos, crea el producto, lo guarda en la base temporal y devuelve el mensaje de confirmación que muestra el menú.

![Registro de productos](capturas/khate/02-registro-producto.png)

#### Evidencia 03. Listado de productos en orden alfabético

Aunque Teclado se registró primero, el listado muestra primero Mouse y luego Teclado, porque el servicio ordena una copia del arreglo alfabéticamente con un método de comparación e intercambio.

![Listado de productos](capturas/khate/03-listar-productos.png)

#### Evidencia 04. Registro de un cliente

Se registró al cliente Ana Perez con documento, teléfono y correo. El servicio limpia los textos con trim(), valida los datos obligatorios y guarda el cliente en la base temporal.

![Registro de cliente](capturas/khate/04-registro-cliente.png)

#### Evidencia 05. Registro de una venta y cálculo del total

Se registró una venta para el cliente con documento 87654321: 3 unidades de Teclado (subtotal S/ 0.30) y 2 unidades de Mouse (subtotal S/ 90.00). El total, redondeado con Math.round, es S/ 90.30.

![Venta con total](capturas/khate/05-venta-total.png)

#### Evidencia 06. Control de stock insuficiente

Se intentó vender 50 unidades de Teclado. El servicio rechazó la venta e informó que el stock disponible es 7: las 10 unidades iniciales menos las 3 vendidas en la evidencia anterior, lo que comprueba que el stock se descuenta después de cada venta.

![Stock insuficiente](capturas/khate/06-stock-insuficiente.png)

#### Evidencia 07. Búsqueda de producto por nombre

Se buscó el producto escribiendo " TECLADO " con espacios y en mayúsculas. El servicio limpia el texto con trim() y compara con equalsIgnoreCase(), por lo que encuentra el producto Teclado.

![Búsqueda de producto](capturas/khate/07-busqueda-producto.png)


**Conclusión individual:**

Con el desarrollo de ServicioSistema apliqué métodos, estructuras selectivas y repetitivas, arreglos, la clase String (trim, isEmpty, equalsIgnoreCase, compareToIgnoreCase) y la clase Math (round). Comprendí la importancia de validar todos los datos antes de modificar el inventario y de separar las reglas de negocio de la interfaz, lo que permitió integrar el servicio con el modelo, la base temporal y el menú sin cambiar la lógica de negocio.

---

### 6.4. Integrante 4 - Marticorena Colan, Fabriccio 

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

Se implementó la clase BaseDatosTemporal, que simula una base de datos en memoria mediante arreglos de tamaño fijo. Se declararon tres arreglos de 100 posiciones, uno para Producto, otro para Cliente y otro para Venta, y un contador independiente para cada uno, que indica cuántas posiciones están ocupadas.

Los métodos agregarProducto, agregarCliente y agregarVenta guardan el objeto en la siguiente posición libre e incrementan el contador. Antes de insertar se comprueba que el objeto no sea nulo y que el arreglo no esté lleno; si llegó al límite de 100 registros, se muestra un aviso y no se sobrescriben datos. Los métodos getCantidad devuelven los contadores y los métodos getProducto, getCliente y getVenta recuperan el elemento de una posición, devolviendo null si el índice no es válido. Además, se incluyeron métodos de búsqueda de productos por nombre y de clientes por documento, que limpian el texto con trim() y comparan sin distinguir mayúsculas y minúsculas.

La capa de servicio utiliza estos métodos para registrar, contar y recuperar productos, clientes y ventas. Los datos se mantienen mientras el programa está abierto y se pierden al cerrarlo, por tratarse de un almacenamiento temporal.

**Evidencias de funcionamiento:**

#### Evidencia 01. Almacenamiento y recuperación de datos

Con el sistema integrado se registraron productos y un cliente, y luego se listaron los productos. Los datos guardados en los arreglos de BaseDatosTemporal se recuperan correctamente mientras el programa está abierto.

![Almacenamiento y recuperación](capturas/fabriccio/01-almacenamiento.png)

#### Evidencia 02. Control de la capacidad de los arreglos

Se registraron 100 productos, que llenan el arreglo, y se intentó registrar el producto 101. La base temporal mostró un aviso de que se llegó al límite y no se sobrescribieron datos: los 100 productos siguen guardados.

![Límite de capacidad](capturas/fabriccio/02-limite-capacidad.png)

**Conclusión individual:**

Con el desarrollo de BaseDatosTemporal apliqué arreglos, contadores, estructuras selectivas y repetitivas, y encapsulamiento mediante atributos privados y métodos de acceso. Comprendí la importancia de controlar la capacidad de los arreglos para no perder datos y de mantener un contador por cada arreglo. Esta clase permitió que el servicio guarde y recupere información sin conocer cómo se almacena, lo que facilita el mantenimiento del sistema.

---

## 7. Estructura del proyecto

| Carpeta | Descripción |
|---|---|
| src/modelo | Clases y entidades del sistema |
| src/vista | Interfaz de consola y validaciones |
| src/servicio | Operaciones y reglas de negocio |
| src/datos | Almacenamiento temporal |
| capturas/donny | Evidencias del integrante 1 |
| capturas/flor | Evidencias del integrante 2 |
| capturas/khate | Evidencias del integrante 3 |
| capturas/fabriccio | Evidencias del integrante 4 |

## 8. Compilación y ejecución

Una vez integrados todos los módulos, ejecutar los siguientes comandos desde Git Bash:

`javac -encoding UTF-8 -d out src/modelo/*.java src/datos/*.java src/servicio/*.java src/vista/*.java`

`java -cp out vista.Main`

**Nota:** el almacenamiento es temporal. Los datos se guardan en arreglos mientras el programa está abierto y se pierden al cerrarlo.

## 9. Pruebas de funcionamiento e integración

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
| Registro y almacenamiento de productos | Producto almacenado correctamente | Completado |
| Búsqueda de productos | Producto encontrado | Completado |
| Registro y almacenamiento de clientes | Cliente almacenado correctamente | Completado |
| Procesamiento de ventas | Venta registrada correctamente | Completado |
| Stock insuficiente | Mensaje de advertencia | Completado |

## 10. Video de exposición grupal

**Enlace de YouTube:** https://youtu.be/AViH1D4c2ss 

## 11. Repositorio

https://github.com/FVenusTC/Evaluacion-Integral-Final-POO.git

 
