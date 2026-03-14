public class ContaBanco {
    public int numConta;
    private String tipo;
    private String dono;
    private float saldo;
    private boolean status;

    public ContaBanco() {
        this.saldo = 0;
        this.status = false;

    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public float getSaldo() {
        return saldo;
    }
    public void estadoAtual() {
        System.out.println("Conta: " + this.numConta);
        System.out.println("Dono: " + this.dono);
        System.out.println("Tipo: " + this.tipo);
        System.out.println("Saldo: " + this.saldo);
        System.out.println("Status: " + this.status);
    }
    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void abrirConta() {
        setTipo(this.tipo);
        if (tipo.equals("cc")) {
            saldo = 50;
        } else {
            saldo = 150;
        }
        status = true;
    }

    public void fecharConta() {
        if (getSaldo() > 0) {
            System.out.println("A conta ainda tem dinheiro!");
        } else if (getSaldo() < 0) {
            System.out.println("Voce está devendo!");
        } else {
            setStatus(false);
        }
    }

    public void depositar(float v) {
        if (getStatus()) {
            saldo = v + saldo;
        }
    }
        public void sacar ( float v){
            if (getStatus()) {
                if (getSaldo() > v) {
                    saldo = saldo - v;
                } else {
                    System.out.printf("SALDO INSUFICIENTE:");

                }
            } else {
                System.out.printf("Impossível sacar.");
            }
        }
        public void pagarMensal() {
            int vm = 0;
            if (tipo.equals("cc")) {
                vm = 12;
            } else if (tipo.equals("cp")) {
                vm = 20;
            }
            if(getStatus()){
                if (getSaldo() >= vm){
                    saldo = saldo - vm;
                }else {
                    System.out.printf("Impossivel pagar mensalidade.");
            }
        }
    }
}