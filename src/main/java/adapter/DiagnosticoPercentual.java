package adapter;

public class DiagnosticoPercentual implements IDiagnostico {
    private float percentual;

    @Override
    public float getPercentualDesgaste() {
        return percentual;
    }

    @Override
    public void setPercentualDesgaste(float percentual) {
        this.percentual = percentual;
    }
}
