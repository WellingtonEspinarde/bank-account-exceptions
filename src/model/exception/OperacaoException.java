package model.exception;

public class OperacaoException extends RuntimeException {

    private static final long serialVersionUID = 1L; //identificador da versão da classe

    public OperacaoException (String msg){
        super(msg);
    }

}
