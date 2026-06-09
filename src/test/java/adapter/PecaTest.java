package adapter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PecaTest {

    @Test
    void deveRetornarDesgasteDaPecaBaseadoEmPercentual() {
        Peca peca = new Peca();
        DiagnosticoPercentual diagnostico = new DiagnosticoPercentual();
        diagnostico.setPercentualDesgaste(45.0f);
        peca.setDiagnostico(diagnostico);

        assertEquals(45.0f, peca.getDesgaste());
    }

    @Test
    void deveRetornarDesgasteDaPecaBaseadoEmStatusAdapter() {
        Peca peca = new Peca();
        DiagnosticoAdapter diagnostico = new DiagnosticoAdapter();
        diagnostico.setStatus("Bom");
        peca.setDiagnostico(diagnostico);

        assertEquals(25.0f, peca.getDesgaste());
    }

    @Test
    void deveMapearPercentualParaStatusBom() {
        DiagnosticoAdapter diagnostico = new DiagnosticoAdapter();
        diagnostico.setPercentualDesgaste(35.0f);
        
        assertEquals("Bom", diagnostico.getStatus());
    }
    
    @Test
    void deveMapearPercentualParaStatusPerfeito() {
        DiagnosticoAdapter diagnostico = new DiagnosticoAdapter();
        diagnostico.setPercentualDesgaste(15.0f);
        
        assertEquals("Perfeito", diagnostico.getStatus());
    }
}
