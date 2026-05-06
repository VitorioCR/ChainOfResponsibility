package padroescomportamentais.chainofresponsibility;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    FuncionarioCheckin checkin;
    FuncionarioBagagem bagagem;
    FuncionarioEmbarque embarque;
    FuncionarioVIP vip;

    @BeforeEach
    void setUp() {
        vip = new FuncionarioVIP(null);
        embarque = new FuncionarioEmbarque(vip);
        bagagem = new FuncionarioBagagem(embarque);
        checkin = new FuncionarioCheckin(bagagem);
    }

    @Test
    void deveRetornarAgenteCheckinParaServicoCheckin() {
        assertEquals("Agente de Check-in", checkin.atenderServico(new Servico(TipoServicoCheckin.getTipoServicoCheckin())));
    }

    @Test
    void deveRetornarOperadorBagagemParaServicoBagagem() {
        assertEquals("Operador de Bagagem", checkin.atenderServico(new Servico(TipoServicoBagagem.getTipoServicoBagagem())));
    }

    @Test
    void deveRetornarAgenteEmbarqueParaServicoEmbarque() {
        assertEquals("Agente de Embarque", checkin.atenderServico(new Servico(TipoServicoEmbarque.getTipoServicoEmbarque())));
    }

    @Test
    void deveRetornarAtendenteVIPParaServicoVIP() {
        assertEquals("Atendente VIP", checkin.atenderServico(new Servico(TipoServicoVIP.getTipoServicoVIP())));
    }

    @Test
    void deveRetornarSemAtendimentoParaServicoNaoMapeado() {
        assertEquals("Sem atendimento", checkin.atenderServico(new Servico(new TipoServico() {})));
    }
}
