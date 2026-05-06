package padroescomportamentais.chainofresponsibility;

import java.util.ArrayList;

public abstract class Funcionario {

    protected ArrayList<TipoServico> listaServicos = new ArrayList<>();
    private Funcionario funcionarioSuperior;

    public Funcionario getFuncionarioSuperior() {
        return funcionarioSuperior;
    }

    public void setFuncionarioSuperior(Funcionario funcionarioSuperior) {
        this.funcionarioSuperior = funcionarioSuperior;
    }
    
    public abstract String getDescricaoCargo();
    
    public String atenderServico(Servico servico) {
        if (listaServicos.contains(servico.getTipoServico())) {
            return getDescricaoCargo();
        }
        else {
            if (funcionarioSuperior != null) {
                return funcionarioSuperior.atenderServico(servico);
            }
            else 
            {
                return "Sem atendimento";
            }
        }        
    }
}
