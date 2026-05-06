package padroescomportamentais.chainofresponsibility;

public class TipoServicoCheckin implements TipoServico {

    private static TipoServicoCheckin tipoServicoCheckin = new TipoServicoCheckin();

    private TipoServicoCheckin() {};
    
    public static TipoServicoCheckin getTipoServicoCheckin() {
        return tipoServicoCheckin;
    }
}
