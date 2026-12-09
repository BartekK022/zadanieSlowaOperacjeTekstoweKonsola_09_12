import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class OperacjeTekstoweTest {

    @Test
    void zwrocLitereNajczestszaJezeliJednakNajczestsza() {
        Assertions.assertEquals('a', OperacjeTekstowe.zwrocLitereNajczestsza("aaabsa"));
    }

}