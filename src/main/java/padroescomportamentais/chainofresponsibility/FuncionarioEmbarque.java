package padroescomportamentais.chainofresponsibility;

public class FuncionarioEmbarque extends Funcionario {

    public FuncionarioEmbarque(Funcionario superior) {
        listaServicos.add(TipoServicoEmbarque.getTipoServicoEmbarque());
        setFuncionarioSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Agente de Embarque";
    }

}
