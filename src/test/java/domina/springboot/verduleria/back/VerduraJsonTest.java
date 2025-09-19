package domina.springboot.verduleria.back;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.json.JsonContent;
import org.springframework.boot.test.json.ObjectContent;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;


@JsonTest
public class VerduraJsonTest {

    private static final Verdura REMOLACHA = new Verdura(1000, "Remolacha", 4.52, false);

    private static final String JSON_REMOLACHA = """
            {
                "id": 1000,
                "nombre": "Remolacha",
                "precio": 4.52,
                "troceable": false
            }""";

    @Autowired
    private JacksonTester<Verdura> jsonTester;

    @Test
    void serializacionVerduraTest() throws IOException {
        JsonContent<Verdura> jsonRemolacha = jsonTester.write(REMOLACHA);
        // Tiene ID?
        assertThat(jsonRemolacha).hasJsonPathNumberValue("@.id");
        // El ID es 1000
        assertThat(jsonRemolacha).extractingJsonPathNumberValue("@.id").isEqualTo(1000);
        // Tiene nombre y es remolacha
        assertThat(jsonRemolacha).hasJsonPathStringValue("@.nombre");
        assertThat(jsonRemolacha).extractingJsonPathStringValue("@.nombre").isEqualTo("Remolacha");
        // Tiene precio y su valor coincide
        assertThat(jsonRemolacha).hasJsonPathNumberValue("@.precio");
        assertThat(jsonRemolacha).extractingJsonPathNumberValue("@.precio").isEqualTo(4.52);
        // Tiene booleano troceable y es false
        assertThat(jsonRemolacha).hasJsonPathBooleanValue("@.troceable");
        assertThat(jsonRemolacha).extractingJsonPathBooleanValue("@.troceable").isEqualTo(false);
        // Comprobacion completa
        assertThat(jsonRemolacha).isStrictlyEqualToJson(JSON_REMOLACHA);
        assertThat(jsonRemolacha).isStrictlyEqualToJson("remolacha.json");
    }

    @Test
    void deserializacionVerduraTest() throws IOException {
        // Comprobacion objeto completo
        ObjectContent<Verdura> objetoRemolacha = jsonTester.parse(JSON_REMOLACHA);
        assertThat(objetoRemolacha).isEqualTo(REMOLACHA);
        // Comprobacion por campos
        Verdura verduraRemolacha = jsonTester.parseObject(JSON_REMOLACHA);
        assertThat(verduraRemolacha.getId()).isEqualTo(1000);
        assertThat(verduraRemolacha.getNombre()).isEqualTo("Remolacha");
        assertThat(verduraRemolacha.getPrecio()).isEqualTo(4.52);
        assertThat(verduraRemolacha.isTroceable()).isEqualTo(false);

    }
}
