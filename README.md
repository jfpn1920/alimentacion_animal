<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Alimentacion%20animal&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>alimentación animal</b>, fue desarrollado en <b>java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de control de la alimentación de animales desde la consola. El programa cuenta con un menú principal de siete opciones que permite <b>registrar, editar, listar, buscar, eliminar y mostrar el resumen alimenticio</b> de los registros almacenados. Cada registro guarda datos como el nombre del animal, la especie, el tipo de alimento, la cantidad suministrada, el número de comidas diarias, el costo por kilogramo, la fecha de alimentación y el estado del animal, utilizando arreglos con una capacidad máxima de <b>10 registros durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos, ciclos anidados y estructuras de selección, además de procesos para buscar, modificar, eliminar y calcular estadísticas sobre los registros, incluyendo la identificación del <b>alimento más utilizado</b>. Este proyecto permite poner en práctica los conocimientos adquiridos en java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando clases, colecciones y otras tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar alimentación

<p align="justify">La opción <b>1) registrar alimentación</b> permite agregar un nuevo registro al sistema. Antes de realizar el registro, el programa comprueba que haya espacio disponible mediante la condición <b>total &gt;= animales.length</b>. Si el arreglo está lleno, muestra el mensaje <b>"No hay espacio para registrar mas alimentaciones."</b> y regresa al menú. Si existe espacio, genera automáticamente el <b>id</b> de la alimentación (<b>total + 1</b>), lo muestra en pantalla y solicita el <b>nombre del animal, especie, tipo de alimento, cantidad suministrada, número de comidas diarias, costo por kg, fecha de alimentación y estado del animal</b>. Los datos se almacenan en la posición <b>total</b> de sus respectivos arreglos. Después de leer los valores numéricos, el programa usa <b>entrada.nextLine()</b> para limpiar el salto de línea pendiente en el buffer. Finalmente, muestra el mensaje <b>"Alimentacion registrada correctamente."</b> y aumenta la variable <b>total</b> en uno.</p>

### ✏️ Editar alimentación

<p align="justify">La opción <b>2) editar alimentación</b> permite modificar la información de un registro existente. Primero, el programa comprueba si existen registros almacenados mediante la variable <b>total</b>. Si no hay datos, muestra el mensaje <b>"No existen registros de alimentacion."</b>. En caso contrario, presenta una lista con todos los datos de cada registro y solicita el ID del que se desea editar. Después, comprueba que el ID esté dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 y idBuscar &lt;= total</b>. Si la selección es válida, calcula la posición (<b>idBuscar - 1</b>) y solicita nuevamente los ocho datos del registro, sobrescribiendo los valores de los arreglos correspondientes. Finalmente, presenta el mensaje <b>"Alimentacion actualizada correctamente."</b>. Si el ID no corresponde a un registro existente, informa <b>"ID no encontrada."</b>.</p>

### 📋 Listar alimentaciones

<p align="justify">La opción <b>3) listar alimentaciones</b> permite visualizar todos los registros almacenados actualmente. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"No existen registros de alimentacion."</b>. Si hay datos disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la posición 0 hasta <b>total - 1</b>. Durante el recorrido, muestra en una sola línea el ID, el animal, la especie, el alimento, la cantidad, las comidas, el costo por kg, la fecha y el estado de cada registro. Esta función facilita consultar los datos existentes sin necesidad de buscar cada registro individualmente.</p>

### 🔎 Buscar alimentación

<p align="justify">La opción <b>4) buscar alimentación</b> permite localizar un registro mediante su ID. Primero, el programa comprueba si existen registros almacenados. Si no los hay, muestra el mensaje <b>"No existen registros de alimentacion."</b>. En caso contrario, solicita el ID que se desea buscar y verifica que esté dentro del rango válido (<b>idBusqueda &gt;= 1 y idBusqueda &lt;= total</b>). Si el ID es válido, calcula la posición correspondiente (<b>idBusqueda - 1</b>) y muestra los datos completos de la alimentación encontrada. Si el ID está fuera del rango, presenta el mensaje <b>"ID no encontrada."</b>. La búsqueda accede directamente a la posición del arreglo, por lo que no necesita recorrerlo completo.</p>

