package es.etg.rec;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import es.etg.rec.ejecuter.Command;
import es.etg.rec.ejecuter.Ejecuter;
import es.etg.rec.writers.MarkdownWriter;
import es.etg.rec.writers.UniversalWriter;

public class Apk {

    public static void main(String[] args) {

        final String MSG_SUSCESFULL = "Se ha creado correctamente el archivo";
        final String MSG_ERROR = "Algo a fallado, no se ha creado ningun archivo";
    
        final String[] COMANDO_PS = {"ps", "aux"};
        final String COLUMN_PS = "{print $3}";

        final String[] COMANDO_DF = {"df", "-H"};
        final String COLUMN_DF = "{print $2, $3, $4}";

        final String[] COMANDO_FREE = {"free", "-th"};
        final String COLUMN_FREE = "{print $1, $2, $3}";

        String cpu = formatCommand(COMANDO_PS, COLUMN_PS, null, null);
        String disk = formatCommand(COMANDO_DF, COLUMN_DF, null, null);
        String ram = formatCommand(COMANDO_FREE, COLUMN_FREE, null, null);
        
        if (maquetarFichero(new String[]{cpu, disk, ram})) {
            System.out.println(MSG_SUSCESFULL);
        } else {
            System.out.println(MSG_ERROR);
        }

    }

    public static boolean maquetarFichero(String[] contenido){

        final String FICHERO_TITLE = "Informe Recursos Del Sistema";
        final String FICHERO_FINAL = "Informe terminado";
        final String FICHERO_NOMBRE = "informe";
        final String FICHERO_ESPACIO = "---";
        final String SALTO_DE_LINEA_DOBLE = "\n\n";

        StringBuilder content = new StringBuilder();

        UniversalWriter writer = new MarkdownWriter();

        writer.setTitle(FICHERO_TITLE);
        writer.setFinal(FICHERO_FINAL);

        for(String linea : contenido){
            content.append(SALTO_DE_LINEA_DOBLE).append(linea).append(SALTO_DE_LINEA_DOBLE).append(FICHERO_ESPACIO);
        }
        writer.setContent(content.toString());
        return writer.generateFile(FICHERO_NOMBRE);

    }


    public static String formatCommand(String[] comando, String filter, String entrada, String[] extraParams){
        
        //Diseño ineficiente en esta parte, no me da tiempo a cambiarlo pero esta funcion esta mal

        final String[] COMANDO_AWK = {"awk", filter};

        final int SUSCESS_OUTPUT = 0;
        final int ERROR_OUTPUT = 1;
        final String ERROR_OUTPUT_VALUE = "";

        if (extraParams != null && extraParams.length > 0) {
            List<String> comandoCompleto = new ArrayList<>();

            comandoCompleto.addAll(Arrays.asList(comando));

            comandoCompleto.addAll(Arrays.asList(extraParams));
            comando = comandoCompleto.toArray(String[]::new);
        }

        Ejecuter ejecuter = new Command(comando);

        if (entrada != null) ejecuter.writeIn(entrada);

        ejecuter.exec();

        String[] output = ejecuter.readOut();
        if (!output[ERROR_OUTPUT].equalsIgnoreCase(ERROR_OUTPUT_VALUE)) return output[ERROR_OUTPUT];

        ejecuter = new Command(COMANDO_AWK);

        ejecuter.writeIn(output[SUSCESS_OUTPUT]);
        ejecuter.exec();
        if (!output[ERROR_OUTPUT].equalsIgnoreCase(ERROR_OUTPUT_VALUE)) return output[ERROR_OUTPUT];

        return ejecuter.readOut()[SUSCESS_OUTPUT];

    }

}