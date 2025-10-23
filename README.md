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

ejemplo: `awk {print $3}`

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

---

## Documentación del codigo

> Explicación de porque esta liado el codigo en problemas mas abajo

### Clases

- La interfaz UniversalWriter dentro de `es.etg.rec.writers` funciona correctamente y esta probada en UniversalWriterTest, si en un futuro se añaden mas sistemas de escritura como XML iría aqui.
- La interfaz Ejecuter dentro de `es.etg.rec.ejecuter` funciona correctamente, envia escribe y puede obtener la salida de forma correcta, adicional puede obtener la salida erronea si ha habido un error
- Apk funciona mal aunque si crea el `informe.md` bien.

### Pruebas

Para probar `ejecuter` y poder mandarle un comando es:

***Codigo acortado para la explicacion***

```java
Ejecuter process = new Command(comando);

process.exec();

String salidaCorrecta = process.readOut()[SALIDA_CORRECTA];
assertEquals("hola", salidaCorrecta.trim());
```

Es crear el proceso, lo ejecutas y guardas la salida, en este caso la salida tenia que ser fija, asique funciona bien

Vi conveniente probar el comando awk

```java
    @Test
    public void commandTestAwk(){

        final String[] COMANDO = {"awk", "{print $3}"};

        final String PARA_FILTRAR = "primeraLinea segundaLinea tercera cuarta";

        final int SALIDA_CORRECTA = 0;
        final int SALIDA_ERRONEA = 1;

        Ejecuter process = new Command(COMANDO);

        process.writeIn(PARA_FILTRAR);
        process.exec();

        String salidaCorrecta = process.readOut()[SALIDA_CORRECTA];
        String salidaErronea = process.readOut()[SALIDA_ERRONEA];

        assertEquals("tercera", salidaCorrecta.trim());
        assertEquals("", salidaErronea.trim());

    }
```

Si se quiere probar mas valores, cambias el PARA_FILTRAR y en assertEquals lo que tendria que dar, asi probamos que funciona bien

Para probar `UniversalWriter` cree:

```java
    @Test
    public void MarkdownTest(){

        //Para que esto funcione la carpeta tiene que estar creada

        UniversalWriter writer = new MarkdownWriter();

        writer.setTitle("Archivo de prueba");
        writer.setContent("El contenido del archivo \n Otra linea");
        writer.setFinal("Agradecimientos a junit");
        writer.setFileFolder("files/testfiles");

        assertTrue(writer.generateFile("archivoPrueba"));
    }
```

Aqui basicamente le doy el titulo, contenido, la parte final que es un Blockquote, y una carpeta que es testfiles dentro de files

Por ultimo genero el fichero como archivoPrueba, en un assertTrue porque la funcion regresa un bool, y compruebo en testfiles si se ha creado.

### Errores

- En cuanto a la funcionalidad yo quería solo mostrar el valor final de cuanto disco queda, pero al no contemplar eso en el diseño, tuve que acortarlo a mostrar solo algunas columnas de información
- `formatearComando()` esta mal hecho en el diseño, ya que al ser mi idea ejecutar 2 comandos distintos, tendria que haber un intermedio que solo ejecute comandos usando `Ejecuter`.
- En resumen cambiaría por completo la función formatCommand, dejando las interfaces porque funcionan bien a mi parecer

> Estos errores me costarían volver a rehacer el diseño, lo cual no me da tiempo por todos los trabajos que habian que entregar por estas fechas.