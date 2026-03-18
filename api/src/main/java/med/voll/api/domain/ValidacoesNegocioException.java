package med.voll.api.domain;

public class ValidacoesNegocioException extends RuntimeException {

    public ValidacoesNegocioException(String mensagem){
        super(mensagem);
    }
}
