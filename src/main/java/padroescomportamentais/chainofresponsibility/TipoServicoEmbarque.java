package padroescomportamentais.chainofresponsibility;

public class TipoServicoEmbarque implements TipoServico {

    private static TipoServicoEmbarque tipoServicoEmbarque = new TipoServicoEmbarque();

    private TipoServicoEmbarque() {};

    public static TipoServicoEmbarque getTipoServicoEmbarque() {
        return tipoServicoEmbarque;
    }
}
