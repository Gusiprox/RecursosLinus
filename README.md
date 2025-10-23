# Informe Recursos Del Sistema

***by: Erik De La Cruz***

>README.pdf y README.html en la carpeta doc
Rep Github: <https://github.com/Gusiprox/RecursosLinus.git>

## Diseño Solución

### Analisis

##### Problema

Desarrollar un programa que muestre los recursos del sistema. Comandos en Linux:

ps
df
free

El informe será guardado en un fichero con formato markdown. En el futuro se plantea la posibilidad de guardarlo en xml, html...

##### Planteamiento

Los recursos del sistema se definen como:

- La capacidad de procesamiento (CPU)
- Capacidad de memoria (RAM)
- Capacidad de disco (MEMORIA)

Me dan tres comandos los cuales son:

- ps: Lista los procesos actuales, si le pasas el parametro aux te da de todo el equipo mas el uso de *CPU*
- df: Te lista los discos y algunos datos como la *capacidad* y cuanto queda de esa capacidad
- free: Te dice la *ram*, si lo juntas con -t te dice cuanta le queda exactamente y te da un total

Dandome estos comandos se que tengo que ejecutar cada uno de esos comandos para obtener un dato, en el caso de ***ps*** para el uso de la ***CPU***, para el ***df*** la ***memoria*** en disco y para ***free*** la ***ram*** disponible

##### Extras

Cuando estaba buscando como sacar la informacion me encontré con el comando ***awk***

uso: Los datos que me dan son en crudo, para poder obtener la información necesito filtrar por columnas, por ejemplo ps solo me interesa la columna %CPU, y el comando grep solo filtra por filas por lo que usando este comando ahorraré hacer una parte java que filtre por columnas.

### Solución

Mi programa se ejecutará en este orden:

> Asumimos que los datos son puestos por constantes en el metodo main

- El programa lanza y recibe el resultado de `ps aux`
- Enviamos y recibimos a awk el resultado de psp para que filtre a la columna que queremos %MEM
- Sumamos todos los valores
- El programa lanza y recibe el resultado de `df`
- Enviamos y recibimos a awk el resultado de df para que filtre por Avail
- Sumamos todos los valores
- El programa lanza y recibe el resultado de `free -t`
- Enviamos y recibimos a grep+awk para que solo de la linea del total
- La salida del total se la paso a awk y me devuelve ya solo el resultado
- Paso todos los valores a un generador de markdown
- El generador de markdown se ocupa de generar el .md

***Esquema de los procesos***
![Vista de los procesos](doc/Esquema1Procesos.png)

---

Por ultimo ver el esquema completo

Aqui se han creado cosas como 

- Las interfaces para ejecutar comandos, asi podemos ademas de comandos, ejecutar varias cosas mas
- La interfaz de UniversalWriter que en ella pondremos todos los escritores, por ahora solo esta markdown pero podrias agregar otros como XML, etc

***Esquema completo***
![Vista de los procesos](doc/Esquema2Todo.png)

>Las lineas intercaladas significan que se ejecutan varias veces, por ejemplo para abrir los comandos enviamos varios comandos distintos y trabajamos con ellos.

>Aparece `contenidoRaw` esto es el conjunto de `RAMRaw` `CPURaw` `DiskRaw`, esto para ahorrar espacio.

## Documentación del codigo

>No hay

