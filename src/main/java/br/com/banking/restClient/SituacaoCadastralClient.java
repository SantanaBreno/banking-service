package br.com.banking.restClient;

import br.com.banking.dto.AgenciaHttp;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/situacao-cadastral")
@RegisterRestClient(configKey = "situacao-cadastral-api")
public interface SituacaoCadastralClient {

    @GET
    @Path("{cnpj}")
    AgenciaHttp searchByCnpj(String cnpj);
}
