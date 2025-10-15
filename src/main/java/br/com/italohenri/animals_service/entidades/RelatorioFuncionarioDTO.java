package br.com.italohenri.animals_service.entidades;

public class RelatorioFuncionarioDTO {
    private String nomeFuncionario;
    private Long quantidadeResgates;

    public RelatorioFuncionarioDTO(String nomeFuncionario, Long quantidadeResgates) {
        this.nomeFuncionario = nomeFuncionario;
        this.quantidadeResgates = quantidadeResgates;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public Long getQuantidadeResgates() {
        return quantidadeResgates;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public void setQuantidadeResgates(Long quantidadeResgates) {
        this.quantidadeResgates = quantidadeResgates;
    }
}
