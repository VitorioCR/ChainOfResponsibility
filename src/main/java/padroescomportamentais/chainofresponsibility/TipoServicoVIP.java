package padroescomportamentais.chainofresponsibility;

public class TipoServicoVIP implements TipoServico {

    private static TipoServicoVIP tipoServicoVIP = new TipoServicoVIP();

    private TipoServicoVIP() {};
    
    public static TipoServicoVIP getTipoServicoVIP() {
        return tipoServicoVIP;
    }
}
