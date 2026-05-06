package padroescomportamentais.chainofresponsibility;

public class FuncionarioBagagem extends Funcionario {

    public FuncionarioBagagem(Funcionario superior) {
        listaServicos.add(TipoServicoBagagem.getTipoServicoBagagem());
        setFuncionarioSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Operador de Bagagem";
    }

}
