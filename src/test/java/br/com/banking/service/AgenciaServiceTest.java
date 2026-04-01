package br.com.banking.service;

import br.com.banking.dto.Agencia;
import br.com.banking.dto.AgenciaHttp;
import br.com.banking.dto.Endereco;
import br.com.banking.enums.SituacaoCadastral;
import br.com.banking.exceptions.AgenciaDisabled;
import br.com.banking.repository.AgenciaRepository;
import br.com.banking.restClient.SituacaoCadastralClient;
import br.com.banking.enums.SituacaoCadastral;
import br.com.banking.util.AgenciaFixture;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;


@QuarkusTest
public class AgenciaServiceTest {

    @InjectMock
    private AgenciaRepository agenciaRepository;

    @InjectMock
    @RestClient
    private SituacaoCadastralClient situacaoCadastralClient;

    @Inject
    AgenciaService agenciaService;

    @Test
    public void shouldNotRegisterWhenClientIsNull() {
        Agencia agencia = AgenciaFixture.createAgencia();
        Mockito.when(situacaoCadastralClient.searchByCnpj("123")).thenReturn(null);

        Assertions.assertThrows(AgenciaDisabled.class, () -> agenciaService.register(agencia));

        Mockito.verify(agenciaRepository, Mockito.never()).persist(agencia);
    }

    @Test
    public void shouldRegisterWhenAgencyIsActive() {
        Agencia agencia = AgenciaFixture.createAgencia();
        Mockito.when(situacaoCadastralClient.searchByCnpj("123")).thenReturn(AgenciaFixture.createAgenciaHttp(SituacaoCadastral.ATIVO));

        agenciaService.register(agencia);

        Mockito.verify(agenciaRepository).persist(agencia);
    }



}
