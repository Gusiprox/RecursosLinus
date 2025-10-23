import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import es.etg.rec.writers.MarkdownWriter;
import es.etg.rec.writers.UniversalWriter;

public class UniversalWriterTest {
    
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
}
