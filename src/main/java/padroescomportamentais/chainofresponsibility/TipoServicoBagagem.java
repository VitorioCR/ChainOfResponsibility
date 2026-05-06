package padroescomportamentais.chainofresponsibility;

public class TipoServicoBagagem implements TipoServico {

    private static TipoServicoBagagem tipoServicoBagagem = new TipoServicoBagagem();

    private TipoServicoBagagem() {};
    
    public static TipoServicoBagagem getTipoServicoBagagem() {
        return tipoServicoBagagem;
    }
}
