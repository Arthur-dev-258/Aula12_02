package aula12_02;

public class contaCorrente {

    private int saldo;
    private int chequeEspecial;

    public contaCorrente(int saldo, int chequeEspecial) {
        this.saldo = saldo;
        this.chequeEspecial = chequeEspecial;
    }

    public int getsaldo() {
        return saldo;
    }

    public int getchequeEspecial() {
        return chequeEspecial;
    }

    public void sacar(int valor) throws Exception {
        if (valor <= 0) {
            throw new Exception("nao podemos sacar um valor negativo ou zero ! valor:" + valor);
        } else if (valor > (saldo + chequeEspecial)) {
            throw new Exception("Opecacao negada! o cliente nao tem saldo o suficiente! saldo atual:"
                    + (saldo + chequeEspecial));
        } else {
            saldo -= valor;
        }
    }

    public void depositar(int valor) throws Exception {
        if (valor <= 0) {
            throw new Exception("Não é possível depositar valor zero ou negativo: " + valor);
        }
        saldo += valor;
    }
    public void transferir(int valor, contaCorrente contaDestino) throws Exception {
    if (contaDestino == null) {
        throw new Exception("Conta destino inválida!");
    }
    this.sacar(valor);
    contaDestino.depositar(valor);
}

   public int mostrarSaldo() {
    return saldo + chequeEspecial;
}

    }




