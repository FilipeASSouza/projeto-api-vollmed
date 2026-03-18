package med.voll.api.domain.paciente;

import med.voll.api.domain.endereco.Endereco;

public record DadosDetalhePaciente(
        Long id,
        String nome,
        String telefone,
        Endereco endereco
) {

    public DadosDetalhePaciente(Paciente paciente){
        this(
          paciente.getId(),
          paciente.getNome(),
          paciente.getTelefone(),
          paciente.getEndereco()
        );
    }

}
