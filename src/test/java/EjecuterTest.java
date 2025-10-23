import static org.junit.Assert.assertEquals;
import org.junit.Test;

import es.etg.rec.ejecuter.Command;
import es.etg.rec.ejecuter.Ejecuter;

public class EjecuterTest {
    
    @Test
    public void commandTestSimple(){

        final String[] comando = {"echo", "hola"};

        final int SALIDA_CORRECTA = 0;
        final int SALIDA_ERRONEA = 1;

        Ejecuter process = new Command(comando);

        process.exec();

        String salidaCorrecta = process.readOut()[SALIDA_CORRECTA];
        String salidaErronea = process.readOut()[SALIDA_ERRONEA];

        assertEquals("hola", salidaCorrecta.trim());
        assertEquals("", salidaErronea.trim());

    }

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
}
