package br.com.banking.service;

import br.com.banking.dto.Agencia;
import br.com.banking.dto.AgenciaHttp;
import br.com.banking.enums.SituacaoCadastral;
import br.com.banking.exceptions.AgenciaDisabled;
import br.com.banking.repository.AgenciaRepository;
import br.com.banking.restClient.SituacaoCadastralClient;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class AgenciaService {

    @RestClient
    @Inject
    private SituacaoCadastralClient situacaoCadastralClient;

    @Inject
    private AgenciaRepository agenciaRepository;

    public void register(Agencia agencia) {
        try {
            AgenciaHttp agenciaHttp = situacaoCadastralClient.searchByCnpj(agencia.getCnpj());
            if (agenciaHttp == null ||
                    agenciaHttp.getSituacaoCadastral().equals(SituacaoCadastral.INATIVO)) {
                throw new AgenciaDisabled("Agencia não está ativa");
            }

            agenciaRepository.persist(agencia);
            Log.info("Agencia cadastrada com sucesso: " + agencia.getNome());
        } catch (Exception e) {
            Log.info("Agencia " + agencia.getNome() + " não pôde ser cadastrada: " + e.getMessage());
            throw new AgenciaDisabled("Erro ao verificar situação cadastral da agência: " + e.getMessage());
        }
    }

    public Agencia searchById(Long id) {
        return agenciaRepository.findById(id);
    }

    public void delete(Long id) {
        Log.info("Deletando agencia com id: " + id);
        agenciaRepository.deleteById(id);
        Log.info("Agencia deletada com sucesso: " + id);
    }

    public void update(Agencia agencia) {
        agenciaRepository.update("nome = ?1, razaoSocial = ?2, cnpj = ?3 where id = ?4", agencia.getNome(), agencia.getRazaoSocial(), agencia.getCnpj(), agencia.getId());
    }
}
