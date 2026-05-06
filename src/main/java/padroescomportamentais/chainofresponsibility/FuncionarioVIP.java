package padroescomportamentais.chainofresponsibility;

public class FuncionarioVIP extends Funcionario {
    
    public FuncionarioVIP(Funcionario superior) {
        listaServicos.add(TipoServicoVIP.getTipoServicoVIP());
        setFuncionarioSuperior(superior);
    }
    
    public String getDescricaoCargo() {
        return "Atendente VIP";
    }

}
