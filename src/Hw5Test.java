import hw.Hw5;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Hw5Test {

    @Test
    void snakeToCamel() {
        assertEquals("asvFghIop", Hw5.snakeToCamel("asv_fgh_iop"));
        assertEquals("asvFghIop", Hw5.snakeToCamel("_asv_fgh_iop"));
        assertEquals("asvFghIop", Hw5.snakeToCamel("asv_fgh_iop_"));
        assertEquals("asvFghIop", Hw5.snakeToCamel("asv__fgh_iop_"));
        assertEquals("asvFghIop", Hw5.snakeToCamel("asv_fgh_iop_"));
        assertEquals("asvFghIop", Hw5.snakeToCamel("ASV_FGH_IOP_"));

    }
}