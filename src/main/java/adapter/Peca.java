package adapter;

public class Peca {
    private IDiagnostico diagnostico;

    public void setDiagnostico(IDiagnostico diagnostico) {
        this.diagnostico = diagnostico;
    }

    public IDiagnostico getDiagnostico() {
        return diagnostico;
    }

    public float getDesgaste() {
        return diagnostico.getPercentualDesgaste();
    }
}
