package br.com.banking.dto;

import br.com.banking.enums.SituacaoCadastral;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AgenciaHttp {

    private String nome;
    private String razaSocial;
    private String cnpj;
    private SituacaoCadastral situacaoCadastral;
}
