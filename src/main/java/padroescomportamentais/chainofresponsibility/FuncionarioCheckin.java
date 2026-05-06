package padroescomportamentais.chainofresponsibility;

public class FuncionarioCheckin extends Funcionario {
    
    public FuncionarioCheckin(Funcionario superior) {
        listaServicos.add(TipoServicoCheckin.getTipoServicoCheckin());
        setFuncionarioSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Agente de Check-in";
    }
}