### 🗑️ Eliminar alimentación

<p align="justify">La opción <b>5) eliminar alimentación</b> permite eliminar un registro mediante su ID. Antes de comenzar, el programa comprueba que existan registros almacenados. Si no hay datos, muestra el mensaje <b>"No existen registros de alimentacion."</b>. Si hay registros disponibles, presenta la lista completa y solicita el ID del que se desea eliminar. Después, verifica que la selección esté dentro del rango válido. Si el registro existe, utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y llega hasta <b>total - 2</b>, copiando en cada repetición los datos de la posición siguiente sobre la actual en los ocho arreglos. De esta manera se mantienen los arreglos paralelos sincronizados y sin espacios vacíos. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"Alimentacion eliminada correctamente."</b>. Si el ID no corresponde a un registro existente, informa <b>"ID no encontrada."</b>.</p>

### 📊 Mostrar resumen alimenticio

<p align="justify">La opción <b>6) mostrar resumen alimenticio</b> calcula y presenta un resumen estadístico de todos los registros almacenados. Primero, el programa comprueba si existen registros; si no los hay, muestra el mensaje <b>"No existen registros de alimentacion."</b>. En caso contrario, inicializa los acumuladores y recorre los arreglos con un ciclo <b>for</b>, sumando la <b>cantidad total de alimento</b> y el <b>costo total</b>, que se obtiene multiplicando la cantidad de cada registro por su costo por kg. Durante el mismo recorrido, compara las cantidades para identificar la <b>mayor cantidad</b>, guardando también su posición para poder mostrar el nombre del animal correspondiente. Además, cuenta los animales según su estado usando <b>equalsIgnoreCase</b>: <b>"Saludable"</b>, <b>"En tratamiento"</b> u otros estados. Después, calcula el promedio de alimento dividiendo la cantidad total entre <b>total</b>. Finalmente, determina el <b>alimento más utilizado</b> mediante dos ciclos anidados y presenta el resumen completo en pantalla.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>7) salir</b> finaliza la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Alimentacion Animal."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do ... while</b>, cuya condición es <b>opcion != 7</b>. De esta forma, el programa se mantiene en funcionamiento mientras el usuario realiza operaciones y termina únicamente cuando selecciona la opción de salida. Al finalizar el ciclo, el programa cierra el objeto <b>Scanner</b> con <b>entrada.close()</b>.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para guardar la opción seleccionada en el menú, controlar la cantidad de registros, recorrer los arreglos, seleccionar los registros que se desean editar, buscar o eliminar, y almacenar los valores calculados en el resumen alimenticio. Cada variable cumple una función específica dentro de las operaciones de gestión de la alimentación.</p>

🔢 **opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **total:** Almacena la cantidad actual de registros de alimentación.

🆔 **id:** Almacena el identificador automático asignado al registrar una alimentación.

🔍 **idBuscar, idBusqueda, idEliminar:** Almacenan el ID introducido por el usuario para editar, buscar o eliminar un registro.

📍 **posicion:** Almacena la posición real del registro dentro de los arreglos (ID - 1).

🔄 **i, j:** Funcionan como contadores en los ciclos **for**; `i` recorre los registros y `j` se usa en el ciclo interno que cuenta los alimentos.

🥩 **cantidadTotal:** Acumula la cantidad de alimento suministrado en todos los registros.

💰 **costoTotal:** Acumula el costo de la alimentación de todos los registros.

🏆 **mayorCantidad, posicionMayor:** Guardan la mayor cantidad suministrada y la posición del animal que la recibió.

🐾 **saludables, tratamiento, otrosEstados:** Contadores que clasifican a los animales según su estado.

📈 **promedioCantidad:** Almacena el promedio de alimento suministrado.

