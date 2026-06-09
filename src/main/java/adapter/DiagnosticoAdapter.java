package adapter;

import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class DiagnosticoAdapter extends DiagnosticoStatus implements IDiagnostico {

    private static final Map<String, Float> statusParaPercentual = new HashMap<>();
    private static final NavigableMap<Float, String> percentualParaStatus = new TreeMap<>();

    static {
        statusParaPercentual.put("Perfeito", 0.0f);
        statusParaPercentual.put("Bom", 25.0f);
        statusParaPercentual.put("Revisao", 50.0f);
        statusParaPercentual.put("Critico", 90.0f);

        percentualParaStatus.put(0.0f, "Perfeito");
        percentualParaStatus.put(20.0f, "Bom");
        percentualParaStatus.put(40.0f, "Revisao");
        percentualParaStatus.put(70.0f, "Critico");
    }

    @Override
    public float getPercentualDesgaste() {
        return statusParaPercentual.getOrDefault(this.getStatus(), 100.0f);
    }

    @Override
    public void setPercentualDesgaste(float percentual) {
        this.setStatus(percentualParaStatus.floorEntry(percentual).getValue());
    }
}
