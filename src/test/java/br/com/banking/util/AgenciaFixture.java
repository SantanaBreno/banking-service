package br.com.banking.util;

import br.com.banking.dto.Agencia;
import br.com.banking.dto.AgenciaHttp;
import br.com.banking.dto.Endereco;
import br.com.banking.enums.SituacaoCadastral;

public class AgenciaFixture {

    public static AgenciaHttp createAgenciaHttp(SituacaoCadastral status) {
        return new AgenciaHttp("Agencia teste", "Razao Agencia Teste", "123", status);
    }


    public static Agencia createAgencia() {
        Endereco endereco = new Endereco(1, "Quadra", "Teste", "Teste", 1);
        return new Agencia(1, "Agencia teste", "Razao Agencia Teste", "123", endereco);
    }
}