🌾 **alimentoMayor, cantidadAlimentoMayor, cantidadAlimento:** Se utilizan para determinar el alimento que más veces aparece en los registros.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan ocho arreglos paralelos relacionados con los datos de cada registro. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar la información correspondiente a una misma alimentación. Por ejemplo, los datos de un registro almacenado en la posición <b>0</b> se encuentran distribuidos entre <b>animales[0], especies[0], alimentos[0], cantidades[0], comidasDiarias[0], costosKg[0], fechas[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los registros de manera ordenada.</p>

🐕 **animales[10]:** Almacena el nombre de cada animal.

🧬 **especies[10]:** Almacena la especie del animal.

🌾 **alimentos[10]:** Almacena el tipo de alimento suministrado.

⚖️ **cantidades[10]:** Almacena la cantidad suministrada en kilogramos.

🍽️ **comidasDiarias[10]:** Almacena el número de comidas diarias (arreglo de tipo entero).

💲 **costosKg[10]:** Almacena el costo por kilogramo del alimento.

📅 **fechas[10]:** Almacena la fecha de alimentación.

🩺 **estados[10]:** Almacena el estado del animal.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b>, <b>else if</b> y <b>else</b> para comprobar si existe espacio antes de registrar una alimentación, verificar si existen registros antes de realizar determinadas operaciones, validar el ID seleccionado para editar, buscar o eliminar, comparar las cantidades para encontrar la mayor, clasificar a los animales según su estado y decidir cuál es el alimento que más se repite. Estas condiciones permiten que el programa responda de manera diferente según el contenido de los arreglos y el resultado de cada operación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do ... while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar los registros, calcular las estadísticas del resumen y, durante la eliminación, desplazar los datos de los registros posteriores una posición hacia atrás. Por otro lado, el ciclo <b>do ... while</b> mantiene activo el menú principal para que el usuario pueda ejecutar diferentes operaciones antes de salir del programa.</p>

### 🎯 Estructura switch

<p align="justify">El programa evalúa el valor almacenado en la variable <b>opcion</b> mediante la estructura <b>switch</b> y ejecuta el bloque de instrucciones correspondiente. Cada <b>case</b> representa una operación específica del sistema: <b>registrar, editar, listar, buscar, eliminar, mostrar resumen alimenticio o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el valor introducido no coincide con ninguna de las opciones definidas.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la instrucción <b>new</b> para establecer la capacidad de los arreglos que almacenan la información de la alimentación, por ejemplo <b>new String[10]</b>, <b>new double[10]</b> o <b>new int[10]</b>. Se definieron <b>10 posiciones</b> para cada arreglo, lo que permite administrar hasta 10 registros durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la posición 0 y <b>total - 1</b>.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un registro para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y llega hasta <b>total - 2</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los ocho arreglos. Después, la variable <b>total</b> disminuye en uno, de modo que la última posición deja de considerarse parte de los registros activos y queda disponible para ser sobrescrita en un nuevo registro. De esta manera, los registros posteriores ocupan las posiciones libres sin dejar espacios vacíos entre los registros activos.</p>

### 🔁 Ciclos anidados y alimento más utilizado

<p align="justify">En el resumen alimenticio se utilizan dos ciclos <b>for</b> anidados para determinar el alimento más utilizado, es decir, el valor que más veces se repite en el arreglo <b>alimentos</b>. El ciclo externo, controlado por <b>i</b>, toma cada alimento registrado. El ciclo interno, controlado por <b>j</b>, recorre todos los registros y cuenta cuántas veces aparece ese alimento mediante <b>equalsIgnoreCase</b>, por lo que no distingue entre mayúsculas y minúsculas. Si el conteo obtenido supera al mayor conteo guardado hasta ese momento, el programa actualiza las variables <b>cantidadAlimentoMayor</b> y <b>alimentoMayor</b>. Al terminar ambos ciclos, <b>alimentoMayor</b> contiene el alimento que más se repite.</p>

### 🧮 Acumuladores, contadores y promedios

<p align="justify">En la opción de resumen se utilizan operadores de asignación compuesta como <b>+=</b> y <b>++</b> para acumular la cantidad y el costo, y para contar los animales según su estado. El costo total se obtiene multiplicando, en cada registro, la cantidad suministrada por el costo por kg. También se emplea la comparación <b>&gt;</b> para encontrar la mayor cantidad, y la división entre <b>total</b> para calcular el promedio de alimento.</p>

<h2 align="center">¿Cómo se implementaron las operaciones crud en el proyecto?</h2>

<p align="justify">Las operaciones <b>crud</b> se implementaron mediante las opciones del menú principal, permitiendo administrar los registros de alimentación. La operación <b>crear</b> corresponde a <b>registrar alimentación</b>, donde se introducen los datos de un nuevo registro; <b>leer</b> se realiza mediante las opciones <b>listar alimentaciones, buscar alimentación y mostrar resumen alimenticio</b>; <b>actualizar</b> corresponde a <b>editar alimentación</b>, donde se modifican los datos de un registro existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar alimentación</b>. Estas operaciones utilizan variables, arreglos, condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./alimentacion_animal.png" alt="diagrama de flujo de alimentación animal" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen registros de alimentación

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar, eliminar y mostrar resumen alimenticio</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen registros, muestra el mensaje <b>"No existen registros de alimentacion."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema está vacío. En el caso del resumen, además evita acceder a la posición 0 de los arreglos y dividir entre cero al calcular el promedio.</p>

### ⚠️ Sin espacio para registrar

<p align="justify">Esta validación se utiliza durante el registro de nuevas alimentaciones para controlar la capacidad máxima de los arreglos. El programa comprueba si <b>total &gt;= animales.length</b> antes de permitir agregar un nuevo registro. Si el arreglo está lleno, muestra el mensaje <b>"No hay espacio para registrar mas alimentaciones."</b> y regresa al menú, impidiendo registrar más datos mientras se mantenga la capacidad máxima.</p>

### ❌ ID no encontrada

<p align="justify">Esta validación se utiliza en las opciones de editar, buscar y eliminar. El programa comprueba que el ID introducido sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si la selección está fuera de ese rango, muestra el mensaje <b>"ID no encontrada."</b>. Esta validación evita modificar, consultar o eliminar posiciones que no corresponden a registros existentes.</p>

### ⚠️ Opción inválida

<p align="justify">La estructura <b>switch</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú. Como la condición de salida del ciclo es <b>opcion != 7</b>, el menú se vuelve a mostrar y el usuario puede elegir una opción correcta.</p>

<h2 align="center">🔧 Aspectos a mejorar</h2>

<p align="justify">Aunque el programa cumple con todas las operaciones planteadas, se identificaron algunos puntos que pueden mejorarse en futuras versiones. Primero, el ID de cada registro se calcula a partir de su posición (<b>posición + 1</b>), por lo que al eliminar un registro los IDs de los siguientes se recorren una posición. Segundo, el programa no valida el tipo de dato ingresado, por lo que si el usuario escribe letras donde se espera un número, se produce una <b>InputMismatchException</b> y la ejecución se detiene. Tercero, tampoco valida los rangos de los valores, por lo que acepta cantidades, costos o número de comidas negativos. Cuarto, el número de comidas diarias se guarda y se muestra, pero no interviene en los cálculos, y no queda claro si la cantidad en kg corresponde a cada comida o a todo el día. Quinto, si dos alimentos se repiten la misma cantidad de veces, el programa muestra solo el primero sin informar del empate, y el costo se presenta sin indicar la moneda. Además, la fecha se guarda como texto sin validar su formato, y la línea que imprime los datos de un registro se repite en varias opciones y podría moverse a un método reutilizable, al igual que el cálculo del alimento más utilizado. Finalmente, el programa podría reorganizarse en una clase <b>Alimentacion</b> con colecciones como <b>ArrayList</b> para eliminar el límite fijo de 10 registros.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de control de la alimentación animal en <b>java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos, ciclos anidados y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar, eliminar y analizar información en una aplicación de consola, estableciendo una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20java%20%7C%20alimentacion%20animal&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>