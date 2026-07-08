package br.com.sistema.wagner;

public class UsuariosEspeciais extends Estrutura {
    String cargo;

    public UsuariosEspeciais(String nome, String senha) {
        super(nome, senha);
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

}

